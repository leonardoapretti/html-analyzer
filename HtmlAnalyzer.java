
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Stack;

public class HtmlAnalyzer {
    public static void main(String[] args) {
        String html = getHtml(args[0]);
        if (html == null) {
            return;
        }
        String result = findDeepestText(html);
        System.out.println(result);
    }

    public static String getHtml(String url) {
        HttpClient httpClient = HttpClient.newHttpClient();

        URI uri;
        try {
            uri = URI.create(url);
        } catch (IllegalArgumentException e) {
            System.out.println("URL connection error");
            return null;
        }

        HttpRequest request = HttpRequest.newBuilder().uri(uri).GET().build();

        HttpResponse<String> response;

        try {
            response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            System.out.println("URL connection error");
            return null;
        }

        if (response.statusCode() >= 400) {
            System.out.println("URL connection error");
            return null;
        }

        return response.body();
    }

    private static String findDeepestText(String html) {
        int maxDepth = -1;
        String deepestText = "";
        Stack<String> stack = new Stack<>();
        String[] lines = html.split("\\R");
        for (String line : lines) {
            if (line.isBlank())
                continue;

            String trimmedLine = line.trim();

            if (trimmedLine.startsWith("<") && !trimmedLine.startsWith("</")) {
                stack.push(normalizeTag(trimmedLine));
            } else if (trimmedLine.startsWith("</")) {
                if (stack.isEmpty() || !stack.lastElement().equals(normalizeTag(trimmedLine))) {
                    return "malformed HTML";
                }
                stack.pop();
            } else {
                if (stack.size() > maxDepth) {
                    maxDepth = stack.size();
                    deepestText = trimmedLine;
                }
            }
        }
        if (!stack.isEmpty()) {
            return "malformed HTML";
        }
        return deepestText;
    }

    private static String normalizeTag(String tag) {
        return tag.replaceAll("[</>]", "");
    }
}