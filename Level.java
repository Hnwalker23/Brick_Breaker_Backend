/*
Hali Walker
10/ 4/ 2024
Comp 167 Section: 1
Outlines a singular level of the game which is created by an Array of BrickRow objects
 */
package edu.ncat.brickbreakerbackend;

public class Level {
    private int levelNum;
    private BrickRow[] brickRow;

    /**
     * creates a default Level object which then could be set using helper methods when reading in files
     */
    public Level(){
        levelNum = 0;
        brickRow = new BrickRow [0];
    }

    /**
     * Creates Level object
     * @param levelNum
     * @param numBrickRows
     * parameters assign given values upon creating the object
     */
    public Level (int levelNum, int numBrickRows){
        this.levelNum = levelNum;
        brickRow = new BrickRow[numBrickRows];
    }

    /**
     *
     * @param index
     * @returns returns a value at the given index of the brickRow array used when writing out to a file
     */
    public BrickRow getBrickRow(int index) {
        return brickRow[index];
    }

    /**
     * sets a brickrow object into the BrickRow array at a specific index used when reading in from a value
     * @param index
     * @param bkRow
     */
    public void setBrickRow(int index, BrickRow bkRow) {
        brickRow[index] = bkRow;
    }

    /**
     *
     * @returns the number of BrickRow objects within the BrickRow Array used when writing out to a file
     */
    public int getNumBrickRows() {
        return brickRow.length;
    }

    /**
     *
     * @returns the level number used when writing out to a file
     */
    public int getLevelNum() {
        return levelNum;
    }

    /**
     * sets the Level number to a given value used when reading in from a value
     * @param levelNum
     */
    public void setLevelNum(int levelNum) {
        this.levelNum = levelNum;
    }

    /**
     *
     * @returns the number of bricks per BrickRow in the Array used when writing out to a file
     */
    public int getBricksPerRow() {
        return brickRow[0].getBrickMaskLength();
    }

    /**
     *
     * @returns a formatted String that ovverrides the inheritted toString to print out Level objects
     */
    @Override
    public String toString() {
        String output = String.valueOf(levelNum) + '\n'  ;
        //out put rows
        for (int i = 0; i < brickRow.length; i ++){
            output+= brickRow[i] + " ";
        }
        return output;
    }
}
