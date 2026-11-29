package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookFilePathRestrictionParameters(
        @Nullable List<String> ignoredFilePaths, List<String> restrictedFilePaths) {
    public GitHubWebhookFilePathRestrictionParameters {
        requireNonNull(restrictedFilePaths, "restrictedFilePaths");
    }
}
