package space.qouve.craftflux.api.event

import space.qouve.craftflux.api.components.EnergyComponent
import space.qouve.craftflux.api.mechanics.EnergyConsumer
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/**
 * Event which happens when a machine consumes energy.
 * @param energyConsumed the energy consumed by the machine.
 * @param target the machine whose energy got consumed.
 * @param consumer the machine which consumes the energy.
 */
class EnergyConsumeEvent(
    val energyConsumed: Double,
    val target: EnergyComponent<*>,
    val consumer: EnergyComponent<EnergyConsumer>,
) : Event(true) {
    override fun getHandlers(): HandlerList = HandlerList()
}
