package FIG1;

public class Dropbox implements CloudStorageProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("Dropbox stored file: " + name);
    }

    @Override
    public void getFile(String name) {
        System.out.println("Dropbox retrieved file: " + name);
    }
}
