package es.juntadeandalucia.iaap.seleccion.calculadoraexamenopoms.controller;

import static org.springframework.http.HttpStatus.OK;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;

@RestController
@RequestMapping("/v1/")
@Tags({
    @Tag(name = "Default", description = "Api por defecto")
})
public class Controller {


	@GetMapping(produces = { "text/plain" })
    @Operation(
    		summary = "Hola Mundo",
            description = "Enviar un mensaje de Hola Mundo",
            tags = {"Default"}
    )
	public ResponseEntity<String> getHelloWorld() {
		return new ResponseEntity<>("Hello World", OK);
	}		
}