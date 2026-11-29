package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectsV2SingleSelectOptionTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubWebhookProjectsV2SingleSelectOptionBuilder builder =
                GitHubWebhookProjectsV2SingleSelectOptionBuilder.builder(
                                ProjectsV2ItemCatalogFixtures.webhookProjectsV2SingleSelectOption())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubWebhookProjectsV2SingleSelectOptionBuilder builder =
                GitHubWebhookProjectsV2SingleSelectOptionBuilder.builder(
                                ProjectsV2ItemCatalogFixtures.webhookProjectsV2SingleSelectOption())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
