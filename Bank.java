package com.example.bankingsystem;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private String bankName;
    private ObservableList<Customer> customers;
    private ObservableList<BankAccount> accounts;
    private Map<String, Customer> customerMap;
    private Map<String, BankAccount> accountMap;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = FXCollections.observableArrayList();
        this.accounts = FXCollections.observableArrayList();
        this.customerMap = new HashMap<>();
        this.accountMap = new HashMap<>();
    }

    public Customer createCustomer(String name, String email, String phone, String address) {
        String customerId = "CUST" + (customers.size() + 1001);
        Customer customer = new Customer(customerId, name, email, phone, address);
        customers.add(customer);
        customerMap.put(customerId, customer);
        return customer;
    }

    public BankAccount openAccount(Customer customer, String accountType) throws Exception {
        if (customer == null) {
            throw new Exception("Customer not found");
        }

        String accountNumber = "ACC" + (accounts.size() + 10001);
        BankAccount account;

        if (accountType.equalsIgnoreCase("SAVINGS")) {
            account = new SavingsAccount(accountNumber, customer);
        } else if (accountType.equalsIgnoreCase("CURRENT")) {
            account = new CurrentAccount(accountNumber, customer);
        } else {
            throw new Exception("Invalid account type");
        }

        accounts.add(account);
        accountMap.put(accountNumber, account);
        customer.addAccount(account);
        return account;
    }

    public Customer getCustomer(String customerId) {
        return customerMap.get(customerId);
    }

    public BankAccount getAccount(String accountNumber) {
        return accountMap.get(accountNumber);
    }

    public ObservableList<Customer> getCustomers() {
        return customers;
    }

    public ObservableList<BankAccount> getAccounts() {
        return accounts;
    }

    public String getBankName() {
        return bankName;
    }
}
