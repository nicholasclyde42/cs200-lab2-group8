# ChocAn Project 4 implementation draft
Requires Java 17 or newer. From this directory run:

    javac -d out src/*.java
    java -cp out Main

Demo IDs: provider 100000001, member 200000001, operator 300000001, manager 400000001. Service codes 100001, 100002, 100003. These are fictional seed data. Enter dates as YYYY-MM-DD. Accounting uses seven calendar days ending on the selected date, based on record entry date. Use today's date for a demo. Reports are written under reports/; directory to provider-directory.txt. Data is saved to chocan.dat after changes. Use only trusted local data files. Delete chocan.dat to reset demo data.

Draft limitations: accounting is manually triggered; automatic scheduling and Acme import are not implemented. Manager reports display on screen; accounting writes files. Report address fields are not yet printed. Operator/manager IDs are simulated, not production authentication. Directory is fixed sample data. CRUD save failures are reported but in-memory changes are not rolled back. Final UML and video are not included. Update the final diagram to match the code and replace author TODOs with truthful attribution consistent with course policy. Review and test all workflows before submission.
