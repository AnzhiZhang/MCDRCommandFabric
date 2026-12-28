package com.zhanganzhi.mcdrcommandbridge.neoforge;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod("mcdrcommandbridge")
public class MCDRCommand {
    public static final Logger LOGGER = LoggerFactory.getLogger("MCDRCommand");

    public MCDRCommand(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
    }

    private void registerCommands(RegisterCommandsEvent event) {
        registerCommand(event.getDispatcher());
    }

    private static void registerCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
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
