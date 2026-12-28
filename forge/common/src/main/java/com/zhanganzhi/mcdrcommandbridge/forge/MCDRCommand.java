package com.zhanganzhi.mcdrcommandbridge.forge;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MCDRCommand.MOD_ID)
public class MCDRCommand {
    public static final String MOD_ID = "mcdrcommandbridge";
    public static final Logger LOGGER = LoggerFactory.getLogger("MCDRCommand");

    public MCDRCommand() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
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
