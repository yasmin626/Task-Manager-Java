
package com.taskmanager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;
public class Main extends JFrame {
    private JPanel panel;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private TaskDAO taskDAO;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);

        });
    }

    public Main() {
        setTitle("Task Manager");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "No connection to the database. Please start MySQL and try again.",
                    "Database error",
                    JOptionPane.ERROR_MESSAGE
            );
            System.exit(1);
        }
        taskDAO = new TaskDAO(conn);
        String[] columns = {"ID", "Title", "Description", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        taskTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(taskTable);
        JButton addButton = new JButton("Add Task");
        JButton deleteButton=new JButton("Delete Task");
        addButton.addActionListener(e -> openAddDialog());
        JButton editButton = new JButton("Edit Task");
        editButton.addActionListener(e -> {
            int selectedRow = taskTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                String title = (String) tableModel.getValueAt(selectedRow, 1);
                String desc = (String) tableModel.getValueAt(selectedRow, 2);
                String status = (String) tableModel.getValueAt(selectedRow, 3);
                openEditDialog(id, title, desc, status);
            }
        });
        JButton doneButton=new JButton("Mark Done");
       doneButton.addActionListener(e -> {
           int selectedRow = taskTable.getSelectedRow();
           if (selectedRow >= 0) {
               int id = (int) tableModel.getValueAt(selectedRow, 0);
               taskDAO.markTaskDone(id);
               loadTasks();
           }
       }  );

        deleteButton.addActionListener(e -> {
            int selectedRow = taskTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                String title = (String) tableModel.getValueAt(selectedRow, 1);
                int answer = JOptionPane.showConfirmDialog(
                        this,
                        "Delete task \"" + title + "\"?",
                        "Delete Task",
                        JOptionPane.YES_NO_OPTION
                );
                if (answer == JOptionPane.YES_OPTION) {
                    taskDAO.deleteTask(id);
                    loadTasks();
                }
            }
        });
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.SOUTH);
        panel.add(deleteButton,BorderLayout.NORTH);
       panel.add(doneButton,BorderLayout.EAST);
        panel.add(editButton, BorderLayout.WEST);
        add(panel);
        loadTasks();
    }

    private void deleteTask() {
        String idStr = JOptionPane.showInputDialog(this, "Enter task id to delete: ");
        if (idStr != null) {
            try {

                int id = Integer.parseInt(idStr);
                taskDAO.deleteTask(id);
                loadTasks();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid id");
            }
        }
    }
    private void openEditDialog(int id, String title, String desc, String status) {
        JTextField titleField = new JTextField(title);
        JTextField descField = new JTextField(desc);
        Object[] fields = {
                "Title:", titleField,
                "Description:", descField
        };
        int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Edit Task",
                JOptionPane.OK_CANCEL_OPTION
        );
        if (option == JOptionPane.OK_OPTION) {
            if (titleField.getText().isBlank()) {
                JOptionPane.showMessageDialog(this, "Please enter a title.");
                return;
            }
            taskDAO.updateTask(id, titleField.getText(), descField.getText());
            loadTasks();
        }
    }
    private void markTaskDone() {
        String idStr = JOptionPane.showInputDialog("Enter task ID to mark done:");
        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            taskDAO.markTaskDone(id);
            loadTasks();
        }
    }

    private void openAddDialog() {
        String title = JOptionPane.showInputDialog(this, "Task title:");
        if (title == null) {
            return;
        }
        if (title.isBlank()) {
            JOptionPane.showMessageDialog(this, "Please enter a title.");
            return;
        }
        String desc = JOptionPane.showInputDialog(this, "Task description:");
        if (desc != null) {
            Task task = new Task(title, desc, "open");
            taskDAO.addTask(task);
            loadTasks();
        }
    }
    private void loadTasks() {
        tableModel.setRowCount(0);
        List<Task> tasks = taskDAO.getAllTasks();
        for (Task task : tasks) {
            Object[] row = {
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getStatus(),
            };
            tableModel.addRow(row);
        }
    }
}
