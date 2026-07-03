package com.nhnacademy.library.core.book.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QBook is a Querydsl query type for Book
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBook extends EntityPathBase<Book> {

    private static final long serialVersionUID = -923411263L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QBook book = new QBook("book");

    public final StringPath authorName = createString("authorName");

    public final StringPath bookContent = createString("bookContent");

    public final DateTimePath<java.time.OffsetDateTime> createdAt = createDateTime("createdAt", java.time.OffsetDateTime.class);

    public final DatePath<java.time.LocalDate> editionPublishDate = createDate("editionPublishDate", java.time.LocalDate.class);

    public final ArrayPath<float[], Float> embedding = createArray("embedding", float[].class);

    public final DatePath<java.time.LocalDate> firstPublishDate = createDate("firstPublishDate", java.time.LocalDate.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imageUrl = createString("imageUrl");

    public final StringPath isbn = createString("isbn");

    public final NumberPath<java.math.BigDecimal> price = createNumber("price", java.math.BigDecimal.class);

    public final StringPath publisherName = createString("publisherName");

    public final com.nhnacademy.library.core.review.domain.QBookReviewSummary reviewSummary;

    public final StringPath subtitle = createString("subtitle");

    public final StringPath title = createString("title");

    public final DateTimePath<java.time.OffsetDateTime> updatedAt = createDateTime("updatedAt", java.time.OffsetDateTime.class);

    public final StringPath volumeTitle = createString("volumeTitle");

    public QBook(String variable) {
        this(Book.class, forVariable(variable), INITS);
    }

    public QBook(Path<? extends Book> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QBook(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QBook(PathMetadata metadata, PathInits inits) {
        this(Book.class, metadata, inits);
    }

    public QBook(Class<? extends Book> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.reviewSummary = inits.isInitialized("reviewSummary") ? new com.nhnacademy.library.core.review.domain.QBookReviewSummary(forProperty("reviewSummary")) : null;
    }

}

