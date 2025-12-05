package edu.ncat.brickbreakerbackend;

import javafx.scene.paint.Color;

import java.io.FileNotFoundException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//used to test objects and their methods
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        BrickRow brow = new BrickRow(5, Color.LAVENDER, "11000001");
        BrickRow [] browArray = new BrickRow[1];
        brow.setBrickMaskValue(2,true);
        Level level1 = new Level(10,22);

        System.out.println(brow);

        Level[] testArray = BrickBreakerIO.readConfigFile("brickbreaker.txt");
       System.out.println(level1);
       System.out.println(testArray[2]);

       GameProfiles gmProf = new GameProfiles();
       BrickBreakerIO.readProfiles(gmProf, "brickbreakerprofiles.txt");
       PlayerProfile player1 = new PlayerProfile();
       player1.setName("Hali Walker");
       player1.setNumGamesPlayed(5);
       player1.setHighScore(800);
       gmProf.addPlayerProfile(player1);
       player1.setSavedGames(5, "");

       System.out.println(gmProf);






    }
}