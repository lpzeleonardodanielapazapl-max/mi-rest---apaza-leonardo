package com.leo.mirest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/saludo") // con esto vamos definir como sera la ruta de acceso, en si seria parte de la "URL"
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON) // aqui indicamos como sera la respuesta y decimos que sera en formato JSON
    public SaludoResponse saludo(@QueryParam("name") String name) {
        String mensaje = String.format("Hola, %s!", name != null ? name : "ciudadano promedio");
        return  new SaludoResponse(mensaje);
    }
    public record SaludoResponse(String mensaje){}
}


