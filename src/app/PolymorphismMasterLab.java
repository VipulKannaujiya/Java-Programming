package app;

// Drill 19.2
interface Playable{
    void play();
}

class YoutubeShorts implements Playable{
    @Override
    public void play(){
        System.out.println("Playing YouTube shorts in 9:16 vertical mode...");
    }
}

class Podcast implements Playable{
    @Override
    public void play(){
        System.out.println("Playing audio podcast in background...");
    }
}

// Drill 19.3
interface Camera{
    void takePhoto();
}
interface MusicPlayer{
    void playMusic(String song);
}

class SmartPhone implements Camera, MusicPlayer{
    @Override
    public void takePhoto(){
        System.out.println("Click! Photo Saved to gallery.");
    }
    @Override
    public void playMusic(String song){
        System.out.println("Now Playing : " + song);
    }
}

// Drill 19.5
interface Dowloadable{
    void download();
}
abstract class Ebook{
    String title;
    Ebook(String title){
        this.title = title;
    }

    abstract void read();
}

class Pdfebook extends Ebook implements Dowloadable{
     Pdfebook(String title){
        super(title);
     }
     @Override
     public void read(){
        System.out.println("Reading PDF e-book : " + title);
     }
     @Override
     public void download(){
        System.out.println("Downloding PDF : " + title + ".pdf");
     }
}

class PolymorphismMasterLab{
    // Drill 19.4
    static void runMedia(Playable p){
        p.play();
    }
    public static void main(String[] args) {

        // Drill 19.2
        Playable[] media = {
            new YoutubeShorts(),
            new Podcast()
        };

        for(int i=0; i<media.length; i++){
            media[i].play();
        }
        //=====================================================
        // Drill 19.3
        SmartPhone[] Samsung = {
            new SmartPhone()
        };

        for(int i=0; i<Samsung.length; i++){
            Samsung[i].takePhoto();
            Samsung[i].playMusic("Vaste");
        }

        //====================================================
        // Drill 19.4
        runMedia(new YoutubeShorts());
        runMedia(new Podcast());

        // Drill 19.5
        Pdfebook b1 = new Pdfebook("100 AI Prompts");
        b1.read();
        b1.download();
    }
}