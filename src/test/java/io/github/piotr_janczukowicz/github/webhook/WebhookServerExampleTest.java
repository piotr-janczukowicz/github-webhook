package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookServerExampleTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Map;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

@UnitTest
class WebhookServerExampleTest extends AbstractWebhookServerExampleTest {

    private static final String SECRET = "It's a Secret to Everybody";
    private static final JsonMapper TREE = JsonMapper.builder().build();

    @Override
    protected HttpServer start(final Consumer<String> out) throws IOException {
        return WebhookServerExample.start(0, SECRET, out);
    }

    @Override
    protected String path() {
        return "/github/webhook";
    }

    @Override
    protected Map<String, String> headers(final String event, final byte[] body) {
        return Map.of(
                "X-GitHub-Event",
                event,
                signatureHeader(),
                GitHubWebhookVerifier.of(SECRET).sign(body));
    }

    @Override
    protected String signatureHeader() {
        return "X-Hub-Signature-256";
    }

    @Override
    protected String pushEvent() {
        return "push";
    }

    @Override
    protected byte[] pushBody() {
        return fixture("push/webhook-push-event.json");
    }

    @Override
    protected String selectedEvent() {
        return "pull_request_review";
    }

    @Override
    protected byte[] selectedBody() {
        final ObjectNode node = (ObjectNode)
                TREE.readTree(fixture("pullrequestreview/webhook-pull-request-review-submitted-event.json"));
        return TREE.writeValueAsBytes(node.put("action", "submitted"));
    }

    @Override
    protected String selectedLine() {
        return "GitHubWebhookPullRequestReviewSubmittedEvent";
    }

    private static byte[] fixture(final String name) {
        return FileUtils.readBytes(WebhookServerExampleTest.class, name);
    }

    @Test
    void post_shouldAnswer200AndPrintThePing_whenSignedFixtureSent() throws Exception {
        final byte[] body = fixture("ping/webhook-ping-event.json");

        final int status = post(headers("ping", body), body);

        assertThat(status).isEqualTo(200);
        assertThat(printed()).singleElement().asString().startsWith("ping");
    }

    @Test
    void post_shouldAnswer500_whenTheHandlerFails() throws Exception {
        final int status = postPushWhileTheHandlerFails();

        assertThat(status).isEqualTo(500);
    }
}
