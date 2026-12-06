package io.github.piotr_janczukowicz.github.webhook.organization;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookOrganizationRenamedChanges(
        @Nullable GitHubWebhookProjectCardEditedChangesNote login) {}
