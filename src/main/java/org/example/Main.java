// Tugas Modul 8 GUI Programming - Kelompok31
package org.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

class TumpukanUndo {
    private final String[] data;
    private int top = -1;

    TumpukanUndo(int kapasitas) {
        data = new String[kapasitas];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == data.length - 1;
    }

    void push(String nilai) {
        data[++top] = nilai;
    }

    String pop() {
        return data[top--];
    }
}

public class Main extends Application {
    private static final String WATERMARK =
            "Kelompok31";
    private static final String[] PRIORITAS =
            {"Tinggi", "Sedang", "Rendah"};

    private final ObservableList<String> daftar =
            FXCollections.observableArrayList();
    private final TumpukanUndo riwayat =
            new TumpukanUndo(50);
    private Label labelJumlah;
    private Label labelStatus;

    @Override
    public void start(Stage stage) {
        Label judul = new Label("DAFTAR TUGAS KULIAH");
        judul.setFont(Font.font("Arial", 22));
        judul.setTextFill(Color.WHITE);

        TextField inputTugas = new TextField();
        inputTugas.setPromptText("Tulis nama tugas");

        ComboBox<String> pilihPrioritas =
                new ComboBox<>();
        pilihPrioritas.getItems().addAll(PRIORITAS);
        pilihPrioritas.setValue(PRIORITAS[1]);

        Button tombolTambah = new Button("Tambah");
        Button tombolHapus = new Button("Hapus");
        Button tombolUndo = new Button("Undo Hapus");

        ListView<String> tampilanDaftar =
                new ListView<>(daftar);
        tampilanDaftar.setPrefHeight(220);

        labelJumlah = new Label();
        labelJumlah.setTextFill(Color.WHITE);
        labelStatus = new Label("Belum ada tugas.");
        labelStatus.setTextFill(Color.LIGHTGREEN);
        Label labelMark = new Label(WATERMARK);
        labelMark.setTextFill(Color.LIGHTGRAY);
        perbaruiJumlah();

        tombolTambah.setOnAction(e -> {
            tambahTugas(inputTugas.getText().trim(),
                    pilihPrioritas.getValue());
            inputTugas.clear();
        });
        tombolHapus.setOnAction(e -> hapusTugas(
                tampilanDaftar.getSelectionModel()
                        .getSelectedIndex()));
        tombolUndo.setOnAction(e -> undoHapus());

        HBox barisInput = new HBox(10,
                inputTugas, pilihPrioritas, tombolTambah);
        barisInput.setAlignment(Pos.CENTER);
        HBox barisTombol = new HBox(10,
                tombolHapus, tombolUndo);
        barisTombol.setAlignment(Pos.CENTER);

        VBox root = new VBox(12, judul, barisInput,
                tampilanDaftar, barisTombol,
                labelJumlah, labelStatus, labelMark);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: "
                + "linear-gradient(to bottom right, "
                + "#1D2B3A, #2E4057);");

        stage.setTitle("Daftar Tugas Kuliah");
        stage.setScene(new Scene(root, 520, 560));
        stage.show();
    }

    private void tambahTugas(String nama,
                             String prioritas) {
        if (nama.isEmpty()) {
            labelStatus.setText(
                    "Nama tugas tidak boleh kosong!");
        } else {
            daftar.add("[" + prioritas + "] " + nama);
            labelStatus.setText("Tugas ditambahkan.");
        }
        perbaruiJumlah();
    }

    private void hapusTugas(int indeks) {
        if (indeks < 0) {
            labelStatus.setText(
                    "Pilih tugas yang akan dihapus!");
        } else if (riwayat.isFull()) {
            labelStatus.setText("Riwayat hapus penuh!");
        } else {
            riwayat.push(daftar.remove(indeks));
            labelStatus.setText("Tugas dihapus.");
        }
        perbaruiJumlah();
    }

    private void undoHapus() {
        if (riwayat.isEmpty()) {
            labelStatus.setText(
                    "Riwayat hapus masih kosong!");
        } else {
            daftar.add(riwayat.pop());
            labelStatus.setText("Tugas dikembalikan.");
        }
        perbaruiJumlah();
    }

    private int hitungPrioritasTinggi() {
        int jumlah = 0;
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).startsWith(
                    "[" + PRIORITAS[0] + "]")) {
                jumlah++;
            }
        }
        return jumlah;
    }

    private void perbaruiJumlah() {
        labelJumlah.setText("Total: " + daftar.size()
                + " tugas | Prioritas tinggi: "
                + hitungPrioritasTinggi());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
