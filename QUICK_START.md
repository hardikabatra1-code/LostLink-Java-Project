# LostLink — quick start (Windows)

## 1. Extract the ZIP
Extract `LostLink-Member-C-Implemented.zip`. Open the extracted `LostLink-Java-Project-master` folder in VS Code or IntelliJ.

## 2. Create the database (choose ONE path)

**Fresh setup:** Open MySQL Workbench, connect to your local MySQL server, open `sql/lostlink.sql`, and execute the entire script. It creates `lostlink_db` plus all required tables.

**Existing Member A/B database:** Back up `lostlink_db` first, then execute `sql/member_c_schema.sql`. Do NOT run both scripts: the migration adds `item_color`, which the fresh-install script already includes.

## 3. Configure the database login
Open PowerShell in the project folder and set credentials for this terminal window (replace the values with your own MySQL account):

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Do not commit your real database password to GitHub.

## 4. Compile
Run from the project root:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -cp "lib/mysql-connector-j-26.10.0.jar" -d out $files
```

A successful compile returns to the prompt without errors.

## 5. Run

```powershell
java -cp "out;lib/mysql-connector-j-26.10.0.jar" main.Main
```

Register a STUDENT account in the app, log in, report a lost item and set a private verification detail (at least 4 characters). Report a found item from a second account, then use **4. Find Matches / Request Recovery** from the lost item's owner account.

## 6. Push to GitHub
In the project folder, use GitHub Desktop: **Add an existing repository** (select this extracted folder if it is already a Git repository), review the changed files, commit with message `Implement Member C matching and recovery`, then **Push origin**. If the folder is not a Git repository, clone your team's repository first and copy the updated project files into that clone before committing.

## Notes
- Matching weights: category 30%, color 25%, location 25%, date 20%; minimum score 50%.
- Date matching accepts dates within two calendar days.
- Verification details are stored as salted PBKDF2-HMAC-SHA256 hashes, not plaintext.
- The Java source compiles, but a live database test still requires your MySQL server, schema, and credentials.
