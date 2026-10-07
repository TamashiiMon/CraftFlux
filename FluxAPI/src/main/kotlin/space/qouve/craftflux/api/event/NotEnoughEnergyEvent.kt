package space.qouve.craftflux.api.event

import space.qouve.craftflux.api.components.EnergyComponent
import space.qouve.craftflux.api.mechanics.EnergyConsumer
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/**
 * Event which happens when a machine doesn't have enough energy.
 * @param requiredEnergy the energy amount required.
 * @param givenEnergy the energy amount said machine needs.
 * @param consumer the machine consuming said energy.
 */
class NotEnoughEnergyEvent(
    val requiredEnergy: Double,
    val givenEnergy: Double,
    val consumer: EnergyComponent<EnergyConsumer>,
) : Event(true) {
    override fun getHandlers(): HandlerList = HandlerList()
}
