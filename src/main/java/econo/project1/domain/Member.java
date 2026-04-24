package econo.project1.domain;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Data
@Entity
@Table
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Long id;

    private String name;

    @Column(unique = true)
    private Long kakaoId;

    @Column(unique = true)
    private String accessToken;


}
