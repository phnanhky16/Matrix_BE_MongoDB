package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.option.OptionRequest;
import com.phnanhky.matrix.dto.option.OptionResponse;

import java.util.List;
import java.util.Optional;

public interface OptionService {
    List<OptionResponse> getAllOptions();
    Optional<OptionResponse> getOptionById(Integer id);
    OptionResponse createOption(OptionRequest request);
    OptionResponse updateOption(Integer id, OptionRequest request);
    void deleteOption(Integer id);
}
