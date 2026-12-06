package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPackagePublishedPackagePackageVersionBodyTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBody value =
                GitHubWebhookPackagePublishedPackagePackageVersionBody.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionBody.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBody value =
                GitHubWebhookPackagePublishedPackagePackageVersionBody.of(Map.of("key", "value"));

        assertThat(value)
                .isEqualTo(new GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBody.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBody.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownIsGivenOne() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown value =
                new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownHoldsAMap() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownHoldsAList() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookPackagePublishedPackagePackageVersionBodyUnknownHoldsAFlag() {
        final GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookPackagePublishedPackagePackageVersionBodyUnknown[type=Boolean]");
    }
}
