/**
* Mobile Money USSD Application
* Lab 1 - Exercise 1.3
*
* This program demonstrates type casting in the context
* of mobile money transactions.
*/
public class TransactionCalculation {
public static void main(String[] args) {
// Transaction amounts
double transferAmount = 250.75;
double feePercentage = 0.015; // 1.5%
// Calculate fees
double transactionFee = transferAmount * feePercentage;
double totalDeduction = transferAmount + transactionFee;
// Implicit casting (widening)
int amountAsInt = (int) transferAmount;
System.out.println("Transfer Amount (truncated): " +
amountAsInt);
// Explicit casting (narrowing)
int feeInPesewas = (int) (transactionFee * 100);
System.out.println("Fee in Pesewas: " + feeInPesewas);
// String to number conversion
String balanceStr = "5000.50";
double balance = Double.parseDouble(balanceStr);
System.out.println("Parsed Balance: " + balance);
// Display transaction summaryCommentHighlight 10
System.out.println();
System.out.println("========== TRANSACTION SUMMARY==========");
System.out.printf("Transfer Amount: GHS %.2f%n",
transferAmount);
System.out.printf("Transaction Fee: GHS %.2f%n",
transactionFee);
System.out.printf("Total Deduction: GHS %.2f%n",
totalDeduction);
System.out.printf("Remaining Balance: GHS %.2f%n",
balance - totalDeduction);
}
}