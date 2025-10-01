/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.universidad;

/**
 *
 * @author user
 */
import javax.swing.JOptionPane;

public class Universidad {

    private static Materia materia;

    public static void main(String[] args) {
        crearMateriaYGrupos();  
        menu();                 
    }

    private static void menu() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "--- MENÚ MATERIA ---\n" +
                "1.  Obtener reporte de la materia y sus grupos\n" +
                "2.  Calcular porcentaje que perdió un grupo\n" +
                "3.  Buscar grupo por código (muestra datos o mensaje)\n" +
                "4.  Obtener el mayor promedio de grupo\n" +
                "5.   Cambiar profesor de un grupo por código\n" +
                "6. Salir\n\n" +
                "Elija una opción:"
            ));

            switch (opcion) {
                case 1 -> mostrarReporte();
                case 2 -> calcularPorcentajePerdio();
                case 3 -> buscarGrupoMostrarDatos();
                case 4 -> mostrarMayorPromedio();
                case 5 -> cambiarProfesorGrupo();
                case 6 -> JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 6);
    }

    private static void crearMateriaYGrupos() {
        String codMat = JOptionPane.showInputDialog("Código de la materia (3-5 caracteres):");
        String nomMat = JOptionPane.showInputDialog("Nombre de la materia:");
        int numGrupos = Integer.parseInt(JOptionPane.showInputDialog("Número de grupos (1-12):"));

        materia = new Materia(codMat, nomMat, numGrupos);

        for (int i = 0; i < numGrupos; i++) {
            int codGrupo = Integer.parseInt(JOptionPane.showInputDialog("Código del grupo " + (i+1) + " (1-60):"));
            String profesor = JOptionPane.showInputDialog("Profesor del grupo " + (i+1) + ":");
            double promGrupo = Double.parseDouble(JOptionPane.showInputDialog("Promedio del grupo (0.0 - 5.0):"));
            int numEst = Integer.parseInt(JOptionPane.showInputDialog("# estudiantes (0 - 25):"));
            int ganaron = Integer.parseInt(JOptionPane.showInputDialog("# que ganaron (0..estudiantes):"));

            boolean ok = materia.agregarGrupo(new GrupoMateria(codGrupo, profesor, promGrupo, numEst, ganaron));
            if (!ok) {
                JOptionPane.showMessageDialog(null, "No se pueden agregar más grupos (vector lleno).");
                break;
            }
        }
        JOptionPane.showMessageDialog(null, "Materia y grupos creados correctamente.");
    }
    private static void mostrarReporte() {
        JOptionPane.showMessageDialog(null, "=== REPORTE DE LA MATERIA ===\n" + materia.reporteMateria());
    }

    private static void calcularPorcentajePerdio() {
        int cod = Integer.parseInt(JOptionPane.showInputDialog("Código del grupo:"));
        double p = materia.porcentajeQuePerdio(cod);
        if (p < 0) {
            JOptionPane.showMessageDialog(null, "No existe un grupo con este código de grupo");
        } else {
            JOptionPane.showMessageDialog(null, String.format("El grupo %d perdió: %.2f%%", cod, p));
        }
    }

    private static void buscarGrupoMostrarDatos() {
        int cod = Integer.parseInt(JOptionPane.showInputDialog("Código del grupo a buscar:"));
        String datos = materia.datosGrupoPorCodigo(cod);
        JOptionPane.showMessageDialog(null, datos);
    }

    private static void mostrarMayorPromedio() {
        double max = materia.mayorPromedioDeGrupo();
        JOptionPane.showMessageDialog(null, String.format("Mayor promedio de grupo: %.2f", max));
    }

    private static void cambiarProfesorGrupo() {
        int cod = Integer.parseInt(JOptionPane.showInputDialog("Código del grupo:"));
        String nuevo = JOptionPane.showInputDialog("Nuevo nombre del profesor:");
        boolean ok = materia.modificarProfesor(cod, nuevo);
        JOptionPane.showMessageDialog(null, ok ? "Profesor actualizado." : "No existe un grupo con este código de grupo");
    }
}
