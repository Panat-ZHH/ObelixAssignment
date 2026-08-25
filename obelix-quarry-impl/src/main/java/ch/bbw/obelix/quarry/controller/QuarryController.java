package ch.bbw.obelix.quarry.controller;

import java.util.List;
import java.util.UUID;

import ch.bbw.obelix.quarry.api.QuarryApi;
import ch.bbw.obelix.quarry.api.dto.MenhirDto;
import ch.bbw.obelix.quarry.service.QuarryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class QuarryController implements QuarryApi {

	private final QuarryService quarryService;

	@Override
	public List<MenhirDto> getAllMenhirs() {
		return quarryService.getAllMenhirs();
	}

	@Override
	public MenhirDto getMenhirById(@PathVariable UUID menhirId) {
		return quarryService.getMenhirById(menhirId);
	}

	@Override
	public void deleteById(@PathVariable UUID menhirId) {
		quarryService.deleteById(menhirId);
	}
}
