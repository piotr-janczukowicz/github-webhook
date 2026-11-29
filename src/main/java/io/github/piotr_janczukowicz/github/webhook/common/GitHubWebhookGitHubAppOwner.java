package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubWebhookSimpleUser.class), @JsonSubTypes.Type(GitHubWebhookEnterprise.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubWebhookGitHubAppOwnerUnknown.class)
public sealed interface GitHubWebhookGitHubAppOwner
        permits GitHubWebhookSimpleUser, GitHubWebhookEnterprise, GitHubWebhookGitHubAppOwnerUnknown {}
