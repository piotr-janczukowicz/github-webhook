package io.github.piotr_janczukowicz.github.webhook.create;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCreateEventBuilder {

    private String description;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private String masterBranch;
    private GitHubWebhookOrganizationSimple organization;
    private String pusherType;
    private String ref;
    private GitHubWebhookCreateRefType refType;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCreateEventBuilder() {}

    public static GitHubWebhookCreateEventBuilder builder() {
        return new GitHubWebhookCreateEventBuilder();
    }

    public static GitHubWebhookCreateEventBuilder builder(final GitHubWebhookCreateEvent from) {
        return new GitHubWebhookCreateEventBuilder()
                .description(from.description())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .masterBranch(from.masterBranch())
                .organization(from.organization())
                .pusherType(from.pusherType())
                .ref(from.ref())
                .refType(from.refType())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCreateEventBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCreateEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCreateEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCreateEventBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubWebhookCreateEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCreateEventBuilder pusherType(final String pusherType) {
        this.pusherType = pusherType;
        return this;
    }

    public GitHubWebhookCreateEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCreateEventBuilder refType(final GitHubWebhookCreateRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitHubWebhookCreateEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCreateEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCreateEvent build() {
        return new GitHubWebhookCreateEvent(description, enterprise, installation, masterBranch, organization, pusherType, ref, refType, repository, sender);
    }
}
