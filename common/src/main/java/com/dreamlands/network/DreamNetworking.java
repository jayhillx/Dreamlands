package com.dreamlands.network;

public class DreamNetworking {
    ///private static final String PROTOCOL_VERSION = "1";
    ///public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
    ///        Dreamlands.modLoc("main"),
    ///        () -> PROTOCOL_VERSION,
    ///        PROTOCOL_VERSION::equals,
    ///        PROTOCOL_VERSION::equals
    ///);
    ///private static int packetId = 0;
    ///
    ///public static void register() {
    ///    INSTANCE.registerMessage(packetId++, LoadingDreamPacket.class, LoadingDreamPacket::encode, LoadingDreamPacket::decode, LoadingDreamPacket::handle);
    ///}

    ///public static <MSG> void sendToAll(MSG msg) {
    ///    for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
    ///        sendToClient(msg, player);
    ///    }
    ///}
    ///
    ///public static <MSG> void sendToClient(MSG msg, ServerPlayer player) {
    ///    INSTANCE.sendTo(msg, player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    ///}
    ///
    ///public static <MSG> void sendToServer(MSG msg) {
    ///    INSTANCE.sendToServer(msg);
    ///}

}