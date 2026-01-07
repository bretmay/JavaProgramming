## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

📘 What a Library Is Used For (Simple Definition)
A library is a collection of pre‑written, reusable code that solves common problems so you don’t have to write everything from scratch.
Think of it as:
👉 A toolbox full of ready‑made tools you can use in your program.
Instead of reinventing the wheel, you grab the tool that already exists.

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).


Local Install Instructions

VSC Install

🟦 1. Download Visual Studio Code
Go to the official Microsoft download page:
https://code.visualstudio.com/
Click Download for Windows.
This gives you the .exe installer.

🟩 2. Run the Installer
Double‑click the downloaded file and choose:
✔ Add to PATH (important for terminal use)
✔ Register Code as an editor for supported file types
✔ Create a desktop icon (optional)
Then click Install.

🟧 3. Launch VS Code
After installation, open VS Code.
You’ll see the Welcome screen — this is where you’ll install your Java tools.

JAVA Install

🧰 1. Install the JDK (if you haven’t already)
VS Code does not include Java, so you need a JDK installed on Windows.
Recommended:
Eclipse Temurin JDK 21 (LTS)
https://adoptium.net
During installation, make sure these are checked:
✔ Add to PATH
✔ Set JAVA_HOME
You can verify afterward:

🧩 2. Install VS Code Java Extensions
Open VS Code → go to Extensions (left sidebar) and install:
✔ Extension Pack for Java (by Microsoft)
This includes:
- Language Support for Java
- Debugger for Java
- Test Runner
- Maven/Gradle support
- Project Manager
This is the easiest way to get a full Java environment.

3. Create a New Java Project in VS Code
You have two clean options.

Option A — Create a simple Java project (no build tool)
- Press Ctrl+Shift+P
- Type: Java: Create Java Project
- Choose No Build Tools
- Pick a folder
- VS Code generates:
src/
  App.java


Run it by clicking the Run button above main()

Intellij install
You can get a student license for free

🎓 What a JetBrains Student License Is
JetBrains gives full access to all their paid IDEs for free to:
- Enrolled college/university students
- Faculty and instructors
- Accredited educational institutions
This includes:
- IntelliJ IDEA Ultimate
- PyCharm Professional
- WebStorm
- CLion
- Rider
- DataGrip
- All JetBrains tools
The license lasts one year and can be renewed as long as you remain eligible.

🧭 How to Get a JetBrains Student License
Here’s the exact process:
1. Go to the JetBrains Student Page
https://www.jetbrains.com/community/education/#students
2. Choose your verification method
You can verify using:
✔ Your .edu or official school email
✔ Your ISIC card
✔ A document proving enrollment (if needed)
Most people use the school email — it’s instant.
3. JetBrains sends you a confirmation email
Click the link inside to activate your license.
4. Sign in to IntelliJ with your JetBrains account
Open IntelliJ → Log in → Your license activates automatically.


🟦 1. Download IntelliJ IDEA
Go to the official JetBrains download page:
https://www.jetbrains.com/idea/download
Choose:
✔ IntelliJ IDEA Community Edition
(free, perfect for Java teaching)
Click Download.

🟩 2. Run the Installer
Double‑click the downloaded .exe file.
During installation, check these boxes:
✔ Add "bin" folder to PATH
✔ Add launcher to Start Menu
✔ .java file association (optional but helpful)
Then click Install.

🟧 3. Launch IntelliJ
After installation, open IntelliJ IDEA.
On first launch:
- Choose Do not import settings (if asked)
- Select the Dark or Light theme
- Keep default plugins (you can disable heavy ones later)

🟨 4. Install the JDK (if IntelliJ asks)
If IntelliJ doesn’t detect a JDK, it will prompt you.
Choose:
✔ Download JDK
Select Eclipse Temurin 21 (LTS)
IntelliJ will install and configure it automatically.

🟫 5. Create a New Java Project
- Click New Project
- Select Java
- Choose JDK 21
- Click Create
Add a simple file:
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello IntelliJ!");
    }
}


Click the green ▶ button to run it.

