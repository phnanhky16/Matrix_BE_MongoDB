package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.AppSetting;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppSettingRepository extends MongoRepository<AppSetting, String> {
    Optional<AppSetting> findBySettingName(String settingName);
}
