package io.github.piotr_janczukowicz.github.webhook.customproperty;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookOrganizationCustomPropertyDefaultValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValue value =
                GitHubWebhookOrganizationCustomPropertyDefaultValue.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookOrganizationCustomPropertyDefaultValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValue value =
                GitHubWebhookOrganizationCustomPropertyDefaultValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookOrganizationCustomPropertyDefaultValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts value =
                new GitHubWebhookOrganizationCustomPropertyDefaultValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubWebhookOrganizationCustomPropertyDefaultValue.of("text")
                        .values())
                .isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubWebhookOrganizationCustomPropertyDefaultValue.of(List.of("a", "b"))
                        .values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknown() {
        assertThat(new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(true).values())
                .isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(() -> GitHubWebhookOrganizationCustomPropertyDefaultValue.of("text")
                .values()
                .add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknownIsGivenOne() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown value =
                new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknownHoldsAMap() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown unknown =
                new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknownHoldsAList() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown unknown =
                new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookOrganizationCustomPropertyDefaultValueUnknownHoldsAFlag() {
        final GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown unknown =
                new GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitHubWebhookOrganizationCustomPropertyDefaultValueUnknown[type=Boolean]");
    }
}
