package com.example.h4x

object AccessManager {

    fun useRoot(): Boolean {

        if (!RootUtils.hasRoot()) {
            return false
        }

        return RootPermission.requestRoot()
    }

}