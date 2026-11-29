package io.github.piotr_janczukowicz.github.webhook.enterprise;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookEnterpriseAnonymousAccessDisabledEvent(
        @Nullable GitHubWebhookSimpleUser sender) implements GitHubWebhookEnterpriseEvent {}
