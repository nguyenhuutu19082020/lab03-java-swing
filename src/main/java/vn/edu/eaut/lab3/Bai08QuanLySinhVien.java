package vn.edu.eaut.lab3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Bai08QuanLySinhVien extends JFrame {
    private final JTextField txtMaSV = new JTextField();
    private final JTextField txtHoTen = new JTextField();
    private final JTextField txtDiemTB = new JTextField();

    private final DefaultTableModel tableModel;
    private final JTable table;
    private final List<Student> studentList = new ArrayList<>();

    public Bai08QuanLySinhVien() {
        setTitle("Bài 8 - Quản lý Sinh viên");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sinh viên"));
        inputPanel.add(new JLabel("Mã SV:"));
        inputPanel.add(txtMaSV);
        inputPanel.add(new JLabel("Họ tên:"));
        inputPanel.add(txtHoTen);
        inputPanel.add(new JLabel("Điểm TB:"));
        inputPanel.add(txtDiemTB);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Thêm");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnClear = new JButton("Làm mới");

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(inputPanel, BorderLayout.CENTER);
        topContainer.add(btnPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(new String[]{"Mã SV", "Họ Tên", "Điểm TB", "Xếp Loại"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollTable = new JScrollPane(table);

        add(topContainer, BorderLayout.NORTH);
        add(scrollTable, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> themSinhVien());
        btnEdit.addActionListener(e -> suaSinhVien());
        btnDelete.addActionListener(e -> xoaSinhVien());
        btnClear.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> hienThiDongDaChon());

        setSize(600, 450);
        setLocationRelativeTo(null);
    }

    private void themSinhVien() {
        try {
            String ma = txtMaSV.getText().trim();
            String ten = txtHoTen.getText().trim();
            double diem = Double.parseDouble(txtDiemTB.getText().trim());

            if (ma.isEmpty() || ten.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ Mã SV và Họ tên!");
                return;
            }
            if (diem < 0 || diem > 10) {
                JOptionPane.showMessageDialog(this, "Điểm TB phải từ 0 đến 10!");
                return;
            }

            Student st = new Student(ma, ten, diem);
            studentList.add(st);
            tableModel.addRow(new Object[]{st.getMaSV(), st.getHoTen(), st.getDiemTB(), st.getXepLoai()});
            lamMoi();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Điểm TB phải là số hợp lệ!");
        }
    }

    private void suaSinhVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần sửa!");
            return;
        }

        try {
            String ma = txtMaSV.getText().trim();
            String ten = txtHoTen.getText().trim();
            double diem = Double.parseDouble(txtDiemTB.getText().trim());

            Student st = studentList.get(selectedRow);
            st.setMaSV(ma);
            st.setHoTen(ten);
            st.setDiemTB(diem);

            tableModel.setValueAt(ma, selectedRow, 0);
            tableModel.setValueAt(ten, selectedRow, 1);
            tableModel.setValueAt(diem, selectedRow, 2);
            tableModel.setValueAt(st.getXepLoai(), selectedRow, 3);

            lamMoi();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Điểm TB phải là số hợp lệ!");
        }
    }

    private void xoaSinhVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa!");
            return;
        }

        studentList.remove(selectedRow);
        tableModel.removeRow(selectedRow);
        lamMoi();
    }

    private void hienThiDongDaChon() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtMaSV.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtHoTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtDiemTB.setText(tableModel.getValueAt(selectedRow, 2).toString());
        }
    }

    private void lamMoi() {
        txtMaSV.setText("");
        txtHoTen.setText("");
        txtDiemTB.setText("");
        table.clearSelection();
        txtMaSV.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai08QuanLySinhVien().setVisible(true));
    }
}