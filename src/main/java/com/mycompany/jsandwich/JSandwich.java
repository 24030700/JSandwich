/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwich;

// JSandwich.java
// Sublime Sandwich Shop with Large List Boxes

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwich extends JFrame implements ActionListener
{
    // Large list boxes
    JList<String> sandwichList;
    JList<String> breadList;

    JLabel priceLabel;

    // Sandwich prices
    double[] sandwichPrices = {75.00, 60.00, 45.00};

    // Bread prices
    double[] breadPrices = {10.00, 11.00, 19.00};

    public JSandwich()
    {
        // Sandwich options
        String[] sandwiches =
        {
            "oxtail",
            "chicken",
            "Vegetarian"
        };

        // Bread options
        String[] breads =
        {
            "White Bread",
            "Brown Bread",
            "Rye"
        };

        // Create large list boxes
        sandwichList = new JList<>(sandwiches);
        breadList = new JList<>(breads);

        // Set visible rows
        sandwichList.setVisibleRowCount(3);
        breadList.setVisibleRowCount(3);

        // Select first item by default
        sandwichList.setSelectedIndex(0);
        breadList.setSelectedIndex(0);

        // Scroll panes for lists
        JScrollPane sandwichPane =
                new JScrollPane(sandwichList);

        JScrollPane breadPane =
                new JScrollPane(breadList);

        // Button
        JButton button =
                new JButton("Display Price");

        button.addActionListener(this);

        // Price label
        priceLabel =
                new JLabel("Total Price: R0.00");

        // Layout
        setLayout(new GridLayout(4, 2, 10, 10));

        // Add components
        add(new JLabel("Choose Sandwich Ingredient"));
        add(new JLabel("Choose Bread Type"));

        add(sandwichPane);
        add(breadPane);

        add(button);
        add(priceLabel);

        // Window settings
        setTitle("Sublime Sandwich Shop");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Calculate total price
    public void actionPerformed(ActionEvent e)
    {
        int sandwichChoice =
                sandwichList.getSelectedIndex();

        int breadChoice =
                breadList.getSelectedIndex();

        double total =
                sandwichPrices[sandwichChoice]
              + breadPrices[breadChoice];

        priceLabel.setText(
                "Total Price: R" + total);
    }

    // Main method
    public static void main(String[] args)
    {
        new JSandwich();
    }
}

