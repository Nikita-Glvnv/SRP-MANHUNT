import de.sanandrew.mods.turretmod.entity.turret.EntityTurret
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent

// GroovyScript 1.4.3: register through its managed event system.
// Put in groovy/postInit/turret_regeneration.groovy
// 1 HP every 40 ticks (2 seconds) for all Turret Mod Rebirth turrets.
event_manager.listen { LivingUpdateEvent event ->
    def turret = event.entityLiving
    if (!(turret instanceof EntityTurret)) return
    if (turret.world.isRemote || turret.isDead || turret.health <= 0.0F) return
    if (turret.ticksExisted % 40 != 0) return
    if (turret.health < turret.maxHealth) {
        turret.heal(1.0F)
    }
}
