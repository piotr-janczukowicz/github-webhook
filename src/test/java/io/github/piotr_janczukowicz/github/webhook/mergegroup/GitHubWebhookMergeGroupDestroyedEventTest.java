package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookMergeGroupDestroyedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenMergeGroupIsNull() {
        final GitHubWebhookMergeGroupDestroyedEventBuilder builder =
                GitHubWebhookMergeGroupDestroyedEventBuilder.builder(
                                MergeGroupCatalogFixtures.webhookMergeGroupDestroyedEvent())
                        .mergeGroup(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeGroup");
    }
}
