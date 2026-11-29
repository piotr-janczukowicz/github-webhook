package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookBranchProtectionRuleTest {

    private static GitHubWebhookBranchProtectionRuleBuilder valid() {
        return GitHubWebhookBranchProtectionRuleBuilder.builder(
                BranchProtectionRuleCatalogFixtures.webhookBranchProtectionRule());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("allowDeletionsEnforcementLevel", valid().allowDeletionsEnforcementLevel(null)),
                Arguments.of("allowForcePushesEnforcementLevel", valid().allowForcePushesEnforcementLevel(null)),
                Arguments.of("authorizedActorNames", valid().authorizedActorNames(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of(
                        "linearHistoryRequirementEnforcementLevel",
                        valid().linearHistoryRequirementEnforcementLevel(null)),
                Arguments.of("lockBranchEnforcementLevel", valid().lockBranchEnforcementLevel(null)),
                Arguments.of("mergeQueueEnforcementLevel", valid().mergeQueueEnforcementLevel(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("pullRequestReviewsEnforcementLevel", valid().pullRequestReviewsEnforcementLevel(null)),
                Arguments.of("requiredConversationResolutionLevel", valid().requiredConversationResolutionLevel(null)),
                Arguments.of("requiredDeploymentsEnforcementLevel", valid().requiredDeploymentsEnforcementLevel(null)),
                Arguments.of("requiredStatusChecks", valid().requiredStatusChecks(null)),
                Arguments.of(
                        "requiredStatusChecksEnforcementLevel", valid().requiredStatusChecksEnforcementLevel(null)),
                Arguments.of(
                        "signatureRequirementEnforcementLevel", valid().signatureRequirementEnforcementLevel(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookBranchProtectionRuleBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
