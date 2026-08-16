package com.leo.mirest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/saludo")
public class GreetingResource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String saludo(@QueryParam("name") String name) {
        String mensaje = String.format("Hola, %s!", name != null ? name : "ciudadano promedio");
        return mensaje;
    }
}
