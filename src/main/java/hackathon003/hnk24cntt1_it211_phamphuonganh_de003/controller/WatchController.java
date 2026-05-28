package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.controller;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchAddNewDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdateDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdatePartDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.service.IWatchService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/watches")
@RequiredArgsConstructor
public class WatchController {
    private final IWatchService watchService;

    @GetMapping
    public ResponseEntity<?> getAllWatchList(
            @RequestParam (defaultValue = "", required = false) String model_name,
            @RequestParam (defaultValue = "", required = false) String brand,
            @PageableDefault(
                    size = 5,
                    page = 0,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )Pageable pageable
            ){
        return watchService.getAllWatches(pageable, model_name, brand);
    }

    @PostMapping
    public ResponseEntity<?> createNewWatch(
            @Valid @RequestBody WatchAddNewDTO newWatchDTO
    ){
        return watchService.addNewWatch(newWatchDTO);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateWatchInfo(
            @Valid @RequestBody WatchUpdateDTO watchUpdateDTO,
            @PathVariable Long id
            ){
        return watchService.updateWatchInfo(watchUpdateDTO, id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartOfWatch(
            @Valid @RequestBody WatchUpdatePartDTO watchUpdatePartDTO,
            @PathVariable Long id
            ){
        return watchService.updateWatchParts(watchUpdatePartDTO, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWatch(
            @PathVariable Long id
    ){
        return watchService.deleteWatch(id);
    }
}
