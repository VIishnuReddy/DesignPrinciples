package factory.audioPlayer;

public class AudioPlayerFactory {
    public static AudioPlayer getAudioPlayer(MediaFormat mediaFormat, int volume, double playBackRate){
        if(mediaFormat.equals(MediaFormat.mp3)){
            return new MP3Player(volume, playBackRate);
        } else if(mediaFormat.equals(MediaFormat.wav)){
            return new WavPlayer(volume, playBackRate);
        } else if(mediaFormat.equals(MediaFormat.flac)){
            return new FlacPlayer(volume, playBackRate);
        }
         throw new RuntimeException("invalid Audio player format");
    }
}
