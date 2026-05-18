package net.mrwooly357.frostbound.world.block.entity.container

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext
import net.minecraft.world.Clearable

interface FluidContainer : Clearable {


    fun fluidCapacity(): Long

    fun fluidVariant(): FluidVariant

    fun fluidAmount(): Long

    fun isFluidEmpty(): Boolean

    fun insertFluid(amount: Long, context: TransactionContext): Long = insertFluid(fluidVariant(), amount, context)

    fun insertFluid(fluid: FluidVariant, amount: Long, context: TransactionContext): Long

    fun extractFluid(amount: Long, context: TransactionContext): Long = extractFluid(fluidVariant(), amount, context)

    fun extractFluid(fluid: FluidVariant, amount: Long, context: TransactionContext): Long


    fun interface OfSingle : FluidContainer {


        fun fluid(): SingleFluidStorage

        override fun fluidVariant(): FluidVariant = fluid().variant

        override fun fluidCapacity(): Long = fluid().capacity

        override fun fluidAmount(): Long = fluid().amount

        override fun isFluidEmpty(): Boolean = fluid().isResourceBlank

        override fun insertFluid(fluid: FluidVariant, amount: Long, context: TransactionContext): Long = this.fluid().insert(fluid, amount, context)

        override fun extractFluid(fluid: FluidVariant, amount: Long, context: TransactionContext): Long = this.fluid().extract(fluid, amount, context)

        override fun clearContent() {
            Transaction.openOuter().use { transaction -> extractFluid(fluidAmount(), transaction) }
        }
    }
}
