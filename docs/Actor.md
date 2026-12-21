# Actor

The authentication API returns a sealed interface with a shared `id` of type `java.util.UUID`.
Use Kotlin's `when` on the returned actor to access fields specific to each type.

| JSON `actor_type` | Kotlin model |
| --- | --- |
| `api_key` | [AuthnMeAPIKeyRead](AuthnMeAPIKeyRead.md) |
| `member` | [AuthnMeMemberRead](AuthnMeMemberRead.md) |
| `user` | [AuthnMeUserRead](AuthnMeUserRead.md) |
