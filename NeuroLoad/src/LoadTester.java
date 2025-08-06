
public class LoadTester {
    private final String url;
    private final int userCount;
    private final int requestsPerUser;

    public LoadTester(String url, int userCount, int requestsPerUser) {
        this.url = url;
        this.userCount = userCount;
        this.requestsPerUser = requestsPerUser;
    }

    public void startTest() {
        System.out.println("🚀 Starting NeuroLoad Test on: " + url);
        Thread[] threads = new Thread[userCount];

        for (int i = 0; i < userCount; i++) {
            threads[i] = new Thread(new CognitiveUser(i + 1, url, requestsPerUser));
            threads[i].start();
        }

        for (int i = 0; i < userCount; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }

        System.out.println("✅ Load test completed.");
    }
}
