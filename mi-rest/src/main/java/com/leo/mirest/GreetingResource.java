package com.leo.mirest;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;

import com.leo.mirest.models.*;

import jakarta.ws.rs.PathParam;

@Path("/api/v1/estudiante")
public class GreetingResource {
    private final  List<Estudiante> estudiantes = new ArrayList<>();
    {
    estudiantes.add(new Estudiante(1, "leonardo", "apaza", "qwe123", 78780244));
    estudiantes.add(new Estudiante(2, "lucho", "centellas", "qwe123", 12345678));
    estudiantes.add(new Estudiante(3, "Jhenny", "tola", "qwe123", 78945612));
    }
    @GET
    @Produces(MediaType.APPLICATION_JSON) // aqui indicamos como sera la respuesta y decimos que sera en formato JSON
    //cambiamos el String por el SaludoResponse para poder generar una estructura JSON real de tipo objeto
    //este por lo tanto tiene clave y valor 
    public Response ObtenerEstudiantes() {
        return Response.ok(estudiantes).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response ObtenerPorId(@PathParam("id") int id){
        for (Estudiante e : estudiantes){
            if(e.getId()==id){
                return Response.ok(e).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crearEstudiante(Estudiante nuevoEstudiante){
        estudiantes.add(nuevoEstudiante);
        return Response.status(Response.Status.CREATED).entity(nuevoEstudiante).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizarEstudiante(@PathParam("id") int id, Estudiante estudianteActualizado){
        for(int i = 0; i < estudiantes.size(); i++){
            Estudiante e = estudiantes.get(i);
            if(e.getId()==id){
                estudianteActualizado.setId(id);
                estudiantes.set(i, estudianteActualizado);
                return Response.ok(estudianteActualizado).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PATCH
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizarParcial(@PathParam("id") int id, Estudiante datosIncompletos){
        for(Estudiante e : estudiantes){
            if(e.getId()== id){
                if(datosIncompletos.getNombre() != null){
                    e.setNombre(datosIncompletos.getNombre());
                }
                if(datosIncompletos.getApellido() != null){
                    e.setApellido(datosIncompletos.getApellido());
                }
                if(datosIncompletos.getPassword() != null){
                    e.setPassword(datosIncompletos.getPassword());
                }
                if(datosIncompletos.getTelefono() != 0){
                    e.setTelefono(datosIncompletos.getTelefono());
                }
                return Response.ok(e).build();
        }
    }
    return Response.status(Response.Status.NOT_FOUND).build();
    // ahora get pero con   parametros,  post, put y luego patch
}
}
