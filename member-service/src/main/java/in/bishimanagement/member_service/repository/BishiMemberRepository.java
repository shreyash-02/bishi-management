package in.bishimanagement.member_service.repository;

import in.bishimanagement.member_service.entity.BishiMember;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BishiMemberRepository extends JpaRepository<BishiMember,Long> {

    long countByGroupId(Long groupId);

    boolean existsByGroupIdAndMemberId(Long groupId, Long memberId);

    List<BishiMember> findByMemberId(Long memberId);

    Optional<BishiMember> findFirstByMemberIdOrderByIdAsc(Long memberId);

    // next member number for a group (1 if the group is empty)
    @Query("SELECT COALESCE(MAX(b.memberNumber), 0) FROM BishiMember b WHERE b.groupId = :groupId")
    int findMaxMemberNumber(@Param("groupId") Long groupId);

    // list screen: optional group filter + name search (name is never null, service passes "")
    @Query(value = """
            SELECT b FROM BishiMember b JOIN FETCH b.member m
            WHERE (:groupId IS NULL OR b.groupId = :groupId)
              AND LOWER(m.fullName) LIKE LOWER(CONCAT('%', :name, '%')) AND m.deleted = false
            """,
            countQuery = """
            SELECT COUNT(b) FROM BishiMember b JOIN b.member m
            WHERE (:groupId IS NULL OR b.groupId = :groupId)
              AND LOWER(m.fullName) LIKE LOWER(CONCAT('%', :name, '%')) AND m.deleted = false
            """)
    Page<BishiMember> search(@Param("groupId") Long groupId,
                             @Param("name") String name,
                             Pageable pageable);

    // BishiMemberRepository
    @Query(value = "SELECT pg_advisory_xact_lock(:groupId)", nativeQuery = true)
    Object lockGroup(@Param("groupId") Long groupId);
}
