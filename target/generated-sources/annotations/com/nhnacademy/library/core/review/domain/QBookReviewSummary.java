package com.nhnacademy.library.core.review.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBookReviewSummary is a Querydsl query type for BookReviewSummary
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBookReviewSummary extends EntityPathBase<BookReviewSummary> {

    private static final long serialVersionUID = -1807972066L;

    public static final QBookReviewSummary bookReviewSummary = new QBookReviewSummary("bookReviewSummary");

    public final NumberPath<java.math.BigDecimal> averageRating = createNumber("averageRating", java.math.BigDecimal.class);

    public final NumberPath<Long> bookId = createNumber("bookId", Long.class);

    public final BooleanPath isGenerating = createBoolean("isGenerating");

    public final BooleanPath isSummaryDirty = createBoolean("isSummaryDirty");

    public final DateTimePath<java.time.LocalDateTime> lastReviewedAt = createDateTime("lastReviewedAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> lastSummarizedCount = createNumber("lastSummarizedCount", Long.class);

    public final NumberPath<Integer> rating1Count = createNumber("rating1Count", Integer.class);

    public final NumberPath<Integer> rating2Count = createNumber("rating2Count", Integer.class);

    public final NumberPath<Integer> rating3Count = createNumber("rating3Count", Integer.class);

    public final NumberPath<Integer> rating4Count = createNumber("rating4Count", Integer.class);

    public final NumberPath<Integer> rating5Count = createNumber("rating5Count", Integer.class);

    public final NumberPath<Long> reviewCount = createNumber("reviewCount", Long.class);

    public final StringPath reviewSummary = createString("reviewSummary");

    public final DateTimePath<java.time.LocalDateTime> updatedAt = createDateTime("updatedAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> version = createNumber("version", Long.class);

    public QBookReviewSummary(String variable) {
        super(BookReviewSummary.class, forVariable(variable));
    }

    public QBookReviewSummary(Path<? extends BookReviewSummary> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBookReviewSummary(PathMetadata metadata) {
        super(BookReviewSummary.class, metadata);
    }

}

