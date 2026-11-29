package com.jwebmp.plugins.security.localstorage.implementations;

import com.guicedee.client.services.config.IGuiceScanModuleExclusions;
import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class LocalStorageExclusionModule
        implements IGuiceScanModuleExclusions<LocalStorageExclusionModule>,
                IGuiceScanJarExclusions<LocalStorageExclusionModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.security.localstorage");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("localstorage.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("localstorage-" + digit + "*.jar");
        return jars;
    }
}
