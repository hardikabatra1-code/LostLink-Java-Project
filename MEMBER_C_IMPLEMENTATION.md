# Member C implementation

This implementation follows the roadmap scoring: category 30, color 25, location 25, date 20; minimum accepted score 50. Date matches are accepted within two calendar days. Location comparison is case-insensitive and accepts exact or contained location text.

## Matching files
- `matching/MatchCriteria.java`, `CategoryMatcher.java`, `ColorMatcher.java`, `LocationMatcher.java`, `DateMatcher.java`, `SimilarityCalculator.java`, `MatchingDAO.java`, `MatchingEngine.java`
- Existing `matching/MatchResult.java` is reused.

## Recovery files
- `recovery/RecoveryRequest.java`, `RecoveryDAO.java`, `RecoveryService.java`, `VerificationService.java`

## Application integration
- Lost/found reporting collects item color.
- Lost-item reporting captures the generated item ID and stores a private verification detail as a salted hash.
- Student dashboard option 4 lists qualifying matches and allows the owner to request recovery.
- The recovery service checks ownership, open found-item status, qualifying match, and verification detail before creating a PENDING request.

## Database setup
For a fresh installation, execute `sql/lostlink.sql`. For an existing Member A/B database, back it up and execute `sql/member_c_schema.sql` instead. Do not execute both. The original uploaded `sql/lostlink.sql` was empty; the fresh-install script now creates the schema expected by this project.

## Verification security
Verification details are not stored as plaintext. `VerificationService` uses PBKDF2-HMAC-SHA256 with a random salt and 210,000 iterations. Five failed attempts trigger a 15-minute lock. The console does not print the entered verification detail.

## Build and run
See `QUICK_START.md` for Windows database, compile, run, and GitHub steps.

## Validation status
All Java source files compile against the included MySQL Connector/J JAR. A live database integration test still needs to be run against the user's MySQL server.
