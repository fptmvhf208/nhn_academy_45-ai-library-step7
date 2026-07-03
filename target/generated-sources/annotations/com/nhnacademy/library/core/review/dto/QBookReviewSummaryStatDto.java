package com.nhnacademy.library.core.review.dto;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.ConstructorExpression;
import javax.annotation.processing.Generated;

/**
 * com.nhnacademy.library.core.review.dto.QBookReviewSummaryStatDto is a Querydsl Projection type for BookReviewSummaryStatDto
 */
@Generated("com.querydsl.codegen.DefaultProjectionSerializer")
public class QBookReviewSummaryStatDto extends ConstructorExpression<BookReviewSummaryStatDto> {

    private static final long serialVersionUID = 1681272152L;

    public QBookReviewSummaryStatDto(com.querydsl.core.types.Expression<Long> reviewCount, com.querydsl.core.types.Expression<Double> averageRating, com.querydsl.core.types.Expression<Integer> rating1Count, com.querydsl.core.types.Expression<Integer> rating2Count, com.querydsl.core.types.Expression<Integer> rating3Count, com.querydsl.core.types.Expression<Integer> rating4Count, com.querydsl.core.types.Expression<Integer> rating5Count, com.querydsl.core.types.Expression<java.time.OffsetDateTime> lastReviewedAt) {
        super(BookReviewSummaryStatDto.class, new Class<?>[]{long.class, double.class, int.class, int.class, int.class, int.class, int.class, java.time.OffsetDateTime.class}, reviewCount, averageRating, rating1Count, rating2Count, rating3Count, rating4Count, rating5Count, lastReviewedAt);
    }

}

