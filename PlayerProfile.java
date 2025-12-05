/*
Hali Walker
10/ 4/ 2024
Comp 167 Section: 1
This class contains information for creating a singular player's PlayerProfile. The Playerprofile then allows for a player's data (name, highscore, etc.) to be saved
 */
package edu.ncat.brickbreakerbackend;

import java.util.ArrayList;

public class PlayerProfile {
    private String name;
    private int numGamesPlayed;
    private int highScore;
    private ArrayList<String> savedGames;

    /**
     * creates a PlayerProfile object which then could be set using helper methods when reading in files
     */
    public PlayerProfile(){
        this.setName(null);
        this.setNumGamesPlayed(0);
        setHighScore(0);
        this.savedGames = new ArrayList<>();
    }

    /**
     * Creates a PlayerProfile object with the following parameters
     * @param name
     * @param numGamesPlayed
     * @param highScore
     * @param savedGames
     * parameters assign given values to the reference and primitive upon creating the object
     */
    public PlayerProfile(String name,int numGamesPlayed, int highScore, ArrayList<String> savedGames){
        this.setName(name);
        this.setNumGamesPlayed(numGamesPlayed);
        this.setHighScore(highScore);
        this.savedGames = new ArrayList<>();
    }

    /**
     *
     * @returns the value of the reference variable name used when writing out to a file
     *
     */
    public String getName() {
        return name;
    }

    /**
     *
     * @param name
     * sets a given name value to the reference name used when reading in from a value
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     *
     * @returns number of games played by the individual player used when writing out to a file
     */
    public int getNumGamesPlayed() {
        return numGamesPlayed;
    }

    /**
     *
     * @param numGamesPlayed
     * sets the number of games played to a given value used when reading in from a value
     */
    public void setNumGamesPlayed(int numGamesPlayed) {
        this.numGamesPlayed = numGamesPlayed;
    }

    /**
     *
     * @returns the highscore of an individual player used when writing out to a file
     */
    public int getHighScore() {
        return highScore;
    }

    /**
     *
     * @param highScore
     * sets the high score for an individual Player used when reading in from a value
     */
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    /**
     *
     * @returns the reference to the ArrayList that holds the amount of saved games per player used when writing out to a file
     */
    public ArrayList<String> getSavedGames() {
        return savedGames;
    }

    /**
     *
     * @param index
     * @param name
     * sets the amount of savedGamed of a Player in the ArrayList at a given index used when reading in from a value
     */
    public void setSavedGames(int index, String name) {
        //ensures the ArrayList is always initialized and prevents NullPointer error
        if (this.savedGames == null){
            this.savedGames = new ArrayList<>();
        }
        while (savedGames.size() <= index) {
            savedGames.add("");  // add empty elements to ArrayList to match the given index
        }

        this.savedGames.set(index, name); //set the given name to the index within the ArrayList
    }
    @Override
    public String toString(){
        String output = String.valueOf(name) + '\n' + numGamesPlayed + '\n' + highScore + '\n' + savedGames.size();
        for (int i = 0; i < savedGames.size(); i++){
            output +=   savedGames.get(i);
        }
        return output;
    }
}
