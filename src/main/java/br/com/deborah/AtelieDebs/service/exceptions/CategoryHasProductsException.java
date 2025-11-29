package br.com.deborah.AtelieDebs.service.exceptions;

public class CategoryHasProductsException extends RuntimeException {
    public CategoryHasProductsException(String message) {
        super(message);
    }
}
