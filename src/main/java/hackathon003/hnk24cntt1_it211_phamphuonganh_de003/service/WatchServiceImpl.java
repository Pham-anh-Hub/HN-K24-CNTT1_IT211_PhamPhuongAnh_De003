package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.service;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.exceptions.NotFoundException;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchAddNewDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdateDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdatePartDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.entity.Watch;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.repository.WatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;




@Service
@RequiredArgsConstructor
public class WatchServiceImpl implements IWatchService{
    private final WatchRepository watchRepository;

    @Override
    public ResponseEntity<?> getAllWatches(Pageable pageable, String modelName, String brand) {
        Page<Watch> watchPage = watchRepository.getAllWatch(pageable, modelName, brand);
        if (watchPage.getContent().isEmpty()){
            return ResponseEntity.ok("Danh sách đồng hồ hiện đang trống!");
        }

        return ResponseEntity.ok(watchPage.getContent());
    }

    @Override
    public ResponseEntity<?> addNewWatch(WatchAddNewDTO newWatchDTO) {
        Watch newWatch = new Watch(
                null,
                newWatchDTO.getModel_name(),
                newWatchDTO.getBrand(),
                newWatchDTO.getPrice(),
                newWatchDTO.getMovement_type(),
                newWatchDTO.getStatus(),
                false
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(watchRepository.save(newWatch));
    }

    @Override
    public ResponseEntity<?> updateWatchInfo(WatchUpdateDTO updateWatchDTO, Long id) {
        Watch targetUpdate = watchRepository.getWatchById(id).orElseThrow(() -> new NotFoundException("Không tìm thấy đồng hồ cần cập nhật với id " + id + " đồng hồ không tồn tại hoặc đã bị xóa"));

        targetUpdate.setModel_name(updateWatchDTO.getModel_name());
        targetUpdate.setBrand(updateWatchDTO.getBrand());
        targetUpdate.setMovement_type(updateWatchDTO.getMovement_type());
        targetUpdate.setPrice(updateWatchDTO.getPrice());
        targetUpdate.setStatus(updateWatchDTO.getStatus());

        return ResponseEntity.ok(targetUpdate);
    }

    @Override
    public ResponseEntity<?> updateWatchParts(WatchUpdatePartDTO updatePartDTO, Long id) {
        Watch targetUpdateParts = watchRepository.getWatchById(id).orElseThrow(() -> new NotFoundException("Không tìm thấy đồng hồ cần cập nhật với id " + id + " đồng hồ không tồn tại hoặc đã bị xóa"));

        if(updatePartDTO.getModel_name() != null){
            targetUpdateParts.setModel_name(updatePartDTO.getModel_name());
        }

        if (updatePartDTO.getBrand() != null){
            targetUpdateParts.setBrand(updatePartDTO.getBrand());
        }

        if (updatePartDTO.getMovement_type() != null){
            targetUpdateParts.setMovement_type(updatePartDTO.getMovement_type());
        }

        if (updatePartDTO.getStatus() != null){
            targetUpdateParts.setStatus(updatePartDTO.getStatus());
        }

        if (updatePartDTO.getPrice() != null){
            targetUpdateParts.setPrice(updatePartDTO.getPrice());
        }

        return ResponseEntity.ok(watchRepository.save(targetUpdateParts));
    }

    @Override
    public ResponseEntity<?> deleteWatch(Long watchId) {
        Watch targetDelete = watchRepository.getWatchById(watchId).orElseThrow(() -> new NotFoundException("Không tìm thấy đồng hồ cần xóa với id " + watchId + " đồng hồ không tồn tại hoặc đã bị xóa trước đó"));
        targetDelete.set_deleted(true);
        watchRepository.save(targetDelete);
        return ResponseEntity.noContent().build();
    }
}
