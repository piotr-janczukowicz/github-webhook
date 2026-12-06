package io.github.piotr_janczukowicz.github.webhook.delete;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDeleteEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String pusherType;
    private String ref;
    private GitHubWebhookCreateRefType refType;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDeleteEventBuilder() {}

    public static GitHubWebhookDeleteEventBuilder builder() {
        return new GitHubWebhookDeleteEventBuilder();
    }

    public static GitHubWebhookDeleteEventBuilder builder(final GitHubWebhookDeleteEvent from) {
        return new GitHubWebhookDeleteEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pusherType(from.pusherType())
                .ref(from.ref())
                .refType(from.refType())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDeleteEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder pusherType(final String pusherType) {
        this.pusherType = pusherType;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder refType(final GitHubWebhookCreateRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeleteEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeleteEvent build() {
        return new GitHubWebhookDeleteEvent(enterprise, installation, organization, pusherType, ref, refType, repository, sender);
    }
}
