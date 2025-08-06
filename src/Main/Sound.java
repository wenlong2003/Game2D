package Main;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.net.URL;

public class Sound {
    Clip clip;
    URL[] soundURL = new URL[30];
    FloatControl fc;
    int volumeScale = 3;
    float volume;

    public Sound () {
        soundURL[0] = getClass().getResource("/sound/main_song.wav");
        soundURL[1] = getClass().getResource("/sound/coin.wav");
        soundURL[2] = getClass().getResource("/sound/consume.wav");
        soundURL[3] = getClass().getResource("/sound/OpenDoor.wav");
        soundURL[4] = getClass().getResource("/sound/fanfare.wav");
        soundURL[5] = getClass().getResource("/sound/hitMonster.wav");
        soundURL[6] = getClass().getResource("/sound/receiveDamage.wav");
        soundURL[7] = getClass().getResource("/sound/swing.wav");
        soundURL[8] = getClass().getResource("/sound/levelUp.wav");
        soundURL[9] = getClass().getResource("/sound/cursor.wav");
        soundURL[10] = getClass().getResource("/sound/fireball.wav");
        soundURL[11] = getClass().getResource("/sound/cutTree.wav");
        soundURL[12] = getClass().getResource("/sound/death.wav");
        soundURL[13] = getClass().getResource("/sound/teleport.wav");
        soundURL[14] = getClass().getResource("/sound/buy.wav");
        soundURL[15] = getClass().getResource("/sound/sell.wav");
        soundURL[16] = getClass().getResource("/sound/opening_chest.wav");
        soundURL[17] = getClass().getResource("/sound/blocked.wav");
        soundURL[18] = getClass().getResource("/sound/parry.wav");
        soundURL[19] = getClass().getResource("/sound/speak.wav");
        soundURL[20] = getClass().getResource("/sound/dungeon.wav");
        soundURL[21] = getClass().getResource("/sound/Battle_Theme.wav");

    }
    public void setFile(int i) {
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
            fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            checkVolume();

        }catch(Exception e) {
        }
    }
    public void play() {
        clip.start();
    }
    public void loop() {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }
    public void stop() {
        clip.stop();
    }
    public void checkVolume() {
        switch (volumeScale) {
            case 0: volume = -80f; break;
            case 1: volume = -20f; break;
            case 2: volume = -10f; break;
            case 3: volume = -5f; break;
            case 4: volume = 0f; break;
            case 5: volume = 3f; break;
        }
        fc.setValue(volume);
    }
}
