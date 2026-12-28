package com.zhanganzhi.mcdrcommandbridge.paper;

import com.mojang.brigadier.CommandDispatcher;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MCDRCommandPaper extends JavaPlugin {

    public static final Logger LOGGER = LoggerFactory.getLogger("Minecraft");

    private CommandDispatcher<CommandSourceStack> dispatcher;

    @Override
    public void onEnable() {
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            Commands commands = event.registrar();
            this.dispatcher = commands.getDispatcher();

            commands.register(
                    Commands.literal("mcdr")
                            .requires(source -> source.getExecutor() == null)
                            .then(
                                    Commands.literal("register")
                                            .then(
                                                    Commands.argument("data", com.mojang.brigadier.arguments.StringArgumentType.greedyString())
                                                            .executes(new RegisterCommandHandler(this))
                                            )
                            )
                            .build()
            );
        });
    }

    public CommandDispatcher<CommandSourceStack> getDispatcher() {
        return this.dispatcher;
    }
}
