package econo.project1.repository;

import econo.project1.domain.Group;
import econo.project1.domain.GroupMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {
    List<GroupMember> findByGroup(Group group);

    @Override
    Optional<GroupMember> findById(Long aLong);
}
