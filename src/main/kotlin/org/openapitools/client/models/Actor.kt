package org.openapitools.client.models

import java.util.UUID

/** The identity returned by the authentication API, selected by the actor_type field. */
sealed interface Actor {
    val id: UUID
}
