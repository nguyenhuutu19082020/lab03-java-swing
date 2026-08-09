package vn.edu.eaut.lab3;

import javax.swing.*;
import java.awt.*;

public class Bai07MayTinhMini extends JFrame {
    private final JTextField txtA = new JTextField(10);
    private final JTextField txtB = new JTextField(10);
    private final JTextField txtResult = new JTextField(15);
    private final JTextArea txtHistory = new JTextArea(8, 30);

    public Bai07MayTinhMini() {
        setTitle("Bài 7 - Máy tính Mini");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topPanel.add(new JLabel("Số thứ nhất (a):"));
        topPanel.add(txtA);
        topPanel.add(new JLabel("Số thứ hai (b):"));
        topPanel.add(txtB);
        topPanel.add(new JLabel("Kết quả:"));

        txtResult.setEditable(false);
        topPanel.add(txtResult);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("+");
        JButton btnSub = new JButton("-");
        JButton btnMul = new JButton("*");
        JButton btnDiv = new JButton("/");
        JButton btnClear = new JButton("Clear");

        btnPanel.add(btnAdd);
        btnPanel.add(btnSub);
        btnPanel.add(btnMul);
        btnPanel.add(btnDiv);
        btnPanel.add(btnClear);

        btnAdd.addActionListener(e -> tinhToan('+'));
        btnSub.addActionListener(e -> tinhToan('-'));
        btnMul.addActionListener(e -> tinhToan('*'));
        btnDiv.addActionListener(e -> tinhToan('/'));
        btnClear.addActionListener(e -> xoaForm());

        txtHistory.setEditable(false);
        JScrollPane scrollHistory = new JScrollPane(txtHistory);
        scrollHistory.setBorder(BorderFactory.createTitledBorder("Lịch sử phép tính"));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(btnPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.NORTH);
        add(scrollHistory, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void tinhToan(char phetTinh) {
        try {
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            double res = 0;

            if (phetTinh == '/' && Math.abs(b) < 1e-9) {
                JOptionPane.showMessageDialog(this, "Không thể chia cho 0!", "Lỗi chia cho 0", JOptionPane.ERROR_MESSAGE);
                return;
            }

            switch (phetTinh) {
                case '+' -> res = a + b;
                case '-' -> res = a - b;
                case '*' -> res = a * b;
                case '/' -> res = a / b;
            }

            String record = String.format("%.2f %c %.2f = %.2f\n", a, phetTinh, b, res);
            txtResult.setText(String.format("%.2f", res));
            txtHistory.append(record);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaForm() {
        txtA.setText("");
        txtB.setText("");
        txtResult.setText("");
        txtA.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai07MayTinhMini().setVisible(true));
    }
}