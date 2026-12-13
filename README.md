# Lab6_KushPatel

Import the project folder in Eclipse using **File > Import > Existing Projects into Workspace**. Open **Lotto.launch** with **Run As > Lotto** or select its Java Application configuration under **Run Configurations**. Use JDK 25 or later. The Eclipse build path and launch configuration reference the JavaFX SDK installed on the assignment computer. On another computer, update the three JavaFX library entries and the module path in the launch configuration to point to the local JavaFX SDK.

The project includes the Xerial SQLite JDBC driver version 3.50.3.0. Each successful draw saves one row in the SQLite file named `lotto_db` in the working directory. Run `SELECT * FROM lotto_results ORDER BY run_id;` in a SQLite viewer to inspect saved draws. Each new application session starts with an empty history and five available runs.
