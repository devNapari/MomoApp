/**
* Mobile Money USSD Application
* Lab 1 - Exercise 1.2
*
* This program demonstrates variable declaration and
* data types using mobile money user information.
*/
public class UserInfo {
public static void main(String[] args) {
// User personal information
String firstName = "Kwame";
String lastName = "Mensah";
String phoneNumber = "0241234567";
char gender = 'M';
int age = 28;
// Account information
long accountNumber = 1234567890L;
double balance = 1500.75;
boolean isActive = true;
float transactionFee = 0.5f;
// Display user information
System.out.println("========== USER PROFILE ==========");
System.out.println("Name: " + firstName + " " + lastName);
System.out.println("Phone: " + phoneNumber);
System.out.println("Gender: " + gender);
System.out.println("Age: " + age);
System.out.println();
System.out.println("========== ACCOUNT DETAILS ==========");
System.out.println("Account Number: " + accountNumber);
System.out.printf("Balance: GHS %.2f%n", balance);
System.out.println("Account Status: " + (isActive ?
"Active" : "Inactive"));
System.out.printf("Transaction Fee: GHS %.2f%n",
transactionFee);
}
}
