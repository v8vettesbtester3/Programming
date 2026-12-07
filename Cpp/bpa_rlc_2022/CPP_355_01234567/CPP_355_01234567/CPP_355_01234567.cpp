// 01234567
// 
// CPP_355_01234567.cpp : This file contains the 'main' function. Program execution begins and ends there.
//
/* Menu data file is like this:
Bread 3.99
Milk 2.99
Cheese 4.99
Porkchop 5.24
Eggs 1.99
Rice 2.49
Broccoli 1.49
Carrot 0.99
Cereal 3.49
Pizza 4.99
*/

#include <iostream>
#include <string>       // 4. reqired to use strings, as read from file.
#include <vector>       // 4. required to use the vector-type of collection.
#include <fstream>      // 3. required to read a file.
#include <sstream>      // 8. needed to separate each line of the file into individual strings

using namespace std;    // 4. required to properly recognize string and vector

bool readFile(string path, vector<string>& items, vector<double>& costs);   // 5. declare the function to read the file
int getSumFromText(string str);     // 21. declare the required function to get the number of items in an order
double getCostFromText(vector<string> tokens, vector<string> items, vector<double> costs);  // 21. declare required function to get the total cost of the order.

int main()
{
    // 4. collections to hold values read from the file.
    vector<string> items;
    vector<double> costs;

    // 5. call a function to read the input file and store its data in the items and costs vectors.
    // the vectors items and costs are filled with data from the file.
    // if readFile returns true, the file was found and successfully opened.  If it returns false, it failed.
    if (readFile("menu.txt", items, costs)) {
        // 12. successfully opened the file


        // 13. check to see if anything was read from the file.
        if (items.size() > 0) {
            // 14. something was read from the file.  Print the menu.

            cout << "Store Menu: " << endl;
            for (int i = 0; i < items.size(); i++) {
                cout << "  " << items[i] << " for $" << costs[i] << endl;
            }

            // 15. Ask for the first order.
            cout << endl << "Enter order in format of Num1 Item1 Num2 Item2 ..." << endl;

            // 16. Go into a loop of reading the user's order, checking for "exit", 
            // processing the order and asking for the next order.
            string inLine;  // this holds the text of the user's order
            while (getline(cin, inLine)) {

                // 17. check for "exit" and quit if found
                if (strcmp(inLine.c_str(), "exit") == 0) break; // if inLine is "exit" leave the while loop.

                // 18. Break up the line of the user's order into a vector of individual strings (like step 9).
                vector<string> tokens;      // make a vector of strings to hold the individual strings in the line
                string val;                 // each individual string in the line is stored here, one at a time
                stringstream sstr(inLine);  // treat this line from the console as a stream of strings
                // at this point inLine is like "2 Bread 3 Milk"

                while (sstr >> val) {       // extract each string from the line, one at a time
                    // val is an individual string from the line
                    tokens.push_back(val);  // append this individual string to the vector of idividual strings
                }
                // at this point, the vector tokens is like ["2", "Bread", "3", "Milk"]

                // 19. Check that there is a even number of tokens (quantity, item pairs)
                if (tokens.size() % 2 != 0) {
                    // odd number of tokens
                    cout << "Improper number of tokens - ensure that input is in format of Num1 Item1 Num2 Item2 ..." << endl;
                    continue;   // loop around for next order.
                }

                // 20. Call the specified functions to get the number of items and the total cost of the items.
                int sum = getSumFromText(inLine);
                double cost = getCostFromText(tokens, items, costs);

                // 33. check that more than zero items were ordered.
                if (sum > 0) {
                    // 33. More than zero items were ordered.

                    // 34. check that the ordered items were found in the menu.
                    if (cost > 0.0) {
                        // 34. ordered items were found in the menu.

                        // 35. output the summary of the order:
                        cout << "Purchasing " << sum << " items for $" << cost << endl;
                    }
                    else {
                        // 34. items in the order were not in the menu.
                        cout << "No items were found in the menu.  Please enter again." << endl;
                    }
                }
                else {
                    // 33. No items were ordered
                    cout << "No quantity was defined in the input.  Please enter again." << endl;
                }
                // 36. Ask for the next order.
                cout << endl << "Enter order in format of Num1 Item1 Num2 Item2 ..." << endl;

            }


        }
        else {
            // 14. nothing was read from the file.
            cout << "No items loaded from the menu file." << endl;
        }
    }
    else {
        // 12. failed to open the file.
        cout << "Error loading menu file." << endl;
    }

}

// 5. function to read the file
bool readFile(string path, vector<string>& items, vector<double>& costs) {
    // reads the file at path and stores the input data in items and costs.
    // returns true if successful, false if not.

    // 6. Open the file for input
    ifstream file(path);

    // 7. Test whether the file is successfully opened.
    if (!file.is_open()) return false;  // file is not open, so return false right now.

    // 8. otherwise, read the file.
    string line = "";   // each line of the file is read into this variable.

    while (getline(file, line)) {   // read a line from the file
        // 9. break up the line into individual strings
        vector<string> tokens;      // make a vector of strings to hold the individual strings in the line
        string val;                 // each individual string in the line is stored here, one at a time
        stringstream sstr(line);    // treat this line from the file as a stream of strings
                                    // at this point line is like "Bread 3.99"
                                    
        while (sstr >> val) {       // extract each string from the line, one at a time
            // val is an individual string from the line
            tokens.push_back(val);  // append this individual string to the vector of idividual strings
        }
        // at this point, the vector tokens is like ["Bread", "3.99"]

        // 10. unpack the tokens vector into an item and a cost.
        items.push_back(tokens[0]); // the first individual string is an item
        costs.push_back(stod(tokens[1]));   // the second individual string is a cost; stod() converts string to double
    }

    // 11. file reading is successful, so return true.
    // items and costs are passed by reference, so their values are passed back to the caller.
    return true;
}



// 21. Required function to get the total number of items in an order.
int getSumFromText(string str) {
    // the input str is the entire order string.

    // 22. pull out the digits, making a string of just quantities separated by spaces.
    // Do this by reading through the string and overwriting all non-digits with a space character.
    // At this point, str is like "2 Bread 3 Milk"
    for (int i = 0; i < (int)str.size(); i++) {
        if (isdigit(str[i])) continue;  // it's a digit, leave as is
        else str[i] = ' ';  // overwrite a non-digit with a space
    }
    // At this point, str is like "2       3     "

    // 23. make a string stream and read out one string at a time as an integer
    stringstream sstr(str);
    int num = 0;
    int sum = 0;
    while (sstr >> num) {
        sum += num; // add up the individual numbers
    }

    // 24. return the sum, which is the total number of items in the order
    return sum;
}


// 21. Required function to get the total cost of an order.
double getCostFromText(vector<string> tokens, vector<string> items, vector<double> costs) {
    // tokens is a vector of strings like this: ["2", "Bread", "3", "Milk"].

    double totalCost = 0;

    // 25. Loop over tokens, 2 at a time.
    for (int i = 0; i < tokens.size(); i += 2) {
        // i is the index of a quantity
        // i+1 is the index of an item


        // 26. Verify that the token at index i is a number
        bool isANumber = true;
        if (tokens[i].empty()) {
            isANumber = false;  // not a number if it's an empty string
        }
        else if (tokens[i].find_first_not_of("0123456789") != string::npos) {
            isANumber = false;  // not a number if it contains anything other than numerals.
        }

        if (isANumber) {
            // 27. it is a number.

            // 28. convert the quantity string into an integer
            int num = atoi(tokens[i].c_str());

            // 29. get the item string
            string item = tokens[i + 1];

            // 30. look for this item from the order in the items vector (from the file).
            bool found = false; // set true if it is found in the vector.
            int j = 0;  // initialize this here because it will be needed beyond the loop
            for (j = 0; j < items.size() && !found; j++) {
                if (item == items[j]) {
                    found = true;   // have found it
                    break;  // leave the loop without changing j
                }
            }

            // 31. if the item was found, calculate the product of the number ordered and the item's cost, add to running total
            if (found) {
                totalCost += costs[j] * double(num);
            }
            else {
                cout << item << " was not found!" << endl;
            }

        }
        else {
            // 27. it is not a number.
            cout << tokens[i] << " is not a number!  Please verify format." << endl;
        }

    }

    // 32. return the total cost
    return totalCost;
}