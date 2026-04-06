import javax.swing.*;
import java.awt.*;
import com.sun.speech.freetts.*;

public class GUI extends JFrame {
    private myQueue queue = new myQueue();

    private JTextField inputNama;
    private JTextArea areaAntrian;
    private JLabel labelPanggil;

    public GUI() {
        setTitle("Simulasi Antrian Pajak Motor");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔷 PANEL ATAS (INPUT)
        JPanel panelAtas = new JPanel();
        panelAtas.add(new JLabel("Nama:"));
        inputNama = new JTextField(20);
        panelAtas.add(inputNama);

        JButton btnAmbil = new JButton("Ambil Antrian");
        panelAtas.add(btnAmbil);

        add(panelAtas, BorderLayout.NORTH);

        // 🔷 PANEL TENGAH (AREA ANTRIAN)
        areaAntrian = new JTextArea();
        areaAntrian.setEditable(false);
        add(new JScrollPane(areaAntrian), BorderLayout.CENTER);

        // 🔷 PANEL BAWAH (TOMBOL + STATUS)
        JPanel panelBawah = new JPanel();

        JButton btnTampil = new JButton("Tampilkan");
        JButton btnPanggil = new JButton("Panggil");

        panelBawah.add(btnTampil);
        panelBawah.add(btnPanggil);

        labelPanggil = new JLabel("Belum ada yang dipanggil");
        panelBawah.add(labelPanggil);

        add(panelBawah, BorderLayout.SOUTH);

        // ================= EVENT =================

        // Ambil Antrian
        btnAmbil.addActionListener(e -> {
            String nama = inputNama.getText();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!");
                return;
            }

            queue.enqueue(nama);
            inputNama.setText("");

            areaAntrian.setText(queue.display());

            JOptionPane.showMessageDialog(this, "Antrian berhasil diambil!");
        });

        // Tampilkan
        btnTampil.addActionListener(e -> {
            areaAntrian.setText(queue.display());
        });

        // 🔥 Panggil + SUARA
        btnPanggil.addActionListener(e -> {
            Antrian a = queue.dequeue();

            if (a != null) {
                String text = "Nomor " + a.nomor + " - " + a.nama;
                labelPanggil.setText("Dipanggil: " + text);

                // 🔊 SUARA (PASTI JALAN)
                speak("Nomor " + a.nomor + ", atas nama " + a.nama + ", silakan ke loket");

                areaAntrian.setText(queue.display());

            } else {
                JOptionPane.showMessageDialog(this, "Antrian kosong!");
            }
        });
    }

    // 🔊 METHOD SUARA
    private void speak(String text) {
        try {
            String command = "PowerShell -Command \"Add-Type –AssemblyName System.Speech;"
                    + "$speak = New-Object System.Speech.Synthesis.SpeechSynthesizer;"
                    + "$speak.Rate = -2;" // lebih pelan
                    + "$speak.Speak('" + text + "');\"";

            Runtime.getRuntime().exec(command);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔢 ANGKA KE KATA
    private String angkaKeKata(int angka) {
        String[] kata = {
                "", "satu", "dua", "tiga", "empat",
                "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh"
        };

        if (angka <= 10)
            return kata[angka];
        return String.valueOf(angka);
    }
}