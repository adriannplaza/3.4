package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        // ── MARCO GRIS ──
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #cccccc;");

        // ── COLUMNA IZQUIERDA: FORMULARIO (fondo blanco) ──
        VBox leftColumn = new VBox(15);
        leftColumn.setPadding(new Insets(40, 30, 40, 30));
        leftColumn.setStyle("-fx-background-color: #ffffff;");
        leftColumn.setPrefWidth(350);

        Label lblTituloRegistro = new Label("Registrarse");
        lblTituloRegistro.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        Label lblNombre = new Label("Nombre");
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Ingrese su nombre");

        Label lblCorreo = new Label("Correo");
        TextField txtCorreo = new TextField();
        txtCorreo.setPromptText("Ingrese su correo");

        Label lblContrasena = new Label("Contraseña");
        PasswordField txtContrasena = new PasswordField();
        txtContrasena.setPromptText("Ingrese su contraseña");

        Label lblConfirmar = new Label("Confirmar contraseña");
        PasswordField txtConfirmar = new PasswordField();
        txtConfirmar.setPromptText("Confirme su contraseña");

        Button btnRegistrar = new Button("REGISTRARSE");
        btnRegistrar.setStyle(
            "-fx-background-color: #ff6600; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 10 20;"
        );
        btnRegistrar.setMaxWidth(Double.MAX_VALUE);

        leftColumn.getChildren().addAll(
            lblTituloRegistro,
            lblNombre, txtNombre,
            lblCorreo, txtCorreo,
            lblContrasena, txtContrasena,
            lblConfirmar, txtConfirmar,
            btnRegistrar
        );

        // ── COLUMNA DERECHA: INICIAR SESIÓN (fondo azul) ──
        VBox rightColumn = new VBox(20);
        rightColumn.setPadding(new Insets(40, 30, 40, 30));
        rightColumn.setStyle("-fx-background-color: #3498db;");
        rightColumn.setPrefWidth(300);
        rightColumn.setAlignment(Pos.CENTER);

        Label lblTituloLogin = new Label("Iniciar Sesión");
        lblTituloLogin.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        lblTituloLogin.setTextFill(Color.WHITE);

        Button btnFacebook = new Button("Acceder con Facebook");
        btnFacebook.setStyle(
            "-fx-background-color: #3b5998; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 10 20;"
        );
        btnFacebook.setMaxWidth(Double.MAX_VALUE);

        Button btnTwitter = new Button("Acceder con Twitter");
        btnTwitter.setStyle(
            "-fx-background-color: #00acee; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 10 20;"
        );
        btnTwitter.setMaxWidth(Double.MAX_VALUE);

        Button btnCorreo = new Button("Acceder con Correo");
        btnCorreo.setStyle(
            "-fx-background-color: #ffffff; " +
            "-fx-text-fill: #333333; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 10 20;"
        );
        btnCorreo.setMaxWidth(Double.MAX_VALUE);

        rightColumn.getChildren().addAll(
            lblTituloLogin,
            btnFacebook,
            btnTwitter,
            btnCorreo
        );

        // ── ANIDACIÓN: HBox → VBox (divide en dos columnas) ──
        HBox mainLayout = new HBox(0);
        mainLayout.getChildren().addAll(leftColumn, rightColumn);
        root.setCenter(mainLayout);

        // ── EVENTO DEL BOTÓN REGISTRARSE ──
        btnRegistrar.setOnAction(e -> {
            String nombre = txtNombre.getText();
            String correo = txtCorreo.getText();
            String contrasena = txtContrasena.getText();
            String confirmar = txtConfirmar.getText();

            // 1. Llamar a Validator
            Validator.validarNombre(nombre);
            Validator.validarCorreo(correo);
            Validator.validarContrasena(contrasena);
            Validator.validarConfirmacion(contrasena, confirmar);

            // 2. Mostrar datos por consola
            System.out.println("Nombre: " + nombre);
            System.out.println("Correo: " + correo);
            System.out.println("Contraseña: " + contrasena);
            System.out.println("Confirmar contraseña: " + confirmar);

            // 3. Ventana emergente Alert
            // Paso 1: Importar javafx.scene.control.Alert (ya importado con *)
            // Paso 2: Crear instancia con AlertType (INFORMATION muestra icono de info)
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            // Paso 3: setTitle() define el texto de la barra de título
            alert.setTitle("Registro");
            // Paso 4: setHeaderText(null) oculta la cabecera opcional
            alert.setHeaderText(null);
            // Paso 5: setContentText() es el mensaje principal del diálogo
            alert.setContentText("Registro realizado correctamente");
            // Paso 6: showAndWait() muestra la ventana y bloquea hasta cerrarla
            alert.showAndWait();
        });

        Scene scene = new Scene(root, 700, 500);
        primaryStage.setTitle("Interfaz de Registro");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
