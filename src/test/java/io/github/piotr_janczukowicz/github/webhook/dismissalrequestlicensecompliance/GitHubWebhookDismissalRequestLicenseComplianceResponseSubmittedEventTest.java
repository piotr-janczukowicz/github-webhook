package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventTest {

    private static GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder valid() {
        return GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder.builder(
                DismissalRequestLicenseComplianceCatalogFixtures
                        .webhookDismissalRequestLicenseComplianceResponseSubmittedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("exemptionRequest", valid().exemptionRequest(null)),
                Arguments.of("exemptionResponse", valid().exemptionResponse(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookDismissalRequestLicenseComplianceResponseSubmittedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
