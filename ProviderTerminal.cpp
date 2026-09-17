#include "ProviderTerminal.h"
#include <iostream>
#include <cctype>

using namespace std;

void ProviderTerminal::providerMenu() {
    int choice;

do {
    cout << '\n--- Provider Menu ---' << endl;
    cout << "1. Record Service" << endl;
    cout << "2. Request Provider Directory" << endl;
    cout << "3. Exit" << endl;
    cout << "Enter your choice: ";
    cin >> choice;

    switch (choice) {
        case 1:
            recordService();
            break;
        case 2:
            cout << "Request Provider Directory" << endl;
            break;
        case 3:
            cout << "Exiting Provider Menu." << endl;
            break;
        default:
            cout << "Invalid choice. Please try again." << endl;
    }
  } while (choice != 3);

}


void ProviderTerminal::recordService() {
    string memberNumber;
    string serviceDate;

    cout << "\n--- Record Service ---" << endl;

    cout << "Enter member number: ";
    cin >> memberNumber;

     // Check that the member number has exactly 9 characters
    if (memberNumber.length() != 9) {
        cout << "Invalid member number. Must be 9 digits." << endl;
        return;
    }

    // Check that every character is a digit
    for (char c : memberNumber) {
        if (!isdigit(c)) {
            cout << "Invalid member number. Must contain only digits." << endl;
            return;
        }
    }

    cout << "Member number format is valid." << endl;


    cout << "Enter date of service (MM-DD-YYYY): ";
    cin >> serviceDate;

    cout << "\nService information entered:" << endl;
    cout << "Member Number: " << memberNumber << endl;
    cout << "Service Date: " << serviceDate << endl;
}
