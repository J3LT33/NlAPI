package me.j3lt3.nlAPI.permission;

import java.util.HashMap;
import java.util.Map;

public class PermissionManager {

    private static PermissionManager instance;
    private String prefix = "Api.";
    private final Map<String, Permission> permissions = new HashMap<>();

    public void init(String prefix) {
        if (instance != null) return;

        instance = new PermissionManager();
        instance.prefix = prefix + ".";
    }

    public static PermissionManager getInstance() {
        return instance;
    }

    /**
     * De permissionnaam wordt opgebouwd als {@code {prefix}.{name}}.
     */
    public Permission register(String name) {
        name = prefix + name;
        if (permissions.containsKey(name)) return permissions.get(name);

        Permission permission = new Permission(name);
        permissions.put(name, permission);
        return permission;
    }

    public Permission get(String name) {
        if (!name.startsWith(instance.prefix)) name = instance.prefix + name;
        return permissions.get(name);
    }
}
