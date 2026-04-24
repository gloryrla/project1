package econo.project1.service;


import econo.project1.domain.Group;
import econo.project1.domain.GroupMember;
import econo.project1.domain.Member;
import econo.project1.repository.GroupMemberRepository;
import econo.project1.repository.GroupRepository;
import econo.project1.repository.MemberRepository;
import econo.project1.status.GroupRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    public GroupMember createGroup(String name, String description, Member member) {
        Group group = new Group();
        group.setName(name);
        group.setDescription(description);
        group.setOwner(member);
        group.setInviteCode(generateValue());
        groupRepository.save(group);

        GroupMember groupMember = new GroupMember();
        groupMember.setGroup(group);
        groupMember.setMember(member);
        groupMember.setRole(GroupRole.OWNER);
        groupMemberRepository.save(groupMember);

        return groupMember;
    }

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }



    private String generateValue() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
