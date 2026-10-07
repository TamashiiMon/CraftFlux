package space.qouve.craftflux.api.event

import space.qouve.craftflux.api.components.EnergyComponent
import space.qouve.craftflux.api.mechanics.EnergyProducer
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/**
 * Event which happens when a machine produces energy.
 * @param energyProduced the energy produced by the machine.
 * @param producer the machine which produced said energy.
 */
class EnergyProduceEvent(
    val energyProduced: Double,
    val producer: EnergyComponent<EnergyProducer>,
) : Event(true) {
    override fun getHandlers(): HandlerList = HandlerList()
}
