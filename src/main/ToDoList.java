/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class ToDoList {

    private DefaultTableModel model;

    public ToDoList() {
        // Inisialisasi model di sini
        model = new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Select", "Selesai", "Tugas"
                }
        ) {
            Class[] types = new Class[]{
                java.lang.Boolean.class, java.lang.Boolean.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean[]{
                true, false, false
            };

            @Override
            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        };
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void addTask(String taskDescription) {
        if (!taskDescription.isEmpty() && !taskDescription.equals("Enter new task...")) {
            model.addRow(new Object[]{false, false, taskDescription});
        }
    }

    public void markSelectedDone() {
        for (int i = 0; i < model.getRowCount(); i++) {
            Boolean isSelected = (Boolean) model.getValueAt(i, 0);

            if (isSelected) {
                model.setValueAt(true, i, 1);
                model.setValueAt(false, i, 0); // Hapus centang select setelah selesai
            }
        }
    }

    public void unmarkSelectedDone() {
        for (int i = 0; i < model.getRowCount(); i++) {
            Boolean isSelected = (Boolean) model.getValueAt(i, 0);

            if (isSelected) {
                model.setValueAt(false, i, 1);
                model.setValueAt(false, i, 0); // Hapus centang select setelah selesai
            }
        }
    }

    public void deleteSelectedTasks() {
        for (int i = model.getRowCount() - 1; i >= 0; i--) {
            Boolean isSelected = (Boolean) model.getValueAt(i, 0);

            if (isSelected) {
                model.removeRow(i);
            }
        }
    }

    public int calculateScore() {
        int totalTasks = model.getRowCount();
        int completedTasks = 0;

        for (int i = 0; i < totalTasks; i++) {
            Boolean isDone = (Boolean) model.getValueAt(i, 1);

            if (isDone) {
                completedTasks++;
            }
        }

        int score = 0;
        if (totalTasks > 0) {
            score = (int) (((double) completedTasks / totalTasks) * 100);
        }
        return score;
    }
}