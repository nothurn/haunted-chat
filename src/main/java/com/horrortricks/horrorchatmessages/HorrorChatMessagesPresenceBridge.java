package com.horrortricks.horrorchatmessages;

import com.horrortricks.hauntedcore.coordinator.EventCoordinator;
import com.horrortricks.hauntedcore.presence.PresenceState;
import net.minecraft.server.level.ServerPlayer;

final class HorrorChatMessagesPresenceBridge {
   private HorrorChatMessagesPresenceBridge() {
   }

   static boolean isPresent(ServerPlayer player) {
      return PresenceState.isPresent(player.getUUID());
   }

   static boolean isQuietPeriodOver(long gameTime) {
      return EventCoordinator.isServerQuietPeriodOver(gameTime);
   }

   static String getFakeName(ServerPlayer player) {
      return PresenceState.getFakeName(player.getUUID());
   }

   static void reportEvent(long gameTime) {
      EventCoordinator.reportServerEvent(gameTime);
   }

   static void clear(ServerPlayer player) {
      PresenceState.clearServerPresence(player.getUUID());
   }
}
