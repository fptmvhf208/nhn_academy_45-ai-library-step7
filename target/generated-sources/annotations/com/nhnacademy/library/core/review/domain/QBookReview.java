package com.nhnacademy.library.core.review.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QBookReview is a Querydsl query type for BookReview
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBookReview extends EntityPathBase<BookReview> {

    private static final long serialVersionUID = 746574184L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QBookReview bookReview = new QBookReview("bookReview");

    public final com.nhnacademy.library.core.book.domain.QBook book;

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.OffsetDateTime> createdAt = createDateTime("createdAt", java.time.OffsetDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Integer> rating = createNumber("rating", Integer.class);

    public QBookReview(String variable) {
        this(BookReview.class, forVariable(variable), INITS);
    }

    public QBookReview(Path<? extends BookReview> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QBookReview(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QBookReview(PathMetadata metadata, PathInits inits) {
        this(BookReview.class, metadata, inits);
    }

    public QBookReview(Class<? extends BookReview> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.book = inits.isInitialized("book") ? new com.nhnacademy.library.core.book.domain.QBook(forProperty("book"), inits.get("book")) : null;
    }

}

