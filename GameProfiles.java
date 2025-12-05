/*
Hali Walker
10/ 4/ 2024
Comp 167 Section: 1
Saves data for all players (PlayerProfiles) who have played the game.
 */
package edu.ncat.brickbreakerbackend;

import java.util.ArrayList;

public class GameProfiles {
    private PlayerProfile selectedProfile;
    private PlayerProfile highGameProfile;
    private ArrayList<PlayerProfile> profiles;
    private String profileFileName;

    /**
     * creates a GameProfiles object which then could be set using helper methods when reading in files
     */
    public GameProfiles(){
        this.selectedProfile = null;
        this.highGameProfile = null;
        this.profiles = new ArrayList<PlayerProfile>();
        this.profileFileName = null;
    }

    /**
     *
     * @returns the selected Playerprofile used when writing out to a file
     */
    public PlayerProfile getSelectedProfile() {
        return selectedProfile;
    }

    /**
     * @param pFile
     * sets the selectedProfile to a given PlayerProfile object used when reading in from a value
     */
   public void setSelectedProfile(PlayerProfile pFile){
        this.selectedProfile = pFile;
   }

    /**
     *
     * @returns the refernce to the Player with the highest score used when writing out to a File
     */
    public PlayerProfile getHighGameProfile() {
        return highGameProfile;
    }

    /**
     * @param prof
     * sets the reference value for the player with the highest score used when reading in from a value
     */
    public void setHighGameProfile(PlayerProfile prof){
        highGameProfile = prof;
    }

    /**
     *
     * @returns the reference to players profile File name used when writing to a File
     */
    public String getProfileFileName(){
        return profileFileName;
    }

    /**
     * @param profileFileName
     * sets the profileFileName to a given value used when writing to a File
     */
    public void setProfileFileName(String profileFileName){
        this.profileFileName = profileFileName;
    }

    /**
     *
     * @returns the amount of PlayerProfiles in the profiles ArrayList
     */
    public int getNumPlayerProfiles(){
        return profiles.size();
    }

    /**
     * @param index
     * @returns the PlayerProfile value within the ArrayList at a given index
     */
    public PlayerProfile getPlayerProfile(int index){
        return profiles.get(index);
    }

    /**
     *
     * @param index
     * @param pfile
     * adds the Player's Profile to the Array list at a specific index
     */
    public void setPlayerProfile(int index, PlayerProfile pfile){
        profiles.add(index,pfile);
    }

    /**
     *
     * @param pfile
     * adds a Player to teh profiles ArrayList
     */
    public void addPlayerProfile(PlayerProfile pfile){
        profiles.add(pfile);
    }

    /**
     *
     * @param index
     * @returns the removed profile from the profiles ArrayList
     */
    public PlayerProfile deletePlayerProfile(int index){
        return profiles.remove(index);
    }

    /**
     *
     * @returns a formatted String
     * Overrides the inherited toString to output GameProfile objects
     */
    @Override
    public String toString(){
        String output = "";
        for (PlayerProfile profile: profiles){
            output += profile.toString() + '\n';
        }
        return output;
    }


}
