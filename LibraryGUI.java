import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryGUI extends JFrame {
    private Library library;
    private CardLayout cardLayout;
    private JPanel mainContent;

    public LibraryGUI(Library library) {
        this.library = library;

        setTitle("Library Management System");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center

        // Set layout
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(45, 52, 54)); // Professional dark sidebar
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));
        sidebar.setPreferredSize(new Dimension(260, 0));

        JLabel titleLabel = new JLabel("<html>Library<br>Management<br>System</html>");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(titleLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        JButton btnStudents = createSidebarButton("Manage Students", "\uD83C\uDF93"); // 🎓
        JButton btnBooks = createSidebarButton("Manage Books", "\uD83D\uDCDA"); // 📚
        JButton btnIssues = createSidebarButton("Issue Book", "\uD83D\uDCDD"); // 📝
        JButton btnReturn = createSidebarButton("Return Book", "\uD83D\uDCE4"); // 📤

        sidebar.add(btnStudents);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnBooks);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnIssues);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnReturn);

        add(sidebar, BorderLayout.WEST);

        // Main content area
        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(new Color(245, 246, 250)); // Clean light grey background
        mainContent.setBorder(new EmptyBorder(20, 30, 20, 30));

        mainContent.add(createStudentsPanel(), "Students");
        mainContent.add(createBooksPanel(), "Books");
        mainContent.add(createIssuesPanel(), "Issues");
        mainContent.add(createReturnPanel(), "Return");

        add(mainContent, BorderLayout.CENTER);

        // Action Listeners
        btnStudents.addActionListener(e -> cardLayout.show(mainContent, "Students"));
        btnBooks.addActionListener(e -> cardLayout.show(mainContent, "Books"));
        btnIssues.addActionListener(e -> cardLayout.show(mainContent, "Issues"));
        btnReturn.addActionListener(e -> cardLayout.show(mainContent, "Return"));
    }

    private JButton createSidebarButton(String text, String icon) {
        JButton btn = new JButton(icon + "   " + text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setForeground(new Color(223, 230, 233));
        btn.setBackground(new Color(45, 52, 54));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(220, 45));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect listener
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(99, 110, 114));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(45, 52, 54));
            }
        });
        return btn;
    }

    private JPanel createStudentsPanel() {
        return createDataPanel(
                "Student Management",
                new String[]{"Student ID", "Name"},
                new String[]{"Student ID:", "Name:"},
                (inputs, tableModel) -> {
                    String id = inputs[0].getText();
                    String name = inputs[1].getText();
                    if (!id.isEmpty() && !name.isEmpty()) {
                        library.addStudent(id, name);
                        tableModel.addRow(new Object[]{id, name});
                        inputs[0].setText("");
                        inputs[1].setText("");
                        JOptionPane.showMessageDialog(this, "Student added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
        );
    }

    private JPanel createBooksPanel() {
        return createDataPanel(
                "Book Management",
                new String[]{"Book ID", "Title", "Quantity"},
                new String[]{"Book ID:", "Title:", "Qty:"},
                (inputs, tableModel) -> {
                    String id = inputs[0].getText();
                    String title = inputs[1].getText();
                    String qtyStr = inputs[2].getText();
                    if (!id.isEmpty() && !title.isEmpty() && !qtyStr.isEmpty()) {
                        try {
                            int qty = Integer.parseInt(qtyStr);
                            if (qty < 0) throw new NumberFormatException();
                            library.addBook(id, title, qty);
                            tableModel.addRow(new Object[]{id, title, qty});
                            inputs[0].setText("");
                            inputs[1].setText("");
                            inputs[2].setText("");
                            JOptionPane.showMessageDialog(this, "Book added successfully!");
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(this, "Quantity must be a positive number.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
        );
    }

    private JPanel createIssuesPanel() {
        return createDataPanel(
                "Issue Book",
                new String[]{"Student ID", "Book ID", "Date"},
                new String[]{"Student ID:", "Book ID:", "Date (DD-MM-YYYY):"},
                (inputs, tableModel) -> {
                    String sId = inputs[0].getText();
                    String bId = inputs[1].getText();
                    String date = inputs[2].getText();
                    if (!sId.isEmpty() && !bId.isEmpty() && !date.isEmpty()) {
                        int initialIssues = library.issues.size();
                        library.issueBook(sId, bId, date);
                        if (library.issues.size() > initialIssues) {
                            tableModel.addRow(new Object[]{sId, bId, date});
                            inputs[0].setText("");
                            inputs[1].setText("");
                            inputs[2].setText("");
                            JOptionPane.showMessageDialog(this, "Book issued successfully!");
                        } else {
                            JOptionPane.showMessageDialog(this, "Book not available or IDs are invalid.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
        );
    }

    private JPanel createReturnPanel() {
        return createDataPanel(
                "Return Book",
                new String[]{"Returned By User", "Book Returned"},
                new String[]{"Student ID:", "Book ID:"},
                (inputs, tableModel) -> {
                    String sId = inputs[0].getText();
                    String bId = inputs[1].getText();
                    if (!sId.isEmpty() && !bId.isEmpty()) {
                        boolean found = false;
                        for (int i = 0; i < library.issues.size(); i++) {
                            Issue issue = library.issues.get(i);
                            if (issue.studentId.equals(sId) && issue.bookId.equals(bId)) {
                                library.issues.remove(i);
                                found = true;
                                break;
                            }
                        }
                        
                        if (found) {
                            for (Book b : library.books) {
                                if (b.bookId.equals(bId)) {
                                    b.quantity++;
                                    break;
                                }
                            }
                            tableModel.addRow(new Object[]{sId, bId});
                            inputs[0].setText("");
                            inputs[1].setText("");
                            JOptionPane.showMessageDialog(this, "Book returned successfully!");
                        } else {
                            JOptionPane.showMessageDialog(this, "No matching issue record found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
        );
    }

    private JPanel createDataPanel(String titleStr, String[] columnNames, String[] fieldLabels, DataHandler handler) {
        JPanel panel = new JPanel(new BorderLayout(0, 20)); 
        panel.setBackground(new Color(245, 246, 250)); 

        // Header
        JLabel header = new JLabel(titleStr);
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(new Color(45, 52, 54));
        panel.add(header, BorderLayout.NORTH);

        // Table
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(223, 230, 233));
        table.setShowGrid(true);
        table.setGridColor(new Color(223, 230, 233));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(223, 230, 233)));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Bottom Form
        JPanel formContainer = new JPanel(new BorderLayout(10, 10));
        formContainer.setBackground(new Color(245, 246, 250));
        formContainer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(223, 230, 233)),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JPanel formGrid = new JPanel(new GridBagLayout());
        formGrid.setBackground(new Color(245, 246, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField[] textFields = new JTextField[fieldLabels.length];
        
        for (int i = 0; i < fieldLabels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0.0;
            JLabel lbl = new JLabel(fieldLabels[i]);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(new Color(45, 52, 54));
            formGrid.add(lbl, gbc);
            
            gbc.gridx = 1;
            gbc.weightx = 1.0;
            JTextField tf = new JTextField();
            tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            textFields[i] = tf;
            formGrid.add(tf, gbc);
        }

        formContainer.add(formGrid, BorderLayout.CENTER);

        JButton actionBtn = new JButton("Submit");
        actionBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        actionBtn.setBackground(new Color(9, 132, 227));
        actionBtn.setForeground(Color.WHITE);
        actionBtn.setFocusPainted(false);
        // Many look and feels ignore background color unless properly set:
        actionBtn.setOpaque(true);
        actionBtn.setBorderPainted(false); 
        actionBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        actionBtn.setPreferredSize(new Dimension(150, 40));
        actionBtn.addActionListener(e -> handler.handle(textFields, model));
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(new Color(245, 246, 250));
        btnPanel.add(actionBtn);
        
        formContainer.add(btnPanel, BorderLayout.SOUTH);

        panel.add(formContainer, BorderLayout.SOUTH);

        return panel;
    }

    interface DataHandler {
        void handle(JTextField[] inputs, DefaultTableModel tableModel);
    }
}
