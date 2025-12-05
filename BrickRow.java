/*
Hali Walker
10/ 4/ 2024
Comp 167 Section: 1
This class contains information for creating one row of bricks for a level. Different rows are designed by 'masking' whether a singular brick is visible or not (true or false values) for various row patterns.
 */
package edu.ncat.brickbreakerbackend;

import javafx.scene.paint.Color;

/**
 * creates a default BrickRow object which then could be set using helper methods when reading in files
 */
public class BrickRow {
    //Instantiating private methods to use in other methods
    private int pointValue;

    private Color color;
    private boolean[] brickMask;

    /**
     * creates BrickRow object and sets default values for a row which then could be set using helper methods when reading in files
     */
    public BrickRow() {
        pointValue = 0;
        color = color.WHITE;
        brickMask = new boolean[0];
    }

    /**
     * creates BrickRow object and assigns given values for a row
     * @param pointValue
     * @param color
     * @param bMask
     * parameters assign given values upon creating the object
     */
    public BrickRow(int pointValue, Color color, String bMask) {
        this.pointValue = pointValue;
        this.color = color;
        this.brickMask = new boolean[bMask.length()];
        //iterates through brickMask Array to set visibility (true or false)
        for (int i = 0; i < brickMask.length; i++){
            brickMask[i] = bMask.charAt(i) == '1';
        }

    }

    /**
     *
     * @returns the point value per brick row used when writing out to a file
     */
    public int getPointValue() {
        return pointValue;
    }

    /**
     *
     * @param pointValue
     * sets a given point value per brick row used when reading in from a value
     */
    public void setPointValue(int pointValue) {
        this.pointValue = pointValue;
    }

    /**
     *
     * @returns the color (RGB values) per row used when writing out to a file
     */
    public Color getColor() {
        return color;
    }

    /**
     *
     * @param color
     * sets color for a brick row used when reading in from a value
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     *
     * @param index
     * @returns the True or False value at a specific index of the brickMask Array used when writing out to a file
     */
    public boolean getBrickMaskValue(int index) {
        return brickMask[index];
    }

    /**
     *
     * @param index
     * @param value
     * sets a given True or False value at a specific index within the brickMask Array used when reading in from a value
     */
    public void setBrickMaskValue(int index, boolean value) {
        brickMask[index] = value;
    }

    /**
     *
     * @returns the length of the brickMask length used when writing out to a file
     */
    public int getBrickMaskLength() {
        return brickMask.length;
    }


    /**
     *
     * @returns a formatted String that outlines a brickRow object used to override the inheritted toString
     */
    @Override
     public String toString(){
        String output = String.valueOf(pointValue) + '\n' + (int)(color.getRed() * 255) + " " + (int)(color.getGreen() * 255) + " " + (int)(color.getBlue() * 255) + '\n' ;
        for (int i = 0; i< brickMask.length; i++){ //iterates through the brickMask Array to output each true or false value
            output += brickMask[i] + " ";
        }
        return output;
     }
}

