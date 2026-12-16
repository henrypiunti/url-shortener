package com.henrypiunti.url_shortener.doc;

import com.henrypiunti.url_shortener.dto.CreateUrlDto;
import com.henrypiunti.url_shortener.dto.UrlResponseDto;
import com.henrypiunti.url_shortener.exception.NotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

@Tag(name = "URLs")
public interface UrlControllerDoc {

    @Operation(summary = "Create a short URL",
            description = "Returns the same short URL if the original URL was already shortened")
    @ApiResponse(responseCode = "201", description = "Short URL created")
    @ApiResponse(responseCode = "400", description = "Invalid URL",
            content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject("""
                            {
                              "title": "Bad Request",
                              "status": 400,
                              "detail": "Validation failed",
                              "errors": { "originalUrl": "URL is invalid" }
                            }
                            """)))
    ResponseEntity<UrlResponseDto> create(CreateUrlDto dto);

    @Operation(summary = "Redirect to the original URL")
    @ApiResponse(responseCode = "302", description = "Redirect to the original URL",
            headers = @Header(name = "Location", description = "Original URL", schema = @Schema(type = "string")))
    @ApiResponse(responseCode = "404", description = "URL not found",
            content = @Content(
                    mediaType = "application/problem+json",
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject("""
                            {
                              "title": "Not Found",
                              "status": 404,
                              "detail": "URL not found"
                            }
                            """)))
    ResponseEntity<Void> redirect(String code) throws NotFoundException;
}
