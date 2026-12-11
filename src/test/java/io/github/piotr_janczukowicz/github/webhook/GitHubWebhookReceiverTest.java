package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookReceiverTest;
import io.github.piotr_janczukowicz.testsupport.webhook.WebhookDeliveryView;
import io.github.piotr_janczukowicz.util.FileUtils;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookReceiverTest extends AbstractWebhookReceiverTest<GitHubWebhookReceiver, GitHubWebhookVerifier> {

    private static final String SECRET = "It's a Secret to Everybody";

    @Override
    protected GitHubWebhookReceiver receiver(final List<GitHubWebhookVerifier> verifiers) {
        return GitHubWebhookReceiver.of(verifiers);
    }

    @Override
    protected GitHubWebhookVerifier verifier() {
        return GitHubWebhookVerifier.of(SECRET);
    }

    @Override
    protected GitHubWebhookVerifier otherVerifier() {
        return GitHubWebhookVerifier.of("another secret");
    }

    @Override
    protected Map<String, String> signed(final byte[] body) {
        return Map.of(
                GitHubWebhookReceiver.EVENT_HEADER,
                eventName(),
                GitHubWebhookReceiver.DELIVERY_HEADER,
                deliveryId(),
                GitHubWebhookVerifier.SIGNATURE_HEADER,
                verifier().sign(body));
    }

    @Override
    protected Object receive(
            final GitHubWebhookReceiver receiver,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return receiver.receive(header, body);
    }

    @Override
    protected WebhookDeliveryView receiveDelivery(
            final GitHubWebhookReceiver receiver, final Function<String, @Nullable String> header, final byte[] body) {
        final GitHubWebhookDelivery delivery = receiver.receiveDelivery(header, body);
        return new WebhookDeliveryView(
                delivery.eventName(),
                delivery.deliveryId(),
                delivery.event(),
                delivery.payload(),
                delivery.fallbackReason());
    }

    @Override
    protected byte[] body() {
        return FileUtils.readBytes(GitHubWebhookReceiverTest.class, "ping/webhook-ping-event.json");
    }

    @Override
    protected String eventName() {
        return "ping";
    }

    @Override
    protected String deliveryId() {
        return "guid-1";
    }

    @Override
    protected Class<?> eventType() {
        return GitHubWebhookPingEvent.class;
    }

    @Override
    protected Class<? extends RuntimeException> authenticationException() {
        return GitHubWebhookAuthenticationException.class;
    }

    @Override
    protected Class<? extends RuntimeException> decodeException() {
        return GitHubWebhookDecodeException.class;
    }

    @Override
    protected int maxBodyBytes() {
        return WebhookDecoding.MAX_BODY_BYTES;
    }

    @Test
    void receive_shouldDecodeTheBody_whenItIsReadFromAStream() throws IOException {
        final GitHubWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());
        final GitHubWebhookEvent expected = receiver.receive(headers::get, body());

        final GitHubWebhookEvent event = receiver.receive(headers::get, new ByteArrayInputStream(body()));

        assertThat(event).isEqualTo(expected);
    }

    @Test
    void receiveDelivery_shouldKeepTheDeliveryId_whenTheBodyIsReadFromAStream() throws IOException {
        final GitHubWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());

        final GitHubWebhookDelivery delivery = receiver.receiveDelivery(headers::get, new ByteArrayInputStream(body()));

        assertThat(delivery.deliveryId()).isEqualTo(deliveryId());
    }

    @Test
    void receive_shouldRefuseTheBody_whenTheStreamIsLargerThanTheLimit() {
        final GitHubWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());
        final InputStream body = new ByteArrayInputStream(new byte[WebhookDecoding.MAX_BODY_BYTES + 1]);

        final Throwable thrown = catchThrowable(() -> receiver.receive(headers::get, body));

        assertThat(thrown).isInstanceOf(GitHubWebhookDecodeException.class).hasMessageContaining("larger than");
    }
}
