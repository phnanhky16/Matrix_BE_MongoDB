package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.AppSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppSettingRepository extends JpaRepository<AppSetting, Integer> {
    Optional<AppSetting> findBySettingName(String settingName);
}
