package github.nighter.smartspawner.hooks.protections.api;

import github.nighter.smartspawner.hooks.protections.ProtectionHook;
import net.william278.huskclaims.api.BukkitHuskClaimsAPI;
import net.william278.huskclaims.libraries.cloplib.operation.OperationType;
import net.william278.huskclaims.position.Position;
import net.william278.huskclaims.user.OnlineUser;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class HuskClaims implements ProtectionHook {

    @Override
    public boolean canBreak(Player player, Location location) {
        return checkPermission(player, location);
    }

    @Override
    public boolean canStack(Player player, Location location) {
        return checkPermission(player, location);
    }

    @Override
    public boolean canOpenMenu(Player player, Location location) {
        return checkPermission(player, location);
    }

    private static BukkitHuskClaimsAPI getAPI() {
        return BukkitHuskClaimsAPI.getInstance();
    }

    private static boolean checkPermission(Player player, Location location) {
        Position position = getAPI().getPosition(location);

        // Allow if no claim exists at location
        if (getAPI().getClaimAt(position).isEmpty()) {
            return true;
        }

        // Allow if player is the owner
        boolean isOwner = getAPI().getClaimOwnerAt(position)
                .map(owner -> owner.getUuid().equals(player.getUniqueId()))
                .orElse(false);
        
        if (isOwner) {
            return true;
        }

        // Check if player has container access
        OnlineUser user = getAPI().getOnlineUser(player);
        return getAPI().isOperationAllowed(user, OperationType.CONTAINER_OPEN, position);
    }
}
