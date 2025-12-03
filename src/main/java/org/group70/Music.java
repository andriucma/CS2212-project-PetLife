package org.group70;

import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * @author Armin Hatamian
 * <p>
 *     This class incorporates the music for Pet Life
 * </p>
 */
public class Music {

    private Clip musicClip;
    private FloatControl volumeControl;
    private Settings settings;
    private boolean isPlaying;

    /**
     * Constructor that interacts with the settings file to 
     * initialize the music.
     */
    public Music() {
        settings = new Settings(new File("src\\main\\java\\org\\group70\\JsonFiles\\settings.json")); 
        initializeMusic();
    }

    /**
     * The method that initiates the game audio.
     */
    private void initializeMusic() {
        try {
            File musicFile = new File("src\\main\\java\\org\\group70\\game_theme.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            musicClip = AudioSystem.getClip();
            musicClip.open(audioStream);

            if (musicClip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                volumeControl = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);
            }

            applySettings(); 

        } catch (Exception e) {
            System.out.println("Error loading music file: " + e.getMessage());
        }
    }

    /**
     * Where the music settings are applied.
     */
    public void applySettings() {
        settings = new Settings(new File("src\\main\\java\\org\\group70\\JsonFiles\\settings.json")); 

        setVolume(settings.volume); 

        if (settings.isMusicOn()) {
            if (!isPlaying) {
                startLoop();
            }
        } else {
            if (isPlaying) {
                stop();
            }
        }
    }


    /**
     * Where the music loop starts
     */
    public void startLoop() {
        if (!isPlaying) {
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
            isPlaying = true;
        }
    }

    /**
     * How the music stops.
     */
    public void stop() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
            isPlaying = false;
        }
    }

    /**
     * Where the volume is set.
     * @param volumePercent the value out of 100 that the volume can be.
     */
    public void setVolume(int volumePercent) {
        if (volumeControl != null) {
            float volume = (float) volumePercent / 100f;
            float min = volumeControl.getMinimum();
            float max = volumeControl.getMaximum();
            float gain = min + (max - min) * volume;
            volumeControl.setValue(gain);
        }
    }

    /**
     * A way to refresh the music.
     */
    public void refresh() {
        applySettings();
    }

}