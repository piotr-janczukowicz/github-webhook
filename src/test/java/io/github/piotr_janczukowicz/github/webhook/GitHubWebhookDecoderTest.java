package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning.GitHubWebhookBypassRequestSecretScanningCreatedEvent;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunCreatedEvent;
import io.github.piotr_janczukowicz.github.webhook.checkrun.GitHubWebhookCheckRunUnknownEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookExemptionRequestDataUnknown;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIntegrationOwnerUnknown;
import io.github.piotr_janczukowicz.github.webhook.ping.GitHubWebhookPingEvent;
import io.github.piotr_janczukowicz.github.webhook.pullrequestreview.GitHubWebhookPullRequestReviewEvent;
import io.github.piotr_janczukowicz.github.webhook.pullrequestreview.GitHubWebhookPullRequestReviewSubmittedEvent;
import io.github.piotr_janczukowicz.github.webhook.pullrequestreview.GitHubWebhookPullRequestReviewUnknownEvent;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetCreatedEvent;
import io.github.piotr_janczukowicz.github.webhook.repositoryruleset.GitHubWebhookRepositoryRulesetRuleUnknown;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookDecoderTest;
import io.github.piotr_janczukowicz.testsupport.webhook.WebhookDeliveryView;
import io.github.piotr_janczukowicz.util.FileUtils;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

@UnitTest
class GitHubWebhookDecoderTest extends AbstractWebhookDecoderTest {

    private static final JsonMapper TREE = JsonMapper.builder().build();
    private static final String REVIEW = "pullrequestreview/webhook-pull-request-review-submitted-event.json";

    private static final String CHECK_RUN = "checkrun/webhook-check-run-created-event.json";
    private static final String RULESET = "repositoryruleset/webhook-repository-ruleset-created-event.json";
    private static final String BYPASS =
            "bypassrequestsecretscanning/webhook-bypass-request-secret-scanning-created-event.json";
    private static final String FUTURE_RULE = "{\"type\":\"future_rule\",\"parameters\":{\"size\":1}}";
    private static final String FUTURE_REQUEST_DATA = "{\"type\":\"future_request\",\"reason\":\"r\"}";

    private final GitHubWebhookDecoder decoder = GitHubWebhookDecoder.create();

    @Override
    protected Object decode(final @Nullable String eventHeader, final byte @Nullable [] body) {
        return decoder.decode(eventHeader, body);
    }

    @Override
    protected WebhookDeliveryView decodeDelivery(final String eventHeader, final byte[] body) {
        final GitHubWebhookDelivery delivery = decoder.decodeDelivery(eventHeader, body);
        return new WebhookDeliveryView(
                delivery.eventName(),
                delivery.deliveryId(),
                delivery.event(),
                delivery.payload(),
                delivery.fallbackReason());
    }

    @Override
    protected String knownEvent() {
        return "ping";
    }

    @Override
    protected byte[] knownBody() {
        return body("ping/webhook-ping-event.json", null, null);
    }

    @Override
    protected Class<?> knownType() {
        return GitHubWebhookPingEvent.class;
    }

    @Override
    protected String selectedEvent() {
        return "pull_request_review";
    }

    @Override
    protected String selectorValue() {
        return "submitted";
    }

    @Override
    protected byte[] selectedBody(final String selectorValue) {
        return body(REVIEW, "action", selectorValue);
    }

    @Override
    protected Class<?> selectedType() {
        return GitHubWebhookPullRequestReviewSubmittedEvent.class;
    }

    @Override
    protected Object familyUnknown(final String selectorValue, final Map<String, Object> payload) {
        return new GitHubWebhookPullRequestReviewUnknownEvent(selectorValue, payload);
    }

    @Override
    protected byte[] unfitBody() {
        return bytes("{\"zen\":\"z\",\"hook_id\":\"many\"}");
    }

    @Override
    protected String unfitReason() {
        return "a value has the wrong type, expected Long at hook_id";
    }

    @Override
    protected Object unknown(final @Nullable String eventHeader, final Map<String, Object> payload) {
        return new GitHubWebhookUnknownEvent(eventHeader, payload);
    }

    @Override
    protected Class<? extends RuntimeException> decodeException() {
        return GitHubWebhookDecodeException.class;
    }

    @Override
    protected int maxBodyBytes() {
        return WebhookDecoding.MAX_BODY_BYTES;
    }

    private static byte[] body(final String fixture, final @Nullable String key, final @Nullable String value) {
        final ObjectNode node =
                (ObjectNode) TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, fixture));
        if (key != null) {
            node.put(key, value);
        }
        return TREE.writeValueAsBytes(node);
    }

    private static byte[] checkRunWithAppOwner(final String owner) {
        final ObjectNode node =
                (ObjectNode) TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, CHECK_RUN));
        node.put("action", "created");
        ((ObjectNode) node.get("check_run").get("app")).set("owner", TREE.readTree(owner));
        return TREE.writeValueAsBytes(node);
    }

    private static byte[] rulesetWithRule(final String rule) {
        final ObjectNode node =
                (ObjectNode) TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, RULESET));
        node.put("action", "created");
        ((ObjectNode) node.get("repository_ruleset"))
                .set("rules", TREE.createArrayNode().add(TREE.readTree(rule)));
        return TREE.writeValueAsBytes(node);
    }

    private static byte[] bypassWithRequestData(final String data) {
        final ObjectNode node = (ObjectNode) TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, BYPASS));
        node.put("action", "created");
        ((ObjectNode) node.get("exemption_request")).set("exemption_request_data", TREE.readTree(data));
        return TREE.writeValueAsBytes(node);
    }

    private static byte[] checkRunWithoutPrimitive() {
        final ObjectNode node =
                (ObjectNode) TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, CHECK_RUN));
        node.put("action", "created");
        ((ObjectNode) node.get("check_run")).remove("id");
        return TREE.writeValueAsBytes(node);
    }

    static Stream<String> pushRepositoryProperties() {
        final ObjectNode node = (ObjectNode)
                TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, "push/webhook-push-event.json"));
        return node.get("repository").propertyNames().stream().toList().stream();
    }

    private static byte[] pushRepositoryWithout(final String property) {
        final ObjectNode node = (ObjectNode)
                TREE.readTree(FileUtils.readBytes(GitHubWebhookDecoderTest.class, "push/webhook-push-event.json"));
        ((ObjectNode) node.get("repository")).remove(property);
        return TREE.writeValueAsBytes(node);
    }

    private static byte[] bytes(final String text) {
        return text.getBytes(StandardCharsets.UTF_8);
    }

    @Test
    void decode_shouldGiveAnEventOfTheFamily_whenTheActionIsKnown() {
        final GitHubWebhookEvent event = decoder.decode("pull_request_review", body(REVIEW, "action", "submitted"));

        assertThat(event).isInstanceOf(GitHubWebhookPullRequestReviewEvent.class);
    }

    @Test
    void decodeDelivery_shouldKeepTheBodyAndTheReason_whenARequiredPropertyIsMissing() {
        final byte[] noId = checkRunWithoutPrimitive();

        final GitHubWebhookDelivery delivery = decoder.decodeDelivery("check_run", noId);

        assertSoftly(softly -> {
            softly.assertThat(delivery.event()).isInstanceOf(GitHubWebhookCheckRunUnknownEvent.class);
            softly.assertThat(delivery.eventName()).isEqualTo("check_run");
            softly.assertThat(delivery.deliveryId()).isNull();
            softly.assertThat(delivery.payload()).containsKey("check_run");
            softly.assertThat(delivery.fallbackReason())
                    .contains("Missing required creator property 'id'")
                    .contains("check_run")
                    .doesNotContain("octocat");
        });
    }

    @Test
    void decode_shouldKeepTheEventWithTheUnknownMember_whenUnionHasNoMemberThatFits() {
        final GitHubWebhookEvent event = decoder.decode("check_run", checkRunWithAppOwner("{\"zzz\":1}"));

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitHubWebhookCheckRunCreatedEvent.class,
                        created -> assertThat(created.checkRun().app().owner())
                                .isInstanceOfSatisfying(
                                        GitHubWebhookIntegrationOwnerUnknown.class,
                                        owner -> assertThat(owner.properties()).isEqualTo(Map.of("zzz", 1))));
    }

    @Test
    void decode_shouldReturnTheUnknownRuleThatEncodesBack_whenRuleTypeNotKnown() {
        final byte[] body = rulesetWithRule(FUTURE_RULE);

        final GitHubWebhookEvent event = decoder.decode("repository_ruleset", body);

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitHubWebhookRepositoryRulesetCreatedEvent.class,
                        created -> assertThat(created.repositoryRuleset().rules())
                                .singleElement()
                                .isInstanceOfSatisfying(
                                        GitHubWebhookRepositoryRulesetRuleUnknown.class,
                                        unknown -> assertSoftly(softly -> {
                                            softly.assertThat(unknown.properties())
                                                    .isEqualTo(Map.of(
                                                            "type", "future_rule", "parameters", Map.of("size", 1)));
                                            softly.assertThat(TREE.readTree(TestJsonCodec.INSTANCE.encode(unknown)))
                                                    .isEqualTo(TREE.readTree(FUTURE_RULE));
                                        })));
    }

    @Test
    void decode_shouldReturnTheUnknownRequestDataThatEncodesBack_whenRequestDataTypeNotKnown() {
        final byte[] body = bypassWithRequestData(FUTURE_REQUEST_DATA);

        final GitHubWebhookEvent event = decoder.decode("bypass_request_secret_scanning", body);

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitHubWebhookBypassRequestSecretScanningCreatedEvent.class,
                        created -> assertThat(created.exemptionRequest().exemptionRequestData())
                                .isInstanceOfSatisfying(
                                        GitHubWebhookExemptionRequestDataUnknown.class,
                                        unknown -> assertSoftly(softly -> {
                                            softly.assertThat(unknown.properties())
                                                    .isEqualTo(Map.of("type", "future_request", "reason", "r"));
                                            softly.assertThat(TREE.readTree(TestJsonCodec.INSTANCE.encode(unknown)))
                                                    .isEqualTo(TREE.readTree(FUTURE_REQUEST_DATA));
                                        })));
    }

    @Test
    void decode_shouldKeepAnIdAboveTheIntRange_whenBodyHasOne() {
        final GitHubWebhookEvent event = decoder.decode("ping", bytes("{\"zen\":\"z\",\"hook_id\":3000000000}"));

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitHubWebhookPingEvent.class,
                        ping -> assertThat(ping.hookId()).isEqualTo(3_000_000_000L));
    }

    @ParameterizedTest
    @MethodSource("pushRepositoryProperties")
    void decodeDelivery_shouldGiveAReasonExactlyWhenTheEventFellBack_whenAPushRepositoryPropertyIsMissing(
            final String property) {
        final byte[] without = pushRepositoryWithout(property);

        final GitHubWebhookDelivery delivery = decoder.decodeDelivery("push", without);

        assertThat(delivery.event() instanceof GitHubWebhookUnknownEvent).isEqualTo(delivery.fallbackReason() != null);
    }
}
