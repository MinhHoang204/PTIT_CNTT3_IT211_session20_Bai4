@Entity
@Table(name = "student_tokens")
public class StudentToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tokenString;

    private boolean isRevoked;

    private boolean isExpired;

    @ManyToOne
    private Student student;
}