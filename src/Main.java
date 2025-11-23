import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    private static final String PATH_TO_IMAGES = "images/";

    private static final String[] IMAGE_URLS = {
            "https://i.pinimg.com/736x/9a/9c/02/9a9c02470b49dc07be360fa1b99628b5.jpg",
            "https://i.pinimg.com/originals/36/96/93/3696937847290f82f21257db71d58506.jpg",
            "https://i.pinimg.com/originals/1a/f8/ee/1af8ee1f96b488803d4f29ebd2c09be9.jpg"
    };

    public static void main(String[] args) {
        try {
            Files.createDirectories(Paths.get(PATH_TO_IMAGES));

            for (int i = 0; i < IMAGE_URLS.length; i++) {
                String url = IMAGE_URLS[i];
                String extension = getExtension(url);
                String savePath = PATH_TO_IMAGES + "image" + (i + 1) + extension;

                System.out.println("Скачивание: " + url);
                download(url, savePath);
                System.out.println("Файл сохранён: " + savePath);

                openInPaint(savePath);
            }
        }
        catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void download(String url, String file) throws IOException {
        try (ReadableByteChannel channel = Channels.newChannel(new URL(url).openStream());
             FileOutputStream stream = new FileOutputStream(file)) {
            stream.getChannel().transferFrom(channel, 0, Long.MAX_VALUE);
        }
    }

    private static String getExtension(String url) {
        int i = url.lastIndexOf('.');
        if (i == -1) return ".jpg";
        String ext = url.substring(i);
        if (ext.length() > 5) return ".jpg";
        return ext;
    }

    private static void openInPaint(String filePath) {
        try {
            String paintPath = "mspaint.exe";
            new ProcessBuilder(paintPath, filePath).start();
            System.out.println("Открыта картинка в Paint: " + filePath);
        }
        catch (IOException e) {
            System.err.println("Ошибка при запуске Paint: " + e.getMessage());
        }
    }
}
