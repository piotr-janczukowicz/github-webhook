package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookCodeScanningAlertAppearedInBranchEventTest {

    private static GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder valid() {
        return GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder.builder(
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertAppearedInBranchEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("alert", valid().alert(null)),
                Arguments.of("commitOid", valid().commitOid(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
