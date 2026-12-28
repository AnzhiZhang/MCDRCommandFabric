package com.zhanganzhi.mcdrcommandbridge.fabric;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.fabricmc.api.ModInitializer;
//? if >=1.19 {
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
//?} else {
/*import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;*///?}
//? if >=1.19 {
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//?} else {
/*import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;*///?}

public class MCDRCommand implements ModInitializer {
    //? if >=1.19 {
    public static final Logger LOGGER = LoggerFactory.getLogger("MCDRCommand");
    //?} else {
    /*public static final Logger LOGGER = LogManager.getLogger("MCDRCommand");*///?}

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register(
                //? if >=1.19 {
                (dispatcher, registryAccess, environment) -> registerCommand(dispatcher)
                //?} else {
                /*(dispatcher, dedicated) -> registerCommand(dispatcher)*///?}
        );
    }

    private static void registerCommand(com.mojang.brigadier.CommandDispatcher<CommandSourceStack> dispatcher) {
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
}
