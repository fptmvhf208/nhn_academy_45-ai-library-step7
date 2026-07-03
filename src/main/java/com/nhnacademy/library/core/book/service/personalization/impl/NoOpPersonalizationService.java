package com.nhnacademy.library.core.book.service.personalization.impl;

import com.nhnacademy.library.core.book.dto.BookSearchResponse;
import com.nhnacademy.library.core.book.service.personalization.PersonalizationService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Step 7 전용 스텁 — Telegram 피드백 없이 검색 결과를 그대로 반환합니다.
 */
@Service
public class NoOpPersonalizationService implements PersonalizationService {

    @Override
    public float[] calculateUserPreferenceVector(Long chatId) {
        return null;
    }

    @Override
    public List<BookSearchResponse> personalizedSearch(List<BookSearchResponse> results, Long chatId) {
        return results;
    }

    @Override
    public void evictUserPreferenceCache(Long chatId) {
        // no-op
    }
}