@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer lessonsCompleted;

    private LocalDate enrolledDate;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Course course;
}