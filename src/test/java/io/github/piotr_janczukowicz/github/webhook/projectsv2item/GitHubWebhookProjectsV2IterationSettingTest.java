package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookProjectsV2IterationSettingTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubWebhookProjectsV2IterationSettingBuilder builder =
                GitHubWebhookProjectsV2IterationSettingBuilder.builder(
                                ProjectsV2ItemCatalogFixtures.webhookProjectsV2IterationSetting())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubWebhookProjectsV2IterationSettingBuilder builder =
                GitHubWebhookProjectsV2IterationSettingBuilder.builder(
                                ProjectsV2ItemCatalogFixtures.webhookProjectsV2IterationSetting())
                        .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
