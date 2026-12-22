abstract class StorageFile {
    double size;
    final static double MAX_SIZE = 1000;

    StorageFile(double size) {
        this.size = size;
    }

    void validateFile() {
        if (size <= MAX_SIZE) {
            System.out.println("File is valid");
        } else {
            System.out.println("File size exceeds limit");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends StorageFile {
    ImageFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 2;
    }
}

class VideoFile extends StorageFile {
    VideoFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 5;
    }
}

class DocumentFile extends StorageFile {
    DocumentFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 1;
    }
}

public class Main8 {
    public static void main(String[] args) {
        StorageFile f1 = new ImageFile(100);
        StorageFile f2 = new VideoFile(200);
        StorageFile f3 = new DocumentFile(50);

        f1.validateFile();
        System.out.println("Image Cost: " + f1.calculateCost());

        f2.validateFile();
        System.out.println("Video Cost: " + f2.calculateCost());

        f3.validateFile();
        System.out.println("Document Cost: " + f3.calculateCost());
    }
}