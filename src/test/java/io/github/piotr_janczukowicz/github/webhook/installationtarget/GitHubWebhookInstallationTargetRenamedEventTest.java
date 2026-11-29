package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookInstallationTargetRenamedEventTest {

    private static GitHubWebhookInstallationTargetRenamedEventBuilder valid() {
        return GitHubWebhookInstallationTargetRenamedEventBuilder.builder(
                InstallationTargetCatalogFixtures.webhookInstallationTargetRenamedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("account", valid().account(null)),
                Arguments.of("changes", valid().changes(null)),
                Arguments.of("installation", valid().installation(null)),
                Arguments.of("targetType", valid().targetType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookInstallationTargetRenamedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
