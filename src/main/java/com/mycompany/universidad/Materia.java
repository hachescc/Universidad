/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author user
 */
public class Materia {
    private String codMat;          
    private String nomMat;          
    private int numGrupos;          
    private GrupoMateria[] grupos;  
    private int indice;              

    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupos = new GrupoMateria[numGrupos];
        this.indice = 0;
    }

    public boolean agregarGrupo(GrupoMateria g) {
        if (indice >= numGrupos) return false;
        grupos[indice++] = g;
        return true;
    }

    public String reporteMateria() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Materia: %s (Codigo: %s)%n", nomMat, codMat));
        for (int i = 0; i < indice; i++) sb.append(grupos[i]).append('\n');
        return sb.toString();
    }

    public GrupoMateria buscarGrupo(int codGrupo) {
        for (int i = 0; i < indice; i++)
            if (grupos[i].getCodGrupo() == codGrupo) return grupos[i];
        return null;
    }

    public double porcentajeQuePerdio(int codGrupo) {
        GrupoMateria g = buscarGrupo(codGrupo);
        return (g == null) ? -1.0 : g.porcentajeQuePerdio();
    }

    public String datosGrupoPorCodigo(int codGrupo) {
        GrupoMateria g = buscarGrupo(codGrupo);
        if (g != null) return g.toString();
        return "No existe un grupo con este código de grupo";
    }

    public double mayorPromedioDeGrupo() {
        if (indice == 0) return 0.0;
        double max = grupos[0].getPromGrupo();
        for (int i = 1; i < indice; i++)
            if (grupos[i].getPromGrupo() > max) max = grupos[i].getPromGrupo();
        return max;
    }

    public GrupoMateria grupoMayorPromedio() {
        if (indice == 0) return null;
        GrupoMateria mejor = grupos[0];
        for (int i = 1; i < indice; i++)
            if (grupos[i].getPromGrupo() > mejor.getPromGrupo()) mejor = grupos[i];
        return mejor;
    }

    public boolean modificarProfesor(int codGrupo, String otroProfesor) {
        GrupoMateria g = buscarGrupo(codGrupo);
        if (g == null) return false;
        g.setProfesor(otroProfesor);
        return true;
    }
}
