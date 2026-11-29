package io.github.piotr_janczukowicz.github.webhook;

import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.testsupport.mapping.AbstractMappingTest;

/**
 * The base of the tests that show how a webhook type is read from and written as JSON with the webhook mapper. A unit
 * test never calls a codec; a scenario that needs one extends this class.
 */
public abstract class GitHubWebhookMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return TestJsonCodec.INSTANCE;
    }
}
