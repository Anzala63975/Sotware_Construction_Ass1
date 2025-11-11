package FIG1;


public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("Amazon stored file: " + name);
    }

    @Override
    public void getFile(String name) {
        System.out.println("Amazon retrieved file: " + name);
    }

    @Override
    public void createServer(String region) {
        System.out.println("Amazon created server in region: " + region);
    }

    @Override
    public void listServers(String region) {
        System.out.println("Amazon listing servers in region: " + region);
    }

    @Override
    public void getCDNAddress() {
        System.out.println("Amazon CDN address: cdn.amazon.com");
    }
}
