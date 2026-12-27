package com.dreamlands.network.packet;

public class LoadingDreamPacket {
    ///private final ResourceKey<Level> fromLevel;
    ///private final ResourceKey<Level> toLevel;
    ///
    ///public LoadingDreamPacket(ResourceKey<Level> fromLevel, ResourceKey<Level> toLevel) {
    ///    this.fromLevel = fromLevel;
    ///    this.toLevel = toLevel;
    ///}
    ///
    ///public static void encode(LoadingDreamPacket message, FriendlyByteBuf buf) {
    ///    buf.writeResourceLocation(message.fromLevel.location());
    ///    buf.writeResourceLocation(message.toLevel.location());
     ///}
    ///
    ///public static LoadingDreamPacket decode(FriendlyByteBuf buf) {
    ///    return new LoadingDreamPacket(
    ///            ResourceKey.create(Registries.DIMENSION, buf.readResourceLocation()),
    ///            ResourceKey.create(Registries.DIMENSION, buf.readResourceLocation())
    ///    );
    ///}
    ///
    ///public static void handle(LoadingDreamPacket message, Supplier<NetworkEvent.Context> context) {
    ///    context.get().enqueueWork(() -> TransitionManager.start(message.fromLevel, message.toLevel));
    ///    context.get().setPacketHandled(true);
    ///}

}