package my_project.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    private final ObservableList<ProductRow> products = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        TableView<ProductRow> table = new TableView<>(products);

        TableColumn<ProductRow, String> nameCol = new TableColumn<>("Име");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<ProductRow, Double> qtyCol = new TableColumn<>("Количество");
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        TableColumn<ProductRow, Double> priceCol = new TableColumn<>("Цена");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        table.getColumns().addAll(nameCol, qtyCol, priceCol);

        TextField nameField = new TextField();
        nameField.setPromptText("Име");
        TextField qtyField = new TextField();
        qtyField.setPromptText("Количество");
        TextField priceField = new TextField();
        priceField.setPromptText("Цена");

        Button addBtn = new Button("Добави");
        Button deleteBtn = new Button("Изтрий избрания");
        Label error = new Label();

        addBtn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                if (name.isEmpty()) throw new IllegalArgumentException();
                double qty = Double.parseDouble(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());
                products.add(new ProductRow(name, qty, price));
                nameField.clear();
                qtyField.clear();
                priceField.clear();
                error.setText("");
            } catch (IllegalArgumentException ex) {
                error.setText("Попълни правилно всички полета!");
            }
        });

        deleteBtn.setOnAction(e -> {
            ProductRow selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) products.remove(selected);
        });

        HBox form = new HBox(10, nameField, qtyField, priceField, addBtn, deleteBtn);
        VBox root = new VBox(10, new Label("Склад с наличности"), table, form, error);
        root.setPadding(new Insets(15));
        VBox.setVgrow(table, Priority.ALWAYS);

        stage.setTitle("Склад");
        stage.setScene(new Scene(root, 700, 450));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
