package org.acme.test

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.context.RequestScoped
import jakarta.enterprise.inject.Default
import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path

@RequestScoped
@Path("api/v1/test")
class TestResource {

    @Inject
    @field: Default
    private lateinit var testApplicationScoped: TestApplicationScope

    @GET
    fun returnNum(): String{
        return "Num : ${testApplicationScoped.returnNum()}"
    }
}