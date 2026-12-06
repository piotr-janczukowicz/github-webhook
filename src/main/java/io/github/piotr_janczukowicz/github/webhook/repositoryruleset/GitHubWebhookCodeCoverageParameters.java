package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookCodeCoverageParameters(
        @Nullable Double maxCoverageDrop, @Nullable Double minimumCoverage) {}
