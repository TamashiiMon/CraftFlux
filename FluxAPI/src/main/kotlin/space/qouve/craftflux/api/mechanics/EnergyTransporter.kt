package space.qouve.craftflux.api.mechanics

/**
 * This interface is used to represent an energy transporter.
 */
@Deprecated(
    message = "Deprecated since 1.3.3",
    replaceWith = ReplaceWith("Transporter"),
    level = DeprecationLevel.WARNING,
)
interface EnergyTransporter : EnergyMechanic

/**
 * This interface is used to represent an energy transporter.
 */
interface Transporter : EnergyStorage {
    /**
     * The rate at which the energy is being transferred.
     */
    val transferRate: Double
}
