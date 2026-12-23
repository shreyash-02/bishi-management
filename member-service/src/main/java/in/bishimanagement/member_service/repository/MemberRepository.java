package in.bishimanagement.member_service.repository;

import in.bishimanagement.member_service.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {


        boolean existsByMobileAndIdNotAndDeletedFalse(String mobile, Long id);   // update

        Optional<Member> findByIdAndDeletedFalse(Long id);                        // get, update, status
        Optional<Member> findByMobileAndDeletedFalse(String mobile);              // create
    }

