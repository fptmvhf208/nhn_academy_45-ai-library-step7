package com.nhnacademy.library.core.book.dto;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.ConstructorExpression;
import javax.annotation.processing.Generated;

/**
 * com.nhnacademy.library.core.book.dto.QBookSearchResponse is a Querydsl Projection type for BookSearchResponse
 */
@Generated("com.querydsl.codegen.DefaultProjectionSerializer")
public class QBookSearchResponse extends ConstructorExpression<BookSearchResponse> {

    private static final long serialVersionUID = -1339082157L;

    public QBookSearchResponse(com.querydsl.core.types.Expression<Long> id, com.querydsl.core.types.Expression<String> isbn, com.querydsl.core.types.Expression<String> title, com.querydsl.core.types.Expression<String> volumeTitle, com.querydsl.core.types.Expression<String> authorName, com.querydsl.core.types.Expression<String> publisherName, com.querydsl.core.types.Expression<? extends java.math.BigDecimal> price, com.querydsl.core.types.Expression<java.time.LocalDate> editionPublishDate, com.querydsl.core.types.Expression<String> imageUrl, com.querydsl.core.types.Expression<String> bookContent) {
        super(BookSearchResponse.class, new Class<?>[]{long.class, String.class, String.class, String.class, String.class, String.class, java.math.BigDecimal.class, java.time.LocalDate.class, String.class, String.class}, id, isbn, title, volumeTitle, authorName, publisherName, price, editionPublishDate, imageUrl, bookContent);
    }

    public QBookSearchResponse(com.querydsl.core.types.Expression<Long> id, com.querydsl.core.types.Expression<String> isbn, com.querydsl.core.types.Expression<String> title, com.querydsl.core.types.Expression<String> volumeTitle, com.querydsl.core.types.Expression<String> authorName, com.querydsl.core.types.Expression<String> publisherName, com.querydsl.core.types.Expression<? extends java.math.BigDecimal> price, com.querydsl.core.types.Expression<java.time.LocalDate> editionPublishDate, com.querydsl.core.types.Expression<String> imageUrl, com.querydsl.core.types.Expression<String> bookContent, com.querydsl.core.types.Expression<Double> similarity) {
        super(BookSearchResponse.class, new Class<?>[]{long.class, String.class, String.class, String.class, String.class, String.class, java.math.BigDecimal.class, java.time.LocalDate.class, String.class, String.class, double.class}, id, isbn, title, volumeTitle, authorName, publisherName, price, editionPublishDate, imageUrl, bookContent, similarity);
    }

    public QBookSearchResponse(com.querydsl.core.types.Expression<Long> id, com.querydsl.core.types.Expression<String> isbn, com.querydsl.core.types.Expression<String> title, com.querydsl.core.types.Expression<String> volumeTitle, com.querydsl.core.types.Expression<String> authorName, com.querydsl.core.types.Expression<String> publisherName, com.querydsl.core.types.Expression<? extends java.math.BigDecimal> price, com.querydsl.core.types.Expression<java.time.LocalDate> editionPublishDate, com.querydsl.core.types.Expression<String> imageUrl, com.querydsl.core.types.Expression<String> bookContent, com.querydsl.core.types.Expression<Double> similarity, com.querydsl.core.types.Expression<Double> rrfScore, com.querydsl.core.types.Expression<? extends java.math.BigDecimal> averageRating, com.querydsl.core.types.Expression<Long> reviewCount, com.querydsl.core.types.Expression<String> reviewSummary) {
        super(BookSearchResponse.class, new Class<?>[]{long.class, String.class, String.class, String.class, String.class, String.class, java.math.BigDecimal.class, java.time.LocalDate.class, String.class, String.class, double.class, double.class, java.math.BigDecimal.class, long.class, String.class}, id, isbn, title, volumeTitle, authorName, publisherName, price, editionPublishDate, imageUrl, bookContent, similarity, rrfScore, averageRating, reviewCount, reviewSummary);
    }

}

