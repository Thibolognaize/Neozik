//package com.neozik;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.audio.Music;
//
//public class AudioManager {
//
//    private Music music;
//
//    public void playMusic(String filePath){
//        if (music != null) {
//            music.stop();
//            music.dispose(); // Music doit être supprimée si elle n'est plus nécessaire, afin de libérer des ressources.
//        }
//        music = Gdx.audio.newMusic(Gdx.files.internal(filePath)); // Pour charger une instance Music
//        music.play();
//    }
//
//    public float getCurrentTime(){
//        if (music != null) {
//            return music.getPosition(); // retourne le temps actuel en secondes
//        }
//        return 0;
//    }
//}
