package com.gabriel.draw.view;

import com.gabriel.drawfx.ActionCommand;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.net.URL;

public class DrawingToolBar extends JToolBar {
    private JButton undoButton;
    private JButton redoButton;

    public DrawingToolBar(ActionListener actionListener){
        // Undo button
        undoButton = new JButton();
        String undoImgLocation = "images/UndoButton.png";
        URL undoImageURL = DrawingToolBar.class.getResource(undoImgLocation);

        undoButton.setActionCommand(ActionCommand.UNDO);
        undoButton.setToolTipText("Undo");
        undoButton.addActionListener(actionListener);
        undoButton.setIcon(new ImageIcon(undoImageURL, "Undo"));
        undoButton.setEnabled(false); // Initially disabled
        add(undoButton);

        // Redo button
        redoButton = new JButton();
        String redoImgLocation = "images/RedoButton.png";
        URL redoImageURL = DrawingToolBar.class.getResource(redoImgLocation);

        redoButton.setActionCommand(ActionCommand.REDO);
        redoButton.setToolTipText("Redo");
        redoButton.addActionListener(actionListener);
        redoButton.setIcon(new ImageIcon(redoImageURL, "Redo"));
        redoButton.setEnabled(false); // Initially disabled
        add(redoButton);

        // Ellipse button
        JButton button = new JButton();
        String imgLocation = "images/"
                + "EllipseButton"
                +".png";
        URL imageURL = DrawingToolBar.class.getResource(imgLocation);

        button.setActionCommand(ActionCommand.ELLIPSE);
        button.setToolTipText("Ellipse");
        button.addActionListener(actionListener);
        button.setIcon(new ImageIcon(imageURL, "Ellipse"));
        add(button);

        // Line button
        button = new JButton();
        imgLocation = "images/"
                + "LineButton"
                +".png";
        imageURL = DrawingToolBar.class.getResource(imgLocation);

        button.setActionCommand(ActionCommand.LINE);
        button.setToolTipText("Line");
        button.addActionListener(actionListener);
        button.setIcon(new ImageIcon(imageURL, "Line"));
        add(button);

        // Rectangle button
        button = new JButton();
        imgLocation = "images/"
                + "RectangleButton"
                +".png";
        imageURL = DrawingToolBar.class.getResource(imgLocation);

        button.setActionCommand(ActionCommand.RECT);
        button.setToolTipText("Rectangle");
        button.addActionListener(actionListener);
        button.setIcon(new ImageIcon(imageURL, "Rectangle"));
        add(button);
    }

    public void setUndoEnabled(boolean enabled) {
        undoButton.setEnabled(enabled);
    }

    public void setRedoEnabled(boolean enabled) {
        redoButton.setEnabled(enabled);
    }
}