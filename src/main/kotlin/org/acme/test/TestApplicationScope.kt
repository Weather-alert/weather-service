package org.acme.test

import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class TestApplicationScope {
    var i = 0

    fun inc(){
        i++
    }
    fun returnNum(): Int{
        return i
    }
}