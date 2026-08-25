package ch.bbw.obelix.quarry.api;

import lombok.experimental.StandardException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Thrown by the Quarry service (and translated by its clients) when a menhir id is unknown.
 */
@StandardException
@ResponseStatus(HttpStatus.NOT_FOUND)
public class UnknownMenhirException extends RuntimeException {}
