import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Appointment {
    String name, date, time;

    Appointment(String name, String date, String time) {
        this.name = name;
        this.date = date;
        this.time = time;
    }

    public String toString() {
        return name + " | " + date + " | " + time;
    }
}

public class AppointmentApp extends JFrame {

    private JTextField nameField, dateField, timeField;
    private DefaultListModel<String> listModel;
    private JList<String> appointmentList;
    private ArrayList<Appointment> appointments;

    public AppointmentApp() {
        setTitle("Appointment Scheduler");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        appointments = new ArrayList<>();

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Date (dd-mm-yyyy):"));
        dateField = new JTextField();
        inputPanel.add(dateField);

        inputPanel.add(new JLabel("Time (hh:mm):"));
        timeField = new JTextField();
        inputPanel.add(timeField);

        JButton addButton = new JButton("Add Appointment");
        inputPanel.add(addButton);

        JButton remindButton = new JButton("Check Reminders");
        inputPanel.add(remindButton);

        add(inputPanel, BorderLayout.NORTH);

        // List Panel
        listModel = new DefaultListModel<>();
        appointmentList = new JList<>(listModel);
        add(new JScrollPane(appointmentList), BorderLayout.CENTER);

        // Button Action
        addButton.addActionListener(e -> addAppointment());
        remindButton.addActionListener(e -> showReminder());
    }

    private void addAppointment() {
        String name = nameField.getText();
        String date = dateField.getText();
        String time = timeField.getText();

        if (name.isEmpty() || date.isEmpty() || time.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Appointment appt = new Appointment(name, date, time);
        appointments.add(appt);
        listModel.addElement(appt.toString());

        nameField.setText("");
        dateField.setText("");
        timeField.setText("");
    }

    private void showReminder() {
        if (appointments.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No appointments scheduled!");
            return;
        }

        String message = "Upcoming Appointments:\n";
        for (Appointment a : appointments) {
            message += a.toString() + "\n";
        }

        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AppointmentApp().setVisible(true);
        });
    }
}