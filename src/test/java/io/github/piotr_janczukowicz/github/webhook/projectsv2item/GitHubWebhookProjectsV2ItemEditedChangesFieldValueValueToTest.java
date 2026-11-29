package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo value =
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo value =
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.of(2L);

        assertThat(value).isEqualTo(new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueTo.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknownIsGivenOne() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknown value =
                new GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueToUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
