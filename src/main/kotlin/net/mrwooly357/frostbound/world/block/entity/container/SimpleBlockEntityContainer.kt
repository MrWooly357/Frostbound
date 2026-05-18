package net.mrwooly357.frostbound.world.block.entity.container

import net.minecraft.core.NonNullList
import net.minecraft.world.Container
import net.minecraft.world.ContainerHelper
import net.minecraft.world.RandomizableContainer
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.entity.BlockEntity

interface SimpleBlockEntityContainer : RandomizableContainer {

    fun stacks(): NonNullList<ItemStack>

    override fun getContainerSize(): Int = stacks().size

    override fun isEmpty(): Boolean {
        for (stack in stacks())
            if (stack.isEmpty)
                return true

        return false
    }

    override fun getItem(slot: Int): ItemStack = stacks()[slot]

    override fun removeItem(slot: Int, count: Int): ItemStack {
        val result = ContainerHelper.removeItem(stacks(), slot, count)

        if (!result.isEmpty)
            setChanged()

        return result
    }

    override fun removeItemNoUpdate(slot: Int): ItemStack = ContainerHelper.takeItem(stacks(), slot)

    override fun setItem(slot: Int, stack: ItemStack) {
        stacks()[slot] = stack
        stack.limitSize(getMaxStackSize(stack))
        setChanged()
    }

    override fun stillValid(player: Player): Boolean = Container.stillValidBlockEntity(this as BlockEntity, player)

    override fun clearContent() {
        stacks().clear()
    }
}
