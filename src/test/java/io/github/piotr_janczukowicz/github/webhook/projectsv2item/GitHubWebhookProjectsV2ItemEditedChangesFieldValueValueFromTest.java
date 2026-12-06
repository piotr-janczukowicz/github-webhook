package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom value =
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom value =
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom.of(2L);

        assertThat(value).isEqualTo(new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFrom.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknownIsGivenOne() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown value =
                new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknownHoldsAMap() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown unknown =
                new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknownHoldsAList() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown unknown =
                new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknownHoldsAFlag() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown unknown =
                new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromUnknown[type=Boolean]");
    }
}
