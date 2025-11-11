package FIG1;

public class Main {
    public static void main(String[] args) {
        // Amazon object
        Amazon amazon = new Amazon();
        amazon.storeFile("photo.jpg");
        amazon.getFile("photo.jpg");
        amazon.createServer("US-East");
        amazon.listServers("US-East");
        amazon.getCDNAddress();

        // Drop-box object
        Dropbox dropbox = new Dropbox();
        dropbox.storeFile("document.pdf");
        dropbox.getFile("document.pdf");
    }
}
