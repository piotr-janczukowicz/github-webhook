package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;

@Generated
public final class GitHubWebhookMembershipBuilder {

    private String organizationUrl;
    private String role;
    private Boolean directMembership;
    private List<String> enterpriseTeamsProvidingIndirectMembership;
    private String state;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookMembershipBuilder() {}

    public static GitHubWebhookMembershipBuilder builder() {
        return new GitHubWebhookMembershipBuilder();
    }

    public static GitHubWebhookMembershipBuilder builder(final GitHubWebhookMembership from) {
        return new GitHubWebhookMembershipBuilder()
                .organizationUrl(from.organizationUrl())
                .role(from.role())
                .directMembership(from.directMembership())
                .enterpriseTeamsProvidingIndirectMembership(from.enterpriseTeamsProvidingIndirectMembership())
                .state(from.state())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookMembershipBuilder organizationUrl(final String organizationUrl) {
        this.organizationUrl = organizationUrl;
        return this;
    }

    public GitHubWebhookMembershipBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitHubWebhookMembershipBuilder directMembership(final Boolean directMembership) {
        this.directMembership = directMembership;
        return this;
    }

    public GitHubWebhookMembershipBuilder enterpriseTeamsProvidingIndirectMembership(final List<String> enterpriseTeamsProvidingIndirectMembership) {
        this.enterpriseTeamsProvidingIndirectMembership = enterpriseTeamsProvidingIndirectMembership;
        return this;
    }

    public GitHubWebhookMembershipBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookMembershipBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMembershipBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookMembership build() {
        return new GitHubWebhookMembership(organizationUrl, role, directMembership, enterpriseTeamsProvidingIndirectMembership, state, url, user);
    }
}
