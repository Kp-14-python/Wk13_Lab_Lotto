# Lab6_KushPatel

Import the project folder in Eclipse using **File > Import > Existing Projects into Workspace**. Open **Lotto.launch** with **Run As > Lotto** or select its Java Application configuration under **Run Configurations**. Use JDK 25 or later. The Eclipse build path and launch configuration reference the JavaFX SDK installed on the assignment computer. On another computer, update the three JavaFX library entries and the module path in the launch configuration to point to the local JavaFX SDK.

The project uses MySQL Connector/J 9.7.0. Run schema.sql in MySQL Workbench, and give a local MySQL user INSERT permission on lotto_db.lotto_results. In the project directory, create mysql-local.properties with user= and password= on separate lines. This private file is excluded from Git. View saved draws in Workbench with SELECT * FROM lotto_db.lotto_results ORDER BY run_id;
