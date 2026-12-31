package app;

abstract class VideoDetails {
    private String title;
    private int videoCount;
    private int viewsCount;
    private int likesCount;

    VideoDetails(String title, int viewsCount, int likesCount, int videoCount) {
        this.title = title;
        this.videoCount = videoCount + 1;
        setViewCount(viewsCount);
        setLikesCount(likesCount);
    }

    // Setter
    public void setViewCount(int viewsCount) {
        if (viewsCount < 0) {
            throw new IllegalArgumentException("View Can't Be Negative.");
        } else {
            this.viewsCount = viewsCount;
        }
    }

    public void setLikesCount(int likesCount) {
        if (likesCount < 0) {
            throw new IllegalArgumentException("Likes Can't Be Negative.");
        } else {
            this.likesCount = likesCount;
        }
    }

    // Getter
    public int getLikesCount() {
        return likesCount;
    }

    public String getTitle() {
        return title;
    }

    public int getVideoCount() {
        return videoCount;
    }

    public int getViewsCount() {
        return viewsCount;
    }

    // Summary
    public void showDisplay() {
        System.out.println("===============================================");
        System.out.println("                 Video Summary                 ");
        System.out.println("===============================================");
        System.out.println("Title : " + title);
        System.out.println("Total Uploaded Video : " + videoCount);
        System.out.println("Total Likes : " + likesCount);
        System.out.println("Total Views : " + viewsCount);
        System.out.println("===============================================");
    }
}

class ShortsVideo extends VideoDetails {
    int duration;

    ShortsVideo(int duration, String title, int videoCount, int viewsCount, int likesCount) {
        super(title, viewsCount, likesCount, videoCount);
        setDuration(duration);
    }

    // Setter
    public void setDuration(int duration) {
        if (duration < 0 || duration > 60) {
            throw new IllegalArgumentException("Short Video Duration Between (0-60 Second)");
        } else {
            this.duration = duration;
        }
    }

    // Estimated Earning
    public void shortsEarning(int views) {
        if (views < 1000 && views >= 0) {
            System.out.println("Estimated Earning : $0");
        } else if (views >= 1000 && views <= 10000) {
            System.out.println("Estimated Earning : $2");
        } else if (views > 10000) {
            System.out.println("Estimated Earning : $10");
        }
    }

    public void showShortDetails() {
        System.out.println("Video Type : Short");
        System.out.println("Title : " + getTitle());
        System.out.println("Views : " + getViewsCount());
        System.out.println("Likes : " + getLikesCount());
        shortsEarning(getViewsCount());
        System.out.println("-----------------------------------------------");
    }
}

class LongVideo extends VideoDetails {
    int duration;

    LongVideo(int duration, String title, int videoCount, int viewsCount, int likesCount) {
        super(title, viewsCount, likesCount, videoCount);
        setDuration(duration);
    }

    // Setter
    public void setDuration(int duration) {
        if (duration < 60) {
            throw new IllegalArgumentException("Long Video Duration Greater Than 60 Second");
        } else {
            this.duration = duration;
        }
    }

    // Estimated Earning
    public void longEarning(int views) {
        if (views < 1000 && views >= 0) {
            System.out.println("Estimated Earning : $0");
        } else if (views >= 1000 && views <= 10000) {
            System.out.println("Estimated Earning : $5");
        } else if (views > 10000) {
            System.out.println("Estimated Earning : $15");
        }
    }

    public void showLongDetails() {
        System.out.println("Video Type : Long");
        System.out.println("Title : " + getTitle());
        System.out.println("Views : " + getViewsCount());
        System.out.println("Likes : " + getLikesCount());
        longEarning(getViewsCount());
        System.out.println("-----------------------------------------------");
    }
}

class CreatorTrackerApp {
    public static void main(String[] args) {
        try {
            ShortsVideo sv1 = new ShortsVideo(45, "How to earn money #shorts", 1, 2000, 233);
            sv1.showShortDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }

        try {
            ShortsVideo sv2 = new ShortsVideo(98, "Ai ka kya kaam hota hai #shorts", 1, 643, 338);
            sv2.showShortDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }

        try {
            LongVideo lv1 = new LongVideo(386, "Whatsapp par account kaise banaye?", 1, 5393, 846);
            lv1.showLongDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }

        try {
            LongVideo lv2 = new LongVideo(35, "Saurabh Joshi ne ye kya kar diya??", 1, 238, 33);
            lv2.showLongDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }
    }
}