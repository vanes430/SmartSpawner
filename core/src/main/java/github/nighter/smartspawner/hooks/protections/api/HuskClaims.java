package github.nighter.smartspawner.hooks.protections.api;

import net.william278.huskclaims.api.BukkitHuskClaimsAPI;
import net.william278.huskclaims.libraries.cloplib.operation.OperationType;
import net.william278.huskclaims.position.Position;
import net.william278.huskclaims.user.OnlineUser;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class HuskClaims {

    private static BukkitHuskClaimsAPI getAPI() {
        return BukkitHuskClaimsAPI.getInstance();
    }

    public static boolean canInteract(Player player, Location location) {
        OnlineUser user = getAPI().getOnlineUser(player);
        Position position = getAPI().getPosition(location);
        return getAPI().isOperationAllowed(user, OperationType.CONTAINER_OPEN, position);
    }
}
