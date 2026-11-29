package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPersonalAccessTokenRequestPermissionsAdded(
        @Nullable Map<String, String> organization,
        @Nullable Map<String, String> repository,
        @Nullable Map<String, String> other) {}
