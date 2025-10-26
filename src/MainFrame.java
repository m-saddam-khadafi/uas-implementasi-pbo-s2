import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Random;

public class MainFrame extends JFrame {
    private StudentDAO studentDAO;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    // --- CLASS UNTUK RENDERING BACKGROUND GAMBAR (Diperbaiki) ---
    private static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            // Menggunakan ClassLoader (getClass().getResource) untuk memuat resource
            // Path harus dimulai dari root classpath (yaitu, folder 'src').
            // Jadi, '/reports/background.jpg' adalah path yang benar.
            java.net.URL imageUrl = getClass().getResource(imagePath);

            if (imageUrl != null) {
                backgroundImage = new ImageIcon(imageUrl).getImage();
            } else {
                System.err.println("Gagal memuat gambar background. Pastikan " + imagePath + " ada di classpath.");
                backgroundImage = null; // Tidak ada gambar jika gagal
            }

            setLayout(new BorderLayout());
            // setOpaque(false) penting agar panel anak yang transparan bisa menunjukkan background
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Menggambar gambar background yang meregang sesuai ukuran panel
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                // Gambar fallback jika loading gagal
                g.setColor(new Color(240, 240, 240));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }
    // ----------------------------------------------


    private static class StudentTableRowRenderer extends DefaultTableCellRenderer {
        private final Random random = new Random();

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Menggunakan Color dengan Alpha (transparansi) agar background gambar terlihat
            if (!isSelected) {
                if (row % 2 == 0) {
                    c.setBackground(new Color(245, 245, 255, 180));
                } else {
                    c.setBackground(new Color(230, 240, 240, 180));
                }
            } else {
                c.setBackground(table.getSelectionBackground());
            }
            c.setForeground(Color.BLACK);
            // Penting: setOpaque(true) pada c, karena komponen renderer cell harus opaq untuk mewarnai.
            // Namun, kita mengontrol transparansi melalui warna dengan alpha.
            setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            return c;
        }
    }

    public MainFrame() {
        // 1. BUAT DAN SET BACKGROUND PANEL
        // Path resource yang benar adalah "/reports/background.jpg"
        BackgroundPanel backgroundPanel = new BackgroundPanel("/reports/background.jpg");
        setContentPane(backgroundPanel);
        // --------------------------------

        setTitle("Sistem Manajemen Siswa 🎓");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        studentDAO = new StudentDAO();
        String[] columnNames = {"ID", "Nama", "Email"};
        tableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(tableModel);

        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setRowHeight(28);
        studentTable.setGridColor(new Color(200, 200, 200));
        studentTable.setShowGrid(true);
        studentTable.setFillsViewportHeight(true);
        studentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        studentTable.getTableHeader().setBackground(new Color(60, 100, 150));
        studentTable.getTableHeader().setForeground(Color.WHITE);

        StudentTableRowRenderer rowRenderer = new StudentTableRowRenderer();
        for (int i = 0; i < studentTable.getColumnCount(); i++) {
            studentTable.getColumnModel().getColumn(i).setCellRenderer(rowRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Atur JScrollPane, viewport, dan JTable menjadi transparan agar background terlihat
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        studentTable.setOpaque(false);

        // Tambahkan ke backgroundPanel
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new BorderLayout(10, 10));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        // Atur transparansi pada controlPanel
        controlPanel.setBackground(new Color(240, 240, 240, 200));
        controlPanel.setOpaque(true); // Biarkan opaq karena kita sudah set warna dengan alpha

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        // Buat inputPanel Transparan
        inputPanel.setOpaque(false);
        inputPanel.setBackground(new Color(0, 0, 0, 0)); // Warna dengan alpha 0 (sepenuhnya transparan)

        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(15);
        JTextField emailField = new JTextField(15);

        idField.setPreferredSize(new Dimension(50, 28));
        nameField.setPreferredSize(new Dimension(150, 28));
        emailField.setPreferredSize(new Dimension(150, 28));

        // Atur JLabel di inputPanel agar transparan
        JLabel idLabel = new JLabel("ID Siswa:");
        idLabel.setForeground(Color.BLACK); // Agar teks tetap terlihat
        JLabel nameLabel = new JLabel("Nama:");
        nameLabel.setForeground(Color.BLACK);
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(Color.BLACK);

        inputPanel.add(idLabel);
        inputPanel.add(idField);
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        // Buat buttonPanel Transparan
        buttonPanel.setOpaque(false);
        buttonPanel.setBackground(new Color(0, 0, 0, 0));

        JButton addButton = new JButton("➕ Tambah");
        JButton updateButton = new JButton("✏️ Perbarui");
        JButton deleteButton = new JButton("🗑️ Hapus");

        addButton.setBackground(new Color(76, 175, 80));
        addButton.setForeground(Color.WHITE);
        updateButton.setBackground(new Color(33, 150, 243));
        updateButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(244, 67, 54));
        deleteButton.setForeground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        controlPanel.add(inputPanel, BorderLayout.WEST);
        controlPanel.add(buttonPanel, BorderLayout.EAST);
        // Tambahkan ke backgroundPanel
        backgroundPanel.add(controlPanel, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel();
        // Atur transparansi pada bottomPanel
        bottomPanel.setBackground(new Color(240, 240, 240, 200));
        JButton reportButton = new JButton("Generate Student Report (PDF)");
        reportButton.setBackground(new Color(156, 39, 176));
        reportButton.setForeground(Color.WHITE);
        reportButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        bottomPanel.add(reportButton);
        // Tambahkan ke backgroundPanel
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        // === Tombol Tambah ===
        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String email = emailField.getText();
                Student student = new Student(id, name, email);
                studentDAO.addStudent(student);
                idField.setText("");
                nameField.setText("");
                emailField.setText("");
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        // === Tombol Update ===
        updateButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String email = emailField.getText();
                Student student = new Student(id, name, email);
                studentDAO.updateStudent(student);
                refreshTable();
                idField.setEditable(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat memperbarui: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        // === Tombol Hapus ===
        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Silakan pilih siswa untuk dihapus.");
                return;
            }
            int choice = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data ini?",
                    "Konfirmasi Penghapusan", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                try {
                    int studentID = (Integer) tableModel.getValueAt(selectedRow, 0);
                    studentDAO.deleteStudent(studentID);
                    refreshTable();
                    idField.setText("");
                    nameField.setText("");
                    emailField.setText("");
                    idField.setEditable(true);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Kesalahan saat menghapus data: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });

        // === Tombol Generate Report ===
        reportButton.addActionListener(e -> {
            JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            panel.setOpaque(false); // Transparan

            JTextField minIdField = new JTextField("1");
            JTextField maxIdField = new JTextField("999999");

            panel.add(new JLabel("Min Student ID:"));
            panel.add(minIdField);
            panel.add(new JLabel("Max Student ID:"));
            panel.add(maxIdField);

            int result = JOptionPane.showConfirmDialog(
                    this, panel, "Enter Student ID Range for Report",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int minId = Integer.parseInt(minIdField.getText().trim());
                    int maxId = Integer.parseInt(maxIdField.getText().trim());

                    if (minId > maxId) {
                        JOptionPane.showMessageDialog(this, "Min ID tidak boleh lebih besar dari Max ID!",
                                "Invalid Range", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    JOptionPane progressPane = new JOptionPane(
                            "Generating PDF report... Please wait.",
                            JOptionPane.INFORMATION_MESSAGE, JOptionPane.DEFAULT_OPTION,
                            null, new Object[]{}, null);

                    JDialog progressDialog = progressPane.createDialog(this, "Processing");

                    SwingWorker<Void, Void> worker = new SwingWorker<>() {
                        @Override
                        protected Void doInBackground() throws Exception {
                            ReportGenerator reportGenerator = new ReportGenerator();
                            reportGenerator.generateStudentListPdf(minId, maxId);
                            return null;
                        }

                        @Override
                        protected void done() {
                            progressDialog.dispose();
                            try {
                                get();
                                JOptionPane.showMessageDialog(MainFrame.this,
                                        "Report 'studentList.pdf' berhasil dibuat!\n" +
                                                "Range ID: " + minId + " - " + maxId +
                                                "\nLokasi: src/reports/studentList.pdf",
                                        "Report Generated", JOptionPane.INFORMATION_MESSAGE);
                            } catch (Exception ex) {
                                JOptionPane.showMessageDialog(MainFrame.this,
                                        "Error generating report: " + ex.getMessage(),
                                        "Error", JOptionPane.ERROR_MESSAGE);
                                ex.printStackTrace();
                            }
                        }
                    };

                    worker.execute();
                    progressDialog.setVisible(true);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Masukkan angka yang valid untuk ID!",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });

        // Klik baris tabel
        studentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = studentTable.getSelectedRow();
                if (selectedRow != -1) {
                    idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    emailField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    idField.setEditable(false);
                }
            }
        });

        refreshTable();
        setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> students = studentDAO.getAllStudents();
        for (Student student : students) {
            Object[] row = {student.getStudentId(), student.getName(), student.getEmail()};
            tableModel.addRow(row);
        }
    }
}