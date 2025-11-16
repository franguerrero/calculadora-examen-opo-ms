package es.juntadeandalucia.iaap.seleccion.calculadoraexamenopoms.exception;

import es.juntadeandalucia.fwk.core.exception.ErrorCode;

import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
@Getter
public enum AppErrorCode implements ErrorCode {

	BUSI_001("Business exception example");

	private final String reasonPhrase;

}
