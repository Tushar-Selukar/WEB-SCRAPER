import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class WebScraper {

    public static void main(String[] args) {
        try {
            String url = "https://news.ycombinator.com";

            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(10_000)
                    .get();

            System.out.println("Fetching news headlines...\n");

            Elements headlines = doc.select(".titleline > a");

            int count = 1;
            for (Element headline : headlines) {
                System.out.println(count + ". " + headline.text());
                count++;

                if (count > 10) break;
            }

            System.out.println("\nTotal headlines fetched: " + (count - 1));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
