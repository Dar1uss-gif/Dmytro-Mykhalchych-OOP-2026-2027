package com.mybank.gui;

import com.mybank.domain.Customer;
import com.mybank.domain.Account;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CustomerReportWindow {

    public CustomerReportWindow(List<Customer> customers) {
        JFrame reportFrame = new JFrame("Customer Report");
        reportFrame.setLayout(new BorderLayout());

        StringBuilder report = new StringBuilder("<html><body style='font-family: Arial;'>");
        report.append("<h2 style='text-align:center;'>=== CUSTOMER REPORT ===</h2>");
        report.append("<table border='1' cellpadding='5' cellspacing='0' width='100%'>");
        report.append("<tr style='background-color:#f0f0f0;'>");
        report.append("<th>ID</th><th>Last Name</th><th>First Name</th><th>Account Type</th><th>Balance</th>");
        report.append("</tr>");

        for (int i = 0; i < customers.size(); i++) {
            Customer person = customers.get(i);
            for (int j = 0; j < person.getNumberOfAccounts(); j++) {
                Account selectedAccount = person.getAccount(j);
                String accountKind = selectedAccount.getClass().getSimpleName();
                report.append("<tr>");
                report.append("<td>").append(i).append("</td>");
                report.append("<td>").append(person.getLastName()).append("</td>");
                report.append("<td>").append(person.getFirstName()).append("</td>");
                report.append("<td>").append(accountKind).append("</td>");
                report.append(String.format("<td>$%.2f</td>", selectedAccount.getBalance()));
                report.append("</tr>");
            }
        }
        report.append("</table></body></html>");

        JEditorPane reportPane = new JEditorPane("text/html", report.toString());
        reportPane.setEditable(false);
        reportPane.setPreferredSize(new Dimension(600, 300));

        reportFrame.add(new JScrollPane(reportPane), BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> reportFrame.dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeBtn);
        reportFrame.add(buttonPanel, BorderLayout.SOUTH);

        reportFrame.pack();
        reportFrame.setLocationRelativeTo(null);
        reportFrame.setVisible(true);
    }
}