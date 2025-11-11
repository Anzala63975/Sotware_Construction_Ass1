package FIG1;

public interface CloudHostingProvider {
public abstract void createServer(String region);
public abstract void listServers(String region);

}
