package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookProjectsV2SingleSelectOption.class),
    @JsonSubTypes.Type(GitHubWebhookProjectsV2IterationSetting.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown.class)
public sealed interface GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails
        extends GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom,
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo
        permits GitHubWebhookProjectsV2SingleSelectOption,
                GitHubWebhookProjectsV2IterationSetting,
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown {}
