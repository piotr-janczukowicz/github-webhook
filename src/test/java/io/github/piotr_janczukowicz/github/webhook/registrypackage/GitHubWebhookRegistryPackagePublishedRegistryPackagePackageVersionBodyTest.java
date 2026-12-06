package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody value =
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.of("text");

        assertThat(value)
                .isEqualTo(new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody value =
                GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.of(Map.of("key", "value"));

        assertThat(value)
                .isEqualTo(new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields(
                        Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBody.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownIsGivenOne() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown value =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownHoldsAMap() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(
                        Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown[keys=[key]]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownHoldsAList() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(
                        List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown[type=List]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknownHoldsAFlag() {
        final GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown unknown =
                new GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo(
                        "GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionBodyUnknown[type=Boolean]");
    }
}
