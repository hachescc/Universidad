/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author user
 */
public class GrupoMateria {
    private int codGrupo;        
    private String profesor;     
    private double promGrupo;    
    private int numEstudiantes;   
    private int ganaron;          

    public GrupoMateria(int codGrupo, String profesor, double promGrupo,
                        int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }

    public int getCodGrupo() { return codGrupo; }
    public String getProfesor() { return profesor; }
    public double getPromGrupo() { return promGrupo; }
    public int getNumEstudiantes() { return numEstudiantes; }
    public int getGanaron() { return ganaron; }

    public void setProfesor(String profesor) { this.profesor = profesor; }

    public double porcentajeQuePerdio() {
        if (numEstudiantes == 0) return 0.0;
        int perdieron = numEstudiantes - ganaron;
        return (perdieron * 100.0) / numEstudiantes;
    }

    public String toString() {
        return String.format(
            "Grupo %d | Profesor: %s | Promedio: %.2f | Estudiantes: %d | Ganaron: %d | %%Perdieron: %.2f",
            codGrupo, profesor, promGrupo, numEstudiantes, ganaron, porcentajeQuePerdio()
        );
    }
}
