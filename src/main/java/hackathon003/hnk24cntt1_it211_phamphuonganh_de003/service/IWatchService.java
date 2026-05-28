package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.service;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchAddNewDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdateDTO;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto.WatchUpdatePartDTO;
import org.springframework.http.ResponseEntity;

import org.springframework.data.domain.Pageable;

public interface IWatchService {
    // Lấy danh sach thực thể kèm tìm kiêms them model_nam, brand kèo phân trang
    ResponseEntity<?> getAllWatches(Pageable pageable, String modelName, String brand);

    // Thêm mới Watch
    ResponseEntity<?> addNewWatch(WatchAddNewDTO newWatch);

    // Cập nhật thông tin Watch
    ResponseEntity<?> updateWatchInfo(WatchUpdateDTO updateWatchDTO, Long id);

    // Cập nhật 1 phần thông tin Watch
    ResponseEntity<?> updateWatchParts(WatchUpdatePartDTO updatePartDTO, Long id);

    // Xóa Watch theo ID
    ResponseEntity<?> deleteWatch(Long watchId);

}
