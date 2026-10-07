package space.qouve.craftflux.api.types

import space.qouve.craftflux.api.components.EnergyComponent
import space.qouve.craftflux.api.mechanics.EnergyConsumer
import space.qouve.craftflux.api.mechanics.EnergyConverter
import space.qouve.craftflux.api.mechanics.EnergyMechanic
import space.qouve.craftflux.api.mechanics.EnergyMeter
import space.qouve.craftflux.api.mechanics.EnergyProducer
import space.qouve.craftflux.api.mechanics.EnergyStorage
import space.qouve.craftflux.api.mechanics.Transporter

/**
 * The type of a mechanic.
 */
enum class MechanicType
/**
 * Constructor of MechanicType.
 * @param clazz the class of the mechanic.
 */
(
    /**
     * The class of the mechanic.
     */
    val clazz: Class<out EnergyMechanic?>,
) {
    /**
     * Represents an energy producer.
     */
    PRODUCER(EnergyProducer::class.java),

    /**
     * Represents an energy consumer.
     */
    CONSUMER(EnergyConsumer::class.java),

    /**
     * Represents an energy storage.
     */
    STORAGE(EnergyStorage::class.java),

    /**
     * Represents an energy transporter.
     */
    TRANSPORTER(Transporter::class.java),

    /**
     * Represents an energy meter
     */
    METER(EnergyMeter::class.java),

    /**
     * Represents an energy converter
     */
    CONVERTER(EnergyConverter::class.java),
    ;

    /**
     * Get the class of the mechanic.
     * @return the class of the mechanic.
     */

    /**
     * Check if the mechanic is an instance of the given component.
     * @param component the component to check.
     * @return true if the mechanic is an instance of the given component, false otherwise.
     */
    fun isInstance(component: EnergyComponent<*>): Boolean = this.clazz.isInstance(component.mechanic)

    companion object {
        fun fromComponent(component: EnergyComponent<*>): MechanicType {
            for (type in entries) {
                if (type.isInstance(component)) {
                    return type
                }
            }
            throw IllegalArgumentException("The component is not an instance of any mechanic type.")
        }
    }
}
