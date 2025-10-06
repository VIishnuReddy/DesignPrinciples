package factory.audioPlayer;

public class Client {

    public static void main(String[] args) {
        //System.out.println(AudioPlayerFactory.getAudioPlayer(MediaFormat.mp3,57,78.6));
        AudioPlayer audioPlayer=AudioPlayerFactory.getAudioPlayer(MediaFormat.flac,56,78.2);
        audioPlayer.play();
    }
}
