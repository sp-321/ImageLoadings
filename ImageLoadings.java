// Subject interface
interface Image {
    void display();
}

// Real Subject
class RealImage implements Image {

    private String filename;

    // Constructor
    public RealImage(String filename) {
        this.filename = filename;
        loadImage();
    }

    // Simulate loading image from disk
    private void loadImage() {
        System.out.println("Loading image: " + filename);
    }

    // Display image
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}

// Proxy class
class ProxyImage implements Image {

    private RealImage realImage;
    private String filename;

    // Constructor
    public ProxyImage(String filename) {
        this.filename = filename;
    }

    // Control access to RealImage
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }

        realImage.display();
    }
}

// Main class
public class ImageLoadings {
    public static void main(String[] args) {

        // Create proxy object
        Image image = new ProxyImage("photo.jpg");

        System.out.println("Image object created.");

        // First call: image is loaded and displayed
        image.display();

        System.out.println();

        // Second call: existing image is displayed
        image.display();
    }
}