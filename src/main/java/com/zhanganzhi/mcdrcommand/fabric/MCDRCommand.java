package com.zhanganzhi.mcdrcommand.fabric;

import net.minecraft.commands.Commands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MCDRCommand implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("MCDRCommand");

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {
                    dispatcher.register(
                            Commands.literal("mcdr")
                                    .requires(Compat.consoleOnly())
                                    .then(
                                            Commands.literal("register")
                                                    .then(
                                                            Commands
                                                                    .argument("data", Compat.greedyString())
                                                                    .executes(new RegisterCommandHandler(dispatcher))
                                                    )
                                    )
                    );
                }
        );
    }
}
