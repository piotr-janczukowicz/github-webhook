package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookRepositoryTemplateRepositoryTest {

    @Test
    void toString_shouldMaskTheValue_whenTempCloneTokenIsACredential() {
        final GitHubWebhookRepositoryTemplateRepository value =
                GitHubWebhookRepositoryTemplateRepositoryBuilder.builder(
                                CommonCatalogFixtures.webhookRepositoryTemplateRepository())
                        .tempCloneToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("tempCloneToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.tempCloneToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
