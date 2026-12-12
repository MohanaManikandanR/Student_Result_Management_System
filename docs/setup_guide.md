# Setup guide (Windows PowerShell)

1. Install JDK 11+, MySQL Server 8.0.16+ and optionally MySQL Workbench. Start the server.
2. Execute `database/schema.sql` using Workbench. Optionally run `database/sample_data.sql` once on a fresh database.
3. Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/), extract the JAR and place it in a local `lib/` folder at the repository root.
4. Open the repository root in VS Code. Configure credentials and run:

```powershell
$env:DB_USER = "root"
$credential = Get-Credential -UserName $env:DB_USER -Message "Enter MySQL password"
$env:DB_PASSWORD = $credential.GetNetworkCredential().Password
javac --release 11 -d out src/DatabaseConnection.java src/StudentResultManagement.java
java -cp "out;lib/*" StudentResultManagement
```

The default URL is `jdbc:mysql://localhost:3306/student_results`. Set `DB_URL` if necessary. Use a restricted local database user where possible. Never commit credentials or the connector JAR. On Linux/macOS use `:` as the classpath separator instead of `;`.

If connection fails, check the server, credentials, schema and connector JAR. If `javac` is not recognised, install a JDK and configure PATH.
