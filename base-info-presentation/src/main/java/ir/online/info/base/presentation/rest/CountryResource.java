package ir.online.info.base.presentation.rest;


import ir.online.info.base.application.port.in.model.usecase.CountryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/country")
@RequiredArgsConstructor
public class CountryResource {

    private final CountryUseCase countryUseCase;

//    @GetMapping(value = "/get-all")
//    public UploadMediaResponse uploadImage(
//            @RequestParam("file") MultipartFile file,
//            @RequestParam(value = "ownerType", required = false) MediaOwnerType ownerType,
//            @RequestParam(value = "generateThumbnail", defaultValue = "false") boolean generateThumbnail,
//            @RequestParam(value = "ownerId", required = false) UUID ownerId
//    ) {
//        UploadMediaCmd command = uploadMediaCommandMapper.toCommand(file, ownerType);
//        UploadMediaResult mediaResult = countryUseCase.uploadMedia(command, IMAGE, ownerType, ownerId, generateThumbnail);
//        return uploadMediaCommandMapper.toResponse(mediaResult);
//    }

    @GetMapping(value = "/exist/{id}")
    public Boolean existById(@PathVariable UUID id) {
        return countryUseCase.existById(id);
    }


}