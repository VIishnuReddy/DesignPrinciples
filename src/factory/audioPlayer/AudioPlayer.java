package factory.audioPlayer;

public abstract class AudioPlayer {

    private int volume;
    private double playBackRate;

    public AudioPlayer(int volume, double playBackRate){
        this.volume=volume;
        this.playBackRate=playBackRate;
    }


    //Abstract methods
    public abstract void play();
    public abstract void pause();
    public abstract void stop();
    public abstract MediaFormat supportsType();

    // concrete methods
    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
            System.out.println("Volume set to " + volume);
        } else {
            System.out.println("Invalid volume level");
        }
    }

    public int getVolume() {
        return volume;
    }

    public double getPlayBackRate() {
        return playBackRate;
    }
}
