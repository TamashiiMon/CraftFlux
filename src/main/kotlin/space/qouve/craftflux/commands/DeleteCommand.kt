package space.qouve.craftflux.commands

import fr.traqueur.commands.api.arguments.Arguments
import fr.traqueur.commands.api.models.Command
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.Style
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import space.qouve.craftflux.CraftFlux
import space.qouve.craftflux.api.Manager
import space.qouve.craftflux.api.components.BaseComponent
import space.qouve.craftflux.api.components.BaseNetwork

@Suppress("UNCHECKED_CAST")
private fun <C : BaseComponent<C>> deleteNetworks(
    mgr: Manager<*>,
    only: BaseNetwork<*>? = null,
) {
    val typed = mgr as Manager<C>
    typed.networks
        .toList()
        .filter { only == null || it === only || it.id == only.id }
        .forEach { typed.deleteNetwork(it) }
}

class DeleteCommand(
    plugin: CraftFlux,
) : Command<CraftFlux?, CommandSender>(plugin, "delete") {
    private val manager: Set<Manager<out BaseComponent<*>>> = plugin.managers

    init {
        this.permission = "energy.admin.delete"
        this.usage = "/energy-admin delete <network>"
        this.description = "Delete a network."
        this.addArgs("network:network")
    }

    override fun execute(
        commandSender: CommandSender,
        arguments: Arguments,
    ) {
        val network = arguments.get<BaseNetwork<*>>("network")
        manager.forEach { mgr -> deleteNetworks<Nothing>(mgr, network) }
        commandSender.sendMessage(
            "§aThe network §e" + network.id + " §ain chunk §e" +
                    network.chunk.x + " " + network.chunk.z + " §ahas been deleted.",
        )
    }
}

class DeleteAllCommand(
    plugin: CraftFlux,
) : Command<CraftFlux?, CommandSender>(plugin, "deleteAll") {
    private val manager: Set<Manager<out BaseComponent<*>>> = plugin.managers

    init {
        this.permission = "energy.admin.deleteAll"
        this.usage = "/energy-admin deleteAll"
        this.description = "Deletes all networks."
    }

    override fun execute(
        commandSender: CommandSender,
        arguments: Arguments,
    ) {
        manager.forEach { mgr -> deleteNetworks<Nothing>(mgr) }
        commandSender.sendMessage(
            Component.text {
                it.append(Component.text("All networks ", Style.style(NamedTextColor.GREEN)))
                it.append(
                    Component.text(
                        if (commandSender is Player) "at ${commandSender.chunk}" else "",
                        Style.style(NamedTextColor.YELLOW),
                    ),
                )
                it.append(Component.text(" have been deleted.", Style.style(NamedTextColor.GREEN)))
            },
        )
    }
}