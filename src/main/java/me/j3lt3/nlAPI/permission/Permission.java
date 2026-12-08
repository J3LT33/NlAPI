package me.j3lt3.nlAPI.permission;

import org.bukkit.permissions.PermissionDefault;

public class Permission {

    private final String name;
    private final PermissionDefault permissionDefault;

    public Permission(String name, PermissionDefault permissionDefault) {
        this.name = name;
        this.permissionDefault = permissionDefault;
    }

    public String getName() {
        return name;
    }

    public PermissionDefault getPermissionDefault() {
        return permissionDefault;
    }
}
