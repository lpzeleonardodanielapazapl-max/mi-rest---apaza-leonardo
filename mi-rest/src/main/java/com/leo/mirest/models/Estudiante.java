package com.leo.mirest.models;

public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private String password;
    private int telefono;
    public Estudiante(){//constructor
        id=0;
        nombre = "NA";
        apellido ="NN";
        password ="123456";
        telefono =78780244;
    }
        public Estudiante(int id, String nombre, String apellido, String password, int telefono){
        this.id = id;
        this.nombre= nombre;
        this.apellido= apellido;
        this.password= password;
        this.telefono= telefono;
        }

        // ver geters y setters,  ver encapsulamiento

        //GETTERS Y SETTERS
        public int getId(){
            return id;
        }
        public void setId(int id){
            this.id = id;
        }
        public String getNombre(){
            return nombre;
        }
        public void setNombre(String nombre){
            this.nombre = nombre;
        }
        public String getApellido(){
            return apellido;
        }
        public void setApellido(String apellido){
            this.apellido = apellido;
        }
        public String getPassword(){
            return password;
        }
        public void setPassword(String password){
            this.password = password;
        }
        public int getTelefono() {
            return telefono;
        }
    
        public void setTelefono(int telefono) {
            if (telefono >0){
            this.telefono = telefono;
            }
            else{
                throw new IllegalArgumentException("telefono debe ser de 8 digitos");
                
            }
        }

        

    }