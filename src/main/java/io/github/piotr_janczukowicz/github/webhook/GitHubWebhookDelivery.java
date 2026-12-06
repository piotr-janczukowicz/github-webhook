package io.github.piotr_janczukowicz.github.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A decoded webhook delivery together with its body as GitHub sent it. The typed event is one-way: it drops fields this
 * library version does not know, keeps no raw value of an unknown enum constant and does not carry the {@code action}
 * as a property. Keep the delivery, not the event, to queue or forward what was received.
 *
 * @param eventName value of the {@code X-GitHub-Event} header, or {@code null} when there was none
 * @param deliveryId value of the {@code X-GitHub-Delivery} header, or {@code null} when the delivery carries none or
 *     was decoded without its headers; GitHub sends the same id when it delivers the event again, but neither the id
 *     nor the event name is covered by the signature, so it is not proof of a repeat: a captured delivery resent with a
 *     fresh id is accepted
 * @param event the typed event, or an unknown event
 * @param payload the body as a map, with every field and enum value untouched
 * @param fallbackReason why a known event was kept as an unknown one (the failing property and why, never the body), or
 *     {@code null} when the event decoded as its own record; a genuinely new event or selector value has none
 */
public record GitHubWebhookDelivery(
        @Nullable String eventName,
        @Nullable String deliveryId,
        GitHubWebhookEvent event,
        Map<String, Object> payload,
        @Nullable String fallbackReason) {

    public GitHubWebhookDelivery {
        requireNonNull(event, "event");
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the delivery by its event name and the keys of its payload, with no value, so that logging it does not
     * write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubWebhookDelivery[eventName=" + eventName + ", payloadKeys=" + payload.keySet() + "]";
    }
}
