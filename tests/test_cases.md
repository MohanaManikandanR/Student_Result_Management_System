# Manual integration test cases

These are planned checks, not recorded test results. Run against a local demo database.

| Test | Action | Expected result |
|---|---|---|
| Add | Add a new unique ID | Record stored |
| Duplicate | Add the same ID | Rejected |
| Marks | Enter -1, 101 or text | Input rejected |
| Search | Search existing and missing IDs | Correct row or no records |
| Update | Modify marks | Values and grade updated |
| Delete | Delete demo ID | Row removed |
| Persistence | Restart after adding record | Record retained |
| Report | Load only sample records into fresh database | Count 3, total 765, average 85, highest 285 |
| Empty table | Run report against an empty demo database | No records to analyse |
| Connection | Use invalid database credentials | Connection error displayed |

The included Java unit tests require no database and verify grading, totals, averages and defensive copying.
