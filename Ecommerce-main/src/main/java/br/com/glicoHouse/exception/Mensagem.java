package br.com.glicoHouse.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import br.com.glicoHouse.DTO.UserEMessage;
import jakarta.servlet.http.HttpServletRequest;

public class Mensagem {

	// 200 OK
	public static <T> ResponseEntity<UserEMessage<T>> ok(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.OK, "Requisição concluída com sucesso");
		return ResponseEntity.ok(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> ok(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.OK, customMsg);
		return ResponseEntity.ok(new UserEMessage<>(data, message));
	}

	// 201 CREATED
	public static <T> ResponseEntity<UserEMessage<T>> created(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.CREATED, "Recurso criado com sucesso");
		return ResponseEntity.status(HttpStatus.CREATED).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> created(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.CREATED, customMsg);
		return ResponseEntity.status(HttpStatus.CREATED).body(new UserEMessage<>(data, message));
	}

	// 400 BAD REQUEST
	public static <T> ResponseEntity<UserEMessage<T>> badRequest(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.BAD_REQUEST, "Requisição inválida");
		return ResponseEntity.badRequest().body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> badRequest(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.BAD_REQUEST, customMsg);
		return ResponseEntity.badRequest().body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> badRequest(HttpServletRequest request, BindingResult result) {
		ApiMessage message = new ApiMessage(request, HttpStatus.BAD_REQUEST, "Erro de validação", result);
		return ResponseEntity.badRequest().body(new UserEMessage<>(null, message));
	}

	// 401 UNAUTHORIZED
	public static <T> ResponseEntity<UserEMessage<T>> unauthorized(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.UNAUTHORIZED, "Acesso não autorizado");
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> unauthorized(HttpServletRequest request, T data,
			String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.UNAUTHORIZED, customMsg);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new UserEMessage<>(data, message));
	}

	// 403 FORBIDDEN
	public static <T> ResponseEntity<UserEMessage<T>> forbidden(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.FORBIDDEN, "Acesso proibido");
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> forbidden(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.FORBIDDEN, customMsg);
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new UserEMessage<>(data, message));
	}

	// 404 NOT FOUND
	public static <T> ResponseEntity<UserEMessage<T>> notFound(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.NOT_FOUND, "Recurso não encontrado");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> notFound(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.NOT_FOUND, customMsg);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new UserEMessage<>(data, message));
	}

	// 500 INTERNAL SERVER ERROR
	public static <T> ResponseEntity<UserEMessage<T>> internalError(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno no servidor");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> internalError(HttpServletRequest request, T data,
			String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.INTERNAL_SERVER_ERROR, customMsg);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new UserEMessage<>(data, message));
	}

	// 204 NO CONTENT
	public static <T> ResponseEntity<UserEMessage<T>> noContent(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.NO_CONTENT, "Nenhum conteúdo para retornar");
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> noContent(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.NO_CONTENT, customMsg);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new UserEMessage<>(data, message));
	}

	// 409 CONFLICT
	public static <T> ResponseEntity<UserEMessage<T>> conflict(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.CONFLICT, "Conflito de dados");
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> conflict(HttpServletRequest request, T data, String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.CONFLICT, customMsg);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new UserEMessage<>(data, message));
	}

	// 422 UNPROCESSABLE ENTITY
	public static <T> ResponseEntity<UserEMessage<T>> unprocessableEntity(HttpServletRequest request, T data) {
		ApiMessage message = new ApiMessage(request, HttpStatus.UNPROCESSABLE_ENTITY,
				"Dados inválidos ou não processáveis");
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(new UserEMessage<>(data, message));
	}

	public static <T> ResponseEntity<UserEMessage<T>> unprocessableEntity(HttpServletRequest request, T data,
			String customMsg) {
		ApiMessage message = new ApiMessage(request, HttpStatus.UNPROCESSABLE_ENTITY, customMsg);
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(new UserEMessage<>(data, message));
	}
}
