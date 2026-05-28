package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.repository;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.entity.Watch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface WatchRepository extends JpaRepository<Watch, Long> {

    // lấy danh sách Watch kèm tìm kiếm ? phân trang

    @Query("select w from Watch w where w.is_deleted = false and" +
            " w.model_name like concat('%', :model_name, '%') and " +
            "w.brand like concat('%', :brand, '%')")
    Page<Watch> getAllWatch(Pageable pageable, @Param("model_name") String model_name, @Param("brand") String brand);

    @Query("select w from Watch w where w.id = :id and w.is_deleted = false")
    Optional<Watch> getWatchById(@Param("id") Long id);
}
