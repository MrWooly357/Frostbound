package net.mrwooly357.frostbound.world.block.entity.container

interface UsableContainer {


    fun onUse(user: User)


    interface User {


        class Counter {}
    }
}
