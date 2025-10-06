# Fix JavaFX Runtime Error in IntelliJ IDEA

## Quick Fix for Running Main.java Directly

Since you're running Main.java directly in IntelliJ IDEA, follow these steps:

### Step 1: Edit Run Configuration
1. Click on the run configuration dropdown (top right, near the Run button)
2. Select "Edit Configurations..."
3. Or go to: **Run → Edit Configurations...**

### Step 2: Add VM Options
In the configuration window:

1. Find the "VM options" field
   - If you don't see it, click "Modify options" and check "Add VM options"

2. Add these VM options:
```
--module-path "C:\Program Files\Java\javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml
```

**IMPORTANT:** Replace `C:\Program Files\Java\javafx-sdk-17.0.2\lib` with your actual JavaFX SDK path.

### Step 3: Find Your JavaFX SDK Path

**Option A - If JavaFX is already in your project:**
- Look in your project's External Libraries
- Find "org.openjfx" libraries
- The path might be in your `.m2\repository\org\openjfx\` folder

**Option B - Use Maven dependencies (Easier):**
Instead of editing VM options manually, do this:

1. Right-click on `pom.xml`
2. Select **Maven → Reload Project**
3. Right-click on `pom.xml` again
4. Select **Run Maven → javafx:run**

This will automatically handle JavaFX libraries!

### Alternative: Create Maven Run Configuration

1. Go to **Run → Edit Configurations...**
2. Click **+** (Add New Configuration)
3. Select **Maven**
4. Name it: "Run Allotmate"
5. In "Command line" field, enter: `clean javafx:run`
6. Click **OK**
7. Now select "Run Allotmate" from dropdown and click Run

## What Was Already Fixed

✅ All compilation errors ("cannot find symbol") are fixed
✅ The code compiles successfully
✅ Just need proper JavaFX runtime configuration

Choose whichever method is easier for you!
