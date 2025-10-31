package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.option.OptionRequest;
import com.phnanhky.matrix.dto.option.OptionResponse;

import java.util.List;
import java.util.Optional;

public interface OptionService {
    List<OptionResponse> getAllOptions();
    Optional<OptionResponse> getOptionById(String id);
    OptionResponse createOption(OptionRequest request);
    OptionResponse updateOption(String id, OptionRequest request);
    void deleteOption(String id);
}
