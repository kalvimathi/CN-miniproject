import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;

public class CognitiveUser implements Runnable {
    private final String targetUrl;
    private final int userId;
    private final int requestCount;
    private final Random rand = new Random();

    public CognitiveUser(int userId, String targetUrl, int requestCount) {
        this.userId = userId;
        this.targetUrl = targetUrl;
        this.requestCount = requestCount;
    }

    private double getCognitiveDelay() {
        double[] delays = {0.2, 0.5, 1.0, 2.0, 3.0};
        double[] weights = {0.3, 0.25, 0.2, 0.15, 0.1};
        double r = rand.nextDouble(), total = 0;
        for (int i = 0; i < delays.length; i++) {
            total += weights[i];
            if (r <= total) return delays[i];
        }
        return 1.0;
    }

    private void sendRequest(int count) {
        try {
            URL url = new URL(targetUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            int code = conn.getResponseCode();
            System.out.println("User " + userId + " | Request " + count + " | Response: " + code);
            conn.disconnect();
        } catch (Exception e) {
            System.out.println("User " + userId + " | Request " + count + " | ERROR: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        for (int i = 1; i <= requestCount; i++) {
            sendRequest(i);
            try {
                Thread.sleep((long) (getCognitiveDelay() * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
