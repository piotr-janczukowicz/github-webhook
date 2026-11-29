package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSecretScanningScanCompletedEvent(
        GitHubWebhookSecretScanningScanCompletedType type,
        GitHubWebhookSecretScanningScanCompletedSource source,
        Instant startedAt,
        Instant completedAt,
        @Nullable List<String> secretTypes,
        @Nullable String customPatternName,
        @Nullable GitHubWebhookSecretScanningScanCompletedCustomPatternScope customPatternScope,
        @Nullable GitHubWebhookForkRepository repository,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookSimpleUser sender)
        implements GitHubWebhookSecretScanningScanEvent {
    public GitHubWebhookSecretScanningScanCompletedEvent {
        requireNonNull(type, "type");
        requireNonNull(source, "source");
        requireNonNull(startedAt, "startedAt");
        requireNonNull(completedAt, "completedAt");
    }
}
