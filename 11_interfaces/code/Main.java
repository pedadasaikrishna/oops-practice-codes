interface Camera {

    void capturePhoto();
}

interface MusicPlayer {

    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {

    @Override
    public void capturePhoto() {
        System.out.println("Capturing a photo...");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music...");
    }
}

public class Main {

    public static void main(String[] args) {

        SmartPhone phone = new SmartPhone();

        phone.capturePhoto();
        phone.playMusic();
        // output:
        // Capturing a photo...
        // Playing music...
    }
}