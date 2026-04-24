package econo.project1.controller;


import econo.project1.domain.Group;
import econo.project1.domain.GroupMember;
import econo.project1.domain.Member;
import econo.project1.repository.GroupMemberRepository;
import econo.project1.repository.GroupRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class GroupMemberController {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    @GetMapping("/group/{id}/members")
    public String groupMembers(@PathVariable Long id, Model model, HttpSession session) {
        Member loginMember = (Member) session.getAttribute("loginMember");
        model.addAttribute("loginMember", loginMember);

        Optional<Group> findGroup = groupRepository.findById(id);
        if (findGroup.isEmpty()) {
            model.addAttribute("errorMessage", "그룹이 존재하지 않습니다.");
            return "error";
        }
        List<GroupMember> findGroupMember = groupMemberRepository.findByGroup(findGroup.get());
        model.addAttribute("findInGroup", findGroupMember);

        return "/group/members";
    }
}
