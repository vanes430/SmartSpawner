package github.nighter.smartspawner.hooks.protections.api;

import net.william278.huskclaims.api.BukkitHuskClaimsAPI;
import net.william278.huskclaims.claim.Claim;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.UUID;

public class HuskClaims {

    private static BukkitHuskClaimsAPI getAPI() {
        return BukkitHuskClaimsAPI.getInstance();
    }

    public static boolean canInteract(Player player, Location location) {
        Claim claim = getAPI().getClaimAt(getAPI().getPosition(location)).orElse(null);
        if (claim == null) return true;

        UUID ownerId = claim.getOwner().orElse(null);
        return ownerId != null && ownerId.equals(player.getUniqueId());
    }
}
