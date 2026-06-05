package com.stackunderflow.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, String> {
    List<Bookmark> findByDeviceUuid(String deviceUuid);
    Optional<Bookmark> findByCardIdAndDeviceUuid(String cardId, String deviceUuid);
    boolean existsByCardIdAndDeviceUuid(String cardId, String deviceUuid);
    void deleteByCardIdAndDeviceUuid(String cardId, String deviceUuid);
}
