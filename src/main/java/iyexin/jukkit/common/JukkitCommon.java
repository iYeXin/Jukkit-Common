/*
 * Copyright (c) 2026 iyexin
 * Licensed under AGPL-3.0
 */
package iyexin.jukkit.common;

import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import org.bukkit.plugin.java.JavaPlugin;

public class JukkitCommon extends JavaPlugin {

    private static JukkitCommon instance;
    private Vertx sharedVertx;

    public static JukkitCommon getInstance() {
        return instance;
    }

    @Override
    public void onLoad() {
        instance = this;
        sharedVertx = Vertx.vertx(new VertxOptions()
                .setEventLoopPoolSize(4)
                .setWorkerPoolSize(4));
        getLogger().info("Jukkit-Common loaded. Vertx initialized.");
    }

    @Override
    public void onEnable() {
        getLogger().info("Jukkit-Common enabled. Providing shared libraries for Jukkit plugins.");
    }

    @Override
    public void onDisable() {
        if (sharedVertx != null) {
            sharedVertx.close();
            sharedVertx = null;
        }
        getLogger().info("Jukkit-Common disabled.");
        instance = null;
    }

    public ClassLoader getSharedClassLoader() {
        return getClass().getClassLoader();
    }

    public Vertx getSharedVertx() {
        return sharedVertx;
    }

    public Class<?> getVertxClass() {
        return Vertx.class;
    }
}
