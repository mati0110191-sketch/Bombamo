package pl.bombamod;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import me.lucko.fabric.api.permissions.v0.Permissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BombaMod implements ModInitializer {
    private static final String PERMISSION = "bombamod.use";
    private static final String DEFAULT_REASON = "Zostałeś wyrzucony z serwera przez Bombę";
    private static final Logger LOGGER = LoggerFactory.getLogger("bombamod");

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("bomba")
                .then(Commands.argument("nick", StringArgumentType.word())
                    .executes(context -> kickPlayer(context.getSource(),
                        StringArgumentType.getString(context, "nick"), DEFAULT_REASON))
                    .then(Commands.argument("powod", StringArgumentType.greedyString())
                        .executes(context -> kickPlayer(context.getSource(),
                            StringArgumentType.getString(context, "nick"),
                            StringArgumentType.getString(context, "powod"))))));
    }

    private static int kickPlayer(CommandSourceStack source, String targetName, String reason) {
        if (!Permissions.check(source, PERMISSION, 2)) {
            source.sendFailure(Component.literal("Nie masz uprawnień do użycia tej komendy."));
            return 0;
        }

        ServerPlayer target = source.getServer().getPlayerList().getPlayerByName(targetName);
        if (target == null) {
            source.sendFailure(Component.literal("Ten gracz nie jest online"));
            return 0;
        }

        if (source.getEntity() instanceof ServerPlayer executor
                && executor.getUUID().equals(target.getUUID())) {
            source.sendFailure(Component.literal("Nie możesz wyrzucić samego siebie."));
            return 0;
        }

        String actorName = source.getEntity() == null
            ? source.getTextName()
            : source.getEntity().getName().getString();
        LOGGER.info("{} użył /bomba na {} (powód: {})", actorName,
            target.getGameProfile().getName(), reason);

        target.connection.disconnect(Component.literal(reason));
        source.sendSuccess(() -> Component.literal(
            "Wyrzucono gracza " + target.getGameProfile().getName() + "."), false);
        return 1;
    }
}
