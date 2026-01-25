package github.nighter.smartspawner.hooks.protections.api;

import net.william278.huskclaims.api.BukkitHuskClaimsAPI;
import net.william278.huskclaims.operation.OperationType;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class HuskClaims {

    private static BukkitHuskClaimsAPI getAPI() {
        return BukkitHuskClaimsAPI.getInstance();
    }

    public static boolean canInteract(Player player, Location location) {
        return getAPI().getOperationTypeRegistry().getOperationType("container_open")
                .map(type -> getAPI().isOperationAllowed(
                        getAPI().getOnlineUser(player),
                        type,
                        getAPI().getPosition(location)
                ))
                .orElse(true);
    }
}