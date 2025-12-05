/*
Hali Walker
10/ 4/ 2024
Comp 167 Section: 1
Brings together each class by using static methods to read in or write from given files. Using helper functions to create and set values for different objects, this class is the glue to the BrickBreakerBackend.   */
package edu.ncat.brickbreakerbackend;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import javafx.scene.paint.Color;

public class BrickBreakerIO {
    /**
     *
     * @param cFileName - the configuration file
     * @return a Level Array containing information for each level read in from the file
     * @throws FileNotFoundException used for error handling
     */
    public static Level[] readConfigFile(String cFileName)throws FileNotFoundException{
        try {
            Scanner scnr = new Scanner(new File(cFileName));
                int numLevels = scnr.nextInt();
                Level[] levelArray = new Level[numLevels];//array of Levels

                for (int i = 0; i < levelArray.length; i++) { //outer loops reads information to create a level object
                    int levelNum = scnr.nextInt();
                    int numOfBrickRows = scnr.nextInt();
                    Level level = new Level(levelNum, numOfBrickRows); //creates level object

                    for (int j = 0; j < numOfBrickRows; j++) { //inner loop then reads information for a brickRow object to fill the brickRow array per each level in the level Array
                        int firstBrickRowNum = scnr.nextInt();
                        Color color = Color.rgb(scnr.nextInt(), scnr.nextInt(),scnr.nextInt());

                        int numPoints = scnr.nextInt();
                        scnr.nextLine();
                        String bmask = scnr.nextLine();

                        BrickRow brow = new BrickRow(numPoints, color, bmask);

                        level.setBrickRow(firstBrickRowNum, brow);
                    }
                    levelArray[i] = level; // adding the level object to the array once all information needed has been read in from the Config File
                }
                    scnr.close();

                return levelArray;

            //exception handling will let user know that the Configuration File was not found
        } catch(java.io.FileNotFoundException ex) {
            System.err.println("Error: " + ex.getMessage());
            System.exit(-1);
            return null;
        }
    }


    /**
     *
     * @param gmProf - a GameProfile object is needed to store every player's information that is within a Player Profile File
     * @param pFileName - profile file name
     * Uses a File of individual player's data to then save each into a Game Profile object
     */
    public static void readProfiles(GameProfiles gmProf, String pFileName){
        try{
            Scanner scnr = new Scanner(new File(pFileName));
            while (scnr.hasNext()) {
                // reading in and storing information needed for a playerProfile
                String playerName = scnr.next();
                int gamesPlayed = scnr.nextInt();
                int highscore = scnr.nextInt();
                int numSavedGames = scnr.nextInt();

                //creating a playerprofile for each player and assigning the File's information to the playerProfile refernce
                PlayerProfile playerProfile = new PlayerProfile();
                playerProfile.setName(playerName);
                playerProfile.setNumGamesPlayed(gamesPlayed);
                playerProfile.setHighScore(highscore);
                playerProfile.setSavedGames(numSavedGames,"");

                gmProf.addPlayerProfile(playerProfile); //adding the completed PlayerProfile object  to the GameProfile's, PlayerProfile Array List
            }
            //exception handling will let user know that the Profile File was not found
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * @param gmProf - GameProfile object used to acsess individual player's PlayerProfile to output to a File
     * @param pFileName - File used to output information
     * This method uses PrintWriter to write the GameProfiles saved, to
     */
    public static void writeProfiles(GameProfiles gmProf, String pFileName){
        try{
            PrintWriter writer = new PrintWriter(new File(pFileName));
            for (int i=0; i < gmProf.getNumPlayerProfiles(); i++){ //itterates through the GameProfiles Array List filled with Player Profile objects and writes out each piece of data for every PlayerProfile
                PlayerProfile playerprofile = gmProf.getPlayerProfile(i);
                writer.println(playerprofile.getNumGamesPlayed());
                writer.println(playerprofile.getHighScore());
            }
            //exception handling will let user know that the Configuration File was not found
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
