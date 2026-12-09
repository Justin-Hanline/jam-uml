# Compiler and runtime commands
JAVAC = "C:\\Users\\justi\\OneDrive\\Documents\\JDK\\jdk-25.0.5.0.3\\bin\\javac.exe"
JAVA = "C:\\Users\\justi\\OneDrive\Documents\\JDK\\jdk-25.0.5.0.3\\bin\\java.exe"

# Directories (relative to your project folder)
SRC_DIR = .
BIN_DIR = bin

# JavaFX configuration
JAVAFX_LIB = "C:\\Users\\justi\\OneDrive\\Documents\\JDK\\javafx-sdk-25.0.5.1\\lib"
MODULES = javafx.controls,javafx.fxml

# Main class name
MAIN_CLASS = FullLMSApp

# Find all .java files in your project folder
SOURCES = $(wildcard $(SRC_DIR)/*.java)

all: compile

# Create bin folder if it doesn't exist, then compile
compile:
	@if not exist $(BIN_DIR) mkdir $(BIN_DIR)
	$(JAVAC) --module-path $(JAVAFX_LIB) --add-modules $(MODULES) -d $(BIN_DIR) $(SOURCES)

# Run the program via 'make run'
run: compile
	$(JAVA) --module-path $(JAVAFX_LIB) --add-modules $(MODULES) -cp $(BIN_DIR) $(MAIN_CLASS)

# Delete compiled .class files via 'make clean'
clean:
	@if exist $(BIN_DIR) rmdir /s /q $(BIN_DIR)

.PHONY: all compile run clean
