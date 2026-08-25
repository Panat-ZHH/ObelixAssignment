package ch.bbw.obelix.webshop.controller;

import ch.bbw.obelix.quarry.api.UnknownMenhirException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * The webshop's public API predates the Quarry split and always answered unknown menhirs
 * with 400 (not 404), so this overrides the shared exception's own status for backward compatibility.
 */
@RestControllerAdvice
public class WebshopExceptionHandler {

	@ExceptionHandler(UnknownMenhirException.class)
	public ResponseEntity<String> handleUnknownMenhir(UnknownMenhirException exception) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
	}
}
