package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDependabotAlertWithdrawnAlertDependencyTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageValueIsNull() {
        final GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder builder =
                GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder.builder(
                                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlertDependency())
                        .packageValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageValue");
    }
}
