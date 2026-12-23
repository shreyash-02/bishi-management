package in.bishiManagement.bishiGroup.repository;

import in.bishiManagement.bishiGroup.entity.BishiGroup;
import in.bishiManagement.bishiGroup.enums.GroupStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BishiGroupRepository extends JpaRepository<BishiGroup,Long> {

    @Query("""
            SELECT g FROM BishiGroup g
            WHERE (:status IS NULL OR g.status = :status)
              AND LOWER(g.groupName) LIKE LOWER(CONCAT('%', :name, '%'))
            """
           )
        Page<BishiGroup> search(@Param("status") GroupStatus status,
                                @Param("name") String name,
                                Pageable pageable);
}

