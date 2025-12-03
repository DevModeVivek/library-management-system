package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import java.util.ArrayList;

public class App extends Application {
    
    private Stage primaryStage;
    private ArrayList<Book> books;
    
    private Scene mainMenuScene;
    private Scene manageBooksScene;
    private Scene statisticsScene;
    private Scene aboutScene;
    
    private TextField titleField, authorField, yearField, searchField;
    private ListView<Book> bookListView;
    private Label statusLabel;
    private ArrayList<Book> displayedBooks;
    
    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        books = LibraryManager.loadBooks();
        displayedBooks = new ArrayList<>();
        
        createMainMenuScene();
        createManageBooksScene();
        createStatisticsScene();
        createAboutScene();
        
        primaryStage.setTitle("Algoma University Library Management System");
        primaryStage.setScene(mainMenuScene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    private void createMainMenuScene() {
        HBox root = new HBox(40);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ffffff;");
        
        VBox leftSide = new VBox(20);
        leftSide.setAlignment(Pos.CENTER);
        
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image(getClass().getResourceAsStream("/com/Algoma_University_Logo.png"));
            logoView.setImage(logo);
            logoView.setFitWidth(120);
            logoView.setFitHeight(120);
            logoView.setPreserveRatio(true);
            
            Circle clip = new Circle(60);
            clip.setCenterX(60);
            clip.setCenterY(60);
            logoView.setClip(clip);
        } catch (Exception e) {
            Label logoPlaceholder = new Label("AU");
            logoPlaceholder.setStyle("-fx-background-color: #003366; -fx-text-fill: white; " +
                                  "-fx-font-size: 30px; -fx-font-weight: bold; " +
                                  "-fx-pref-width: 120; -fx-pref-height: 120; " +
                                  "-fx-background-radius: 60; -fx-alignment: center;");
            leftSide.getChildren().add(logoPlaceholder);
        }
        
        if (logoView.getImage() != null) {
            leftSide.getChildren().add(logoView);
        }
        
        VBox rightSide = new VBox(25);
        rightSide.setAlignment(Pos.CENTER_LEFT);
        
        Label titleLabel = new Label("Algoma University");
        titleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #003366;");
        
        Label subtitleLabel = new Label("Library Management System");
        subtitleLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #666666;");
        
        VBox buttonBox = new VBox(15);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));
        
        Button manageBooksBtn = new Button("Manage Books");
        Button statisticsBtn = new Button("View Statistics");
        Button aboutBtn = new Button("About");
        Button exitBtn = new Button("Exit");
        
        manageBooksBtn.setPrefSize(180, 35);
        statisticsBtn.setPrefSize(180, 35);
        aboutBtn.setPrefSize(180, 35);
        exitBtn.setPrefSize(180, 35);
        
        manageBooksBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        statisticsBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 14px;");
        aboutBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-size: 14px;");
        exitBtn.setStyle("-fx-background-color: #757575; -fx-text-fill: white; -fx-font-size: 14px;");
        
        manageBooksBtn.setOnAction(e -> switchToManageBooks());
        statisticsBtn.setOnAction(e -> switchToStatistics());
        aboutBtn.setOnAction(e -> switchToAbout());
        exitBtn.setOnAction(e -> primaryStage.close());
        
        buttonBox.getChildren().addAll(manageBooksBtn, statisticsBtn, aboutBtn, exitBtn);
        rightSide.getChildren().addAll(titleLabel, subtitleLabel, buttonBox);
        
        root.getChildren().addAll(leftSide, rightSide);
        
        mainMenuScene = new Scene(root, 600, 400);
    }
    
    private void createManageBooksScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        
        VBox topPane = new VBox(10);
        topPane.setPadding(new Insets(10));
        Label titleLabel = new Label("Manage Books");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        Button backBtn = new Button("Back to Main Menu");
        backBtn.setStyle("-fx-background-color: #757575; -fx-text-fill: white;");
        backBtn.setOnAction(e -> switchToMainMenu());
        
        HBox titleBox = new HBox(20);
        titleBox.setAlignment(Pos.CENTER_LEFT);
        titleBox.getChildren().addAll(backBtn, titleLabel);
        topPane.getChildren().add(titleBox);
        root.setTop(topPane);
        
        VBox leftPane = createAddBookForm();
        root.setLeft(leftPane);
        
        VBox centerPane = createBookListPane();
        root.setCenter(centerPane);
        
        manageBooksScene = new Scene(root, 900, 600);
    }
    
    private VBox createAddBookForm() {
        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(15));
        leftPane.setPrefWidth(250);
        leftPane.setStyle("-fx-border-color: #cccccc; -fx-background-color: #f9f9f9;");
        
        Label formTitle = new Label("Add New Book");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        titleField = new TextField();
        titleField.setPromptText("Book Title");
        
        authorField = new TextField();
        authorField.setPromptText("Author Name");
        
        yearField = new TextField();
        yearField.setPromptText("Publication Year");
        
        Button addButton = new Button("Add Book");
        addButton.setPrefWidth(150);
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addButton.setOnAction(e -> handleAddBook());
        
        leftPane.getChildren().addAll(formTitle, 
            new Label("Title:"), titleField,
            new Label("Author:"), authorField,
            new Label("Year:"), yearField,
            new Label(""), addButton);
        
        return leftPane;
    }
    
    private VBox createBookListPane() {
        VBox centerPane = new VBox(10);
        centerPane.setPadding(new Insets(15));
        
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        searchField = new TextField();
        searchField.setPromptText("Search books...");
        searchField.setPrefWidth(200);
        
        Button searchButton = new Button("Search");
        searchButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        searchButton.setOnAction(e -> handleSearch());
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        refreshButton.setOnAction(e -> handleRefresh());
        
        searchBox.getChildren().addAll(new Label("Search:"), searchField, searchButton, refreshButton);
        
        Label listTitle = new Label("Book List:");
        listTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        bookListView = new ListView<>();
        bookListView.setPrefHeight(300);
        
        HBox actionBox = new HBox(10);
        actionBox.setAlignment(Pos.CENTER);
        
        Button borrowButton = new Button("Borrow Selected");
        borrowButton.setStyle("-fx-background-color: #FF5722; -fx-text-fill: white;");
        borrowButton.setOnAction(e -> handleBorrowBook());
        
        Button returnButton = new Button("Return Selected");
        returnButton.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        returnButton.setOnAction(e -> handleReturnBook());
        
        actionBox.getChildren().addAll(borrowButton, returnButton);
        
        centerPane.getChildren().addAll(searchBox, listTitle, bookListView, actionBox);
        
        return centerPane;
    }
    
    private void createStatisticsScene() {
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        
        Label titleLabel = new Label("Library Statistics");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        int totalBooks = LibraryManager.getTotalBooks(books);
        int borrowedBooks = LibraryManager.getBorrowedBooks(books);
        int availableBooks = LibraryManager.getAvailableBooks(books);
        
        VBox statsBox = new VBox(15);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #cccccc; -fx-padding: 25;");
        
        Label totalLabel = new Label("Total Books: " + totalBooks);
        totalLabel.setStyle("-fx-font-size: 18px;");
        
        Label borrowedLabel = new Label("Borrowed Books: " + borrowedBooks);
        borrowedLabel.setStyle("-fx-font-size: 18px;");
        
        Label availableLabel = new Label("Available Books: " + availableBooks);
        availableLabel.setStyle("-fx-font-size: 18px;");
        
        statsBox.getChildren().addAll(totalLabel, borrowedLabel, availableLabel);
        
        Button backButton = new Button("Back to Main Menu");
        backButton.setPrefSize(150, 35);
        backButton.setStyle("-fx-background-color: #757575; -fx-text-fill: white;");
        backButton.setOnAction(e -> switchToMainMenu());
        
        root.getChildren().addAll(titleLabel, statsBox, backButton);
        
        statisticsScene = new Scene(root, 400, 350);
    }
    
    private void createAboutScene() {
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        
        Label titleLabel = new Label("About");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        VBox infoBox = new VBox(15);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #cccccc; -fx-padding: 25;");
        
        Label universityLabel = new Label("Algoma University");
        universityLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label programLabel = new Label("Computer Science Program");
        programLabel.setStyle("-fx-font-size: 14px;");
        
        Label projectLabel = new Label("Library Management System");
        projectLabel.setStyle("-fx-font-size: 12px;");
        
        Label descLabel = new Label("JavaFX application for managing library books\nwith file-based data storage");
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-alignment: center;");
        
        infoBox.getChildren().addAll(universityLabel, programLabel, projectLabel, descLabel);
        
        Button backButton = new Button("Back to Main Menu");
        backButton.setPrefSize(150, 35);
        backButton.setStyle("-fx-background-color: #757575; -fx-text-fill: white;");
        backButton.setOnAction(e -> switchToMainMenu());
        
        root.getChildren().addAll(titleLabel, infoBox, backButton);
        
        aboutScene = new Scene(root, 400, 400);
    }
    
    private void handleAddBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String yearStr = yearField.getText().trim();
        
        if (title.isEmpty() || author.isEmpty() || yearStr.isEmpty()) {
            showAlert("Please fill in all fields");
            return;
        }
        
        try {
            int year = Integer.parseInt(yearStr);
            Book newBook = new Book(title, author, year, false);
            
            if (LibraryManager.addBook(books, newBook)) {
                titleField.clear();
                authorField.clear();
                yearField.clear();
                searchField.clear();
                refreshBookData();
                showAlert("Book added: " + newBook.getTitle());
            } else {
                showAlert("Failed to save book");
            }
        } catch (NumberFormatException e) {
            showAlert("Year must be a number");
        }
    }
    
    private void handleSearch() {
        String keyword = searchField.getText().trim().toLowerCase();
        
        if (keyword.isEmpty()) {
            displayedBooks.clear();
            displayedBooks.addAll(books);
        } else {
            displayedBooks.clear();
            for (Book book : books) {
                String bookData = (book.getTitle() + " " + book.getAuthor() + " " + book.getYear()).toLowerCase();
                if (bookData.contains(keyword)) {
                    displayedBooks.add(book);
                }
            }
        }
        updateListView();
    }
    
    private void handleRefresh() {
        refreshBookData();
        searchField.clear();
    }
    
    private void handleBorrowBook() {
        Book selectedBook = bookListView.getSelectionModel().getSelectedItem();
        if (selectedBook == null) {
            showAlert("Please select a book");
            return;
        }
        
        if (selectedBook.isBorrowed()) {
            showAlert("Book is already borrowed");
            return;
        }
        
        selectedBook.borrow();
        if (LibraryManager.saveBooks(books)) {
            updateListView();
            showAlert("Book borrowed: " + selectedBook.getTitle());
        } else {
            showAlert("Failed to save changes");
        }
    }
    
    private void handleReturnBook() {
        Book selectedBook = bookListView.getSelectionModel().getSelectedItem();
        if (selectedBook == null) {
            showAlert("Please select a book");
            return;
        }
        
        if (!selectedBook.isBorrowed()) {
            showAlert("Book is not borrowed");
            return;
        }
        
        selectedBook.returnBook();
        if (LibraryManager.saveBooks(books)) {
            updateListView();
            showAlert("Book returned: " + selectedBook.getTitle());
        } else {
            showAlert("Failed to save changes");
        }
    }
    
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Library System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void switchToMainMenu() {
        primaryStage.setScene(mainMenuScene);
    }
    
    private void switchToManageBooks() {
        refreshBookData();
        primaryStage.setScene(manageBooksScene);
    }
    
    private void switchToStatistics() {
        createStatisticsScene();
        primaryStage.setScene(statisticsScene);
    }
    
    private void switchToAbout() {
        primaryStage.setScene(aboutScene);
    }
    
    private void refreshBookData() {
        books = LibraryManager.loadBooks();
        displayedBooks.clear();
        displayedBooks.addAll(books);
        if (bookListView != null) {
            updateListView();
        }
    }
    
    private void updateListView() {
        bookListView.getItems().clear();
        bookListView.getItems().addAll(displayedBooks);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
