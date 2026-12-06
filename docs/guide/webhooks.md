# Receiving GitHub webhooks

This guide covers the receiver, the decoded types, and what happens with events this library version does not know. The
list of events is in [webhook-events.md](webhook-events.md).

## Receive a delivery

A delivery has three parts you hand over unchanged: the `X-GitHub-Event` header, the `X-Hub-Signature-256` header and the
raw request body. The receiver takes the headers as a lookup by name, which should ignore the case of header names. Build
it once (it is thread-safe) with the webhook secret:

```java
GitHubWebhookReceiver receiver = GitHubWebhookReceiver.of(secret);

GitHubWebhookEvent event = receiver.receive(request::header, body);
```

`body` must be the bytes exactly as received: a single changed byte changes the signature. The receiver refuses a body
above `GitHubWebhookReceiver.MAX_BODY_BYTES` (25 MiB) with a `GitHubWebhookDecodeException` before it computes anything, so
read at most `MAX_BODY_BYTES + 1` bytes of a request. It then checks the signature, and throws
`GitHubWebhookAuthenticationException` when it is missing or wrong, without parsing the body. Each comparison takes
constant time; with several secrets (a rotation, `GitHubWebhookReceiver.of(List<GitHubWebhookVerifier>)`) the receiver stops
at the first match, so the time can show that a later secret matched. Answer such a request with 401.

The signature covers the body only. The event header and the delivery id are not signed and a delivery carries no time, so
a captured delivery stays valid for as long as its secret does, and an id that was seen before is no proof of a repeat.

If you verify somewhere else, use the two parts alone: `GitHubWebhookVerifier.of(secret).isValid(header, body)` and
`GitHubWebhookDecoder.create().decode(eventHeader, body)`. `GitHubWebhookVerifier.sign(body)` gives the header GitHub
would send, to test a receiver.

To keep the body next to the typed event (to queue or forward it), use `receiveDelivery` or `decodeDelivery`: the
`GitHubWebhookDelivery` holds the event name, the delivery id (`receiveDelivery` only), the event, the body as a map and the
`fallbackReason()`. Its `toString` shows the keys of the body, not the values.

## The decoded types

Every event of GitHub belongs to a family (a group of events with one `X-GitHub-Event` value, for example `issues`).

| GitHub sends | You get |
|---|---|
| a family with actions (`issues`, `pull_request`, ...) | `GitHubWebhook<Family>Event`, a sealed interface with one record for each action (`GitHubWebhookIssuesOpenedEvent`) and `GitHubWebhook<Family>UnknownEvent` |
| a family without actions (`push`, `ping`, `create`, ...) | one record, `GitHubWebhook<Family>Event` (`GitHubWebhookPushEvent`) |
| an event this version does not know | `GitHubWebhookUnknownEvent` |

All of them are `GitHubWebhookEvent`, a sealed interface, so a `switch` over it needs no cast and the compiler tells you
which families you left out:

```java
switch (event) {
    case GitHubWebhookPullRequestOpenedEvent opened -> review(opened.pullRequest());
    case GitHubWebhookPullRequestEvent other -> { }
    case GitHubWebhookPushEvent push -> build(push.after());
    default -> { }
}
```

A few events have a body that is one of several shapes. `pull_request` `review_requested` is a sealed interface of
`GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent`, `...RequestedTeamEvent` and
`GitHubWebhookPullRequestReviewRequestedEventUnknown`, the last for a shape this version does not know; a `switch` over it
covers all three.

### Fields

A record has the fields of the event, named in camelCase (`pull_request` is `pullRequest()`). A field that GitHub does not
always send is `@Nullable` (and absent in the JSON when `null`); a field that it always sends is never `null`. Items of a
list can be `null` where the API description says so; the item types of such lists are `@Nullable`, so check an item
before you use it. The action
is not a field: it is the type (`GitHubWebhookIssuesOpenedEvent` is the `opened` action).

Nested objects are records too, named from their title or their parent (`GitHubWebhookSimpleUser`, `GitHubWebhookIssuesOpenedChanges`).
Names never depend on other families: a change in one family cannot rename a type of another.

Where GitHub sends either a text or an object (for example the `payload` of a deployment), the field is a sealed interface
with one record for each JSON kind (`GitHubWebhookDeploymentPayload.Text` and `.Fields`) and a record named `...Unknown`
that keeps a value of any other kind. An issue label that GitHub sends as a plain string is read as the label with only
its `name`. Enum fields are enums with an `UNKNOWN` constant (or `UNRECOGNIZED` when `unknown`
is a real value) for a value added later.

## What never fails

- **An event this version does not know**: `GitHubWebhookUnknownEvent(eventName, payload)`; `payload` is the body as a map.
  The header is compared exactly, so `Push` is not `push`; a missing header gives this type too.
- **An action it does not know** in a known family: `GitHubWebhook<Family>UnknownEvent(action, payload)`; `action` is
  `null` when the body has none.
- **A union it cannot resolve** (properties that fit no member, or a value of a kind no member takes): the `...Unknown`
  member of that union, which keeps the value as a map of its properties or as it came.
- **Fields it does not know**: ignored.
- **Enum values it does not know**: the fallback constant.
- **A known event that does not fit its record**: a required property that is missing or `null`, or a value of another
  JSON type. It becomes the unknown record of the family (`GitHubWebhookUnknownEvent` for a family without
  actions, such as `push`), with the whole body as `payload` and the `action` it had. The typed fields of that event are
  not available. This is also what a known event turns into when GitHub or GHES omits a property the specification
  requires, so it is not only for new actions: the decoder logs it at `WARN` (event, action, failing property, never the
  body), and `decodeDelivery(...).fallbackReason()` is non-`null` for it and `null` for a genuinely new event or action.

## What does fail

`GitHubWebhookDecodeException` (unchecked) when the body of a delivery is empty, larger than 25 MiB, not a JSON object, or
over a JSON limit such as the nesting depth. The message is `Cannot decode webhook event '<name>': <reason>`, where the
reason says which (a repeated key, a limit, or not JSON, with the byte position for the last two) and the name is cut to
100 characters without control characters. The exception carries `eventName()`, and its message never contains the body.

## What the payload map holds

`payload` is read without types: integers are `Integer`, `Long` or `BigInteger` by size, decimals are `Double`, and
the map and every nested object and array are unmodifiable, so copy them before changing them.

## Stability

The records are generated from GitHub's OpenAPI descriptions, so a sync can change a component type, rename a record or
add a record to a sealed interface. A `switch` over events or over the records of a family should end with a `default`
or a family-level case.

## Products

Records and enums carry `@Flavors` when not every product sends them: GitHub.com (`CLOUD`), GitHub Enterprise Cloud (`GHEC`)
and GitHub Enterprise Server (`GHES`). The decoder has no product check: it decodes whatever it receives.
