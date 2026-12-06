package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookSecretScanningScanCompletedEventBuilder {

    private GitHubWebhookSecretScanningScanCompletedType type;
    private GitHubWebhookSecretScanningScanCompletedSource source;
    private Instant startedAt;
    private Instant completedAt;
    private List<String> secretTypes;
    private String customPatternName;
    private GitHubWebhookSecretScanningScanCompletedCustomPatternScope customPatternScope;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningScanCompletedEventBuilder() {}

    public static GitHubWebhookSecretScanningScanCompletedEventBuilder builder() {
        return new GitHubWebhookSecretScanningScanCompletedEventBuilder();
    }

    public static GitHubWebhookSecretScanningScanCompletedEventBuilder builder(final GitHubWebhookSecretScanningScanCompletedEvent from) {
        return new GitHubWebhookSecretScanningScanCompletedEventBuilder()
                .type(from.type())
                .source(from.source())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt())
                .secretTypes(from.secretTypes())
                .customPatternName(from.customPatternName())
                .customPatternScope(from.customPatternScope())
                .repository(from.repository())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder type(final GitHubWebhookSecretScanningScanCompletedType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder source(final GitHubWebhookSecretScanningScanCompletedSource source) {
        this.source = source;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder secretTypes(final List<String> secretTypes) {
        this.secretTypes = secretTypes;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder customPatternName(final String customPatternName) {
        this.customPatternName = customPatternName;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder customPatternScope(final GitHubWebhookSecretScanningScanCompletedCustomPatternScope customPatternScope) {
        this.customPatternScope = customPatternScope;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningScanCompletedEvent build() {
        return new GitHubWebhookSecretScanningScanCompletedEvent(type, source, startedAt, completedAt, secretTypes, customPatternName, customPatternScope, repository, enterprise, installation, organization, sender);
    }
}
