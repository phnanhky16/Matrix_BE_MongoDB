package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.option.OptionRequest;
import com.phnanhky.matrix.dto.option.OptionResponse;
import com.phnanhky.matrix.entity.Options;
import com.phnanhky.matrix.mapper.OptionMapper;
import com.phnanhky.matrix.repository.OptionRepository;
import com.phnanhky.matrix.service.OptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OptionServiceImpl implements OptionService {

    private final OptionRepository optionRepository;
    private final OptionMapper optionMapper;

    @Override
    public List<OptionResponse> getAllOptions() {
        return optionRepository.findAll().stream()
                .map(optionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<OptionResponse> getOptionById(Integer id) {
        return optionRepository.findById(id)
                .map(optionMapper::toResponse);
    }

    @Override
    public OptionResponse createOption(OptionRequest request) {
        Options options = optionMapper.toEntity(request);
        Options saved = optionRepository.save(options);
        return optionMapper.toResponse(saved);
    }

    @Override
    public OptionResponse updateOption(Integer id, OptionRequest request) {
        return optionRepository.findById(id)
                .map(existing -> {
                    optionMapper.updateEntityFromRequest(request, existing);
                    Options saved = optionRepository.save(existing);
                    return optionMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Option not found with id: " + id));
    }

    @Override
    public void deleteOption(Integer id) {
        optionRepository.deleteById(id);
    }
}
