/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiliddades;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author urias
 */
public class Tablas {

    public static DefaultTableModel configurar(
            JTable tabla, String[] columnas) {

        DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(
                    int fila, int columna) {
                return false;
            }
        };

        tabla.setModel(modelo);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabla.setRowHeight(35);
        tabla.setAutoCreateRowSorter(true);

        tabla.setBackground(new Color(24, 24, 24));
        tabla.setForeground(Color.WHITE);

        tabla.setSelectionBackground(
                new Color(29, 185, 84));

        tabla.setSelectionForeground(Color.BLACK);

        tabla.setGridColor(new Color(48, 48, 48));

        tabla.setShowVerticalLines(false);

        tabla.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        tabla.getTableHeader().setBackground(
                new Color(40, 40, 40));

        tabla.getTableHeader().setForeground(
                Color.WHITE);

        return modelo;
    }

    public static int filaSeleccionada(JTable tabla) {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            return -1;
        }

        return tabla.convertRowIndexToModel(fila);
    }
}
