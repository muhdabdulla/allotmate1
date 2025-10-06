# How to Run Allotmate Application

## The compilation errors have been fixed!

The "cannot find symbol" errors for DataManager, College, and Branch are now resolved.

## Running the Application

Since you're getting "JavaFX runtime components are missing", you need to run the application using the JavaFX Maven plugin instead of running Main.java directly.

### Option 1: Using Maven (Recommended)
If you have Maven installed, run:
```bash
mvn clean javafx:run
```

### Option 2: Using Maven Wrapper (if mvnw exists in your project)
```bash
./mvnw clean javafx:run    # On Linux/Mac
mvnw.cmd clean javafx:run  # On Windows
```

### Option 3: Configure IntelliJ IDEA / Eclipse

**For IntelliJ IDEA:**
1. Go to Run → Edit Configurations
2. Click + and select "Maven"
3. Name it "Run Allotmate"
4. In "Command line" enter: `clean javafx:run`
5. Click OK and run

**For Eclipse:**
1. Right-click on pom.xml
2. Select Run As → Maven build...
3. In Goals, enter: `clean javafx:run`
4. Click Run

### Option 4: Add VM Options (if running Main.java directly)
If you want to run Main.java directly from your IDE, you need to add VM options:

1. Go to Run → Edit Configurations → Main
2. Add these VM options:
```
--module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
```

Replace `path/to/javafx-sdk/lib` with the actual path to JavaFX SDK on your system.

## What Was Fixed

1. ✅ Created missing `Result.java` enum
2. ✅ Fixed imports in `Main.java`
3. ✅ Fixed imports in `LoginController.java`
4. ✅ Fixed imports in `StudentDashboardController.java`
5. ✅ All "cannot find symbol" compilation errors resolved

The application should now compile and run successfully using the methods above!
