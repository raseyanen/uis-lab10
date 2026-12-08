package uis.service;

import java.util.List;
import uis.exception.BusinessRuleException;
import uis.model.Publication;
import uis.model.Role;
import uis.model.Session;
import uis.model.Teacher;
import uis.repo.UniversityRepository;

/** Прецеденты научной деятельности. */
public class ResearchService {
    private final UniversityRepository repository;

    public ResearchService(UniversityRepository repository) {
        this.repository = repository;
    }

    /** Прецедент «Зарегистрировать научную публикацию». */
    public Publication registerPublication(Session session, String title, int year, String journal) {
        session.requireRole(Role.TEACHER, Role.DEPARTMENT_HEAD);
        Publication publication = new Publication(repository.nextId(), title, year, journal,
                session.getTeacher());
        repository.addPublication(publication);
        return publication;
    }

    /** Прецедент «Добавить соавторов» (расширяет «Зарегистрировать научную публикацию»). */
    public void addCoauthor(Session session, int publicationId, int teacherId) {
        session.requireRole(Role.TEACHER, Role.DEPARTMENT_HEAD);
        Publication publication = repository.findPublication(publicationId);
        Teacher coauthor = repository.findTeacher(teacherId);
        if (publication == null || coauthor == null) {
            throw new BusinessRuleException("Публикация или соавтор не найдены");
        }
        if (!publication.getAuthors().contains(session.getTeacher())) {
            throw new BusinessRuleException("Добавлять соавторов может только автор публикации");
        }
        publication.addAuthor(coauthor);
    }

    public List<Publication> getMyPublications(Session session) {
        session.requireRole(Role.TEACHER, Role.DEPARTMENT_HEAD);
        return repository.findPublicationsOf(session.getTeacher());
    }
}
