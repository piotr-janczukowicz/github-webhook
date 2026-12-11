package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCustomPropertyForOrganizationDefaultValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValue value =
                GitHubWebhookCustomPropertyForOrganizationDefaultValue.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValue value =
                GitHubWebhookCustomPropertyForOrganizationDefaultValue.of(List.of("a", "b"));

        assertThat(value)
                .isEqualTo(new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts value =
                new GitHubWebhookCustomPropertyForOrganizationDefaultValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubWebhookCustomPropertyForOrganizationDefaultValue.of("text")
                        .values())
                .isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubWebhookCustomPropertyForOrganizationDefaultValue.of(List.of("a", "b"))
                        .values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown() {
        assertThat(new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(true).values())
                .isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(() -> GitHubWebhookCustomPropertyForOrganizationDefaultValue.of("text")
                .values()
                .add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknownIsGivenOne() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown value =
                new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknownHoldsAMap() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown unknown =
                new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknownHoldsAList() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown unknown =
                new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookCustomPropertyForOrganizationDefaultValueUnknownHoldsAFlag() {
        final GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown unknown =
                new GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookCustomPropertyForOrganizationDefaultValueUnknown[type=Boolean]");
    }
}
