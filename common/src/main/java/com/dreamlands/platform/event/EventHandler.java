/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event;

import java.lang.invoke.MethodType;
import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Mini version of Forge's EventBus, essentially able to add listeners and fire an event.
 */
public final class EventHandler {
    private static final List<Listener<?>> listeners = new CopyOnWriteArrayList<>();

    public static <T extends Event> void addListener(EventListener<T> listener) {
        listeners.add(new Listener<>(resolveEventClass(listener), listener));
    }

    public static void post(Event event) {
        Objects.requireNonNull(event, "event");

        List<Listener<?>> eventListeners = new ArrayList<>();
        for (Listener<?> listener : listeners) {
            if (listener.eventClass.isAssignableFrom(event.getClass())) {
                eventListeners.add(listener);
            }
        }

        for (Listener<?> listener : eventListeners) {
            if (event.isCanceled()) {
                continue;
            }

            listener.accept(event);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Event> Class<T> resolveEventClass(EventListener<T> listener) {
        Class<?> listenerClass = listener.getClass();

        try {
            Method method = listenerClass.getDeclaredMethod("writeReplace");
            method.setAccessible(true);

            SerializedLambda lambda = (SerializedLambda) method.invoke(listener);
            MethodType methodType = MethodType.fromMethodDescriptorString(lambda.getInstantiatedMethodType(), listenerClass.getClassLoader());
            if (methodType.parameterCount() != 1) {
                throw new IllegalArgumentException("Listener must have only one event parameter.");
            }

            Class<?> eventClass = methodType.parameterType(0);
            if (Event.class.isAssignableFrom(eventClass)) {
                return (Class<T>) eventClass;
            }
        } catch (NoSuchMethodException ignored) {
        } catch (ReflectiveOperationException exception) {
            throw new IllegalArgumentException("Cannot determine listener event type.", exception);
        }

        return resolveEventClass(listenerClass);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Event> Class<T> resolveEventClass(Class<?> listenerClass) {
        for (Type type : listenerClass.getGenericInterfaces()) {
            if (type instanceof ParameterizedType parameterizedType) {
                if (parameterizedType.getRawType() == EventListener.class) {
                    Type eventType = parameterizedType.getActualTypeArguments()[0];

                    if (eventType instanceof Class<?> eventClass) {
                        return (Class<T>) eventClass;
                    }
                }
            }
        }

        Type superclass = listenerClass.getGenericSuperclass();
        if (superclass != null) {
            Class<?> parentClass = superclass instanceof ParameterizedType parameterizedType
                    ? (Class<?>) parameterizedType.getRawType()
                    : (Class<?>) superclass;

            return resolveEventClass(parentClass);
        }

        throw new IllegalArgumentException("Cannot determine listener event type: " + listenerClass.getName());
    }

    private record Listener<T extends Event>(Class<T> eventClass, EventListener<T> listener) {
        private void accept(Event event) {
            this.listener.accept(this.eventClass.cast(event));
        }
    }

}