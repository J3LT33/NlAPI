package me.j3lt3.nlAPI.permission;

import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import java.util.HashMap;
import java.util.Map;

public class PermissionManager {

    private static PermissionManager instance;
    private String prefix = "Api.";
    private final Map<String, Permission> permissions = new HashMap<>();

    public void init(String prefix) {
        if (instance != null) return;

        instance = new PermissionManager();
        instance.prefix = prefix.endsWith(".") ? prefix : prefix + ".";
    }

    public static PermissionManager getInstance() {
        return instance;
    }

    /**
     * De permission wordt opgebouwd als {@code {prefix}.{name}}.
     */
    public Permission register(String name) {
        return register(name, PermissionDefault.TRUE);
    }

    public Permission register(String name, PermissionDefault permissionDefault) {
        String fullName = instance.prefix + name;

        if (permissions.containsKey(fullName)) {
            return permissions.get(fullName);
        }

        Permission permission = Bukkit.getPluginManager().getPermission(fullName);

        if (permission == null) {
            permission = new Permission(fullName, permissionDefault);
            Bukkit.getPluginManager().addPermission(permission);
        }

        permissions.put(fullName, permission);
        return permission;
    }

    public Permission get(String name) {
        String fullName = name.startsWith(instance.prefix)
                ? name
                : instance.prefix + name;

        return permissions.get(fullName);
    }
}
