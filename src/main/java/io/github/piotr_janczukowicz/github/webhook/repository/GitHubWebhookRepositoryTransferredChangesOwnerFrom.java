package io.github.piotr_janczukowicz.github.webhook.repository;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryTransferredChangesOwnerFrom(
        @Nullable GitHubWebhookOrganization organization,
        @Nullable GitHubWebhookUser user) {}
