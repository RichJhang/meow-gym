package tw.idv.rich.web.index.service;

import java.util.List;

import tw.idv.rich.web.coach.pojo.CoachProfiles;
import tw.idv.rich.web.promotions.pojo.CoursePromo;
import tw.idv.rich.web.user.pojo.User;

public interface IndexService {
	List<CoursePromo> findAllPromo();
	Boolean isOnSale (CoursePromo coursePromo);
	List<CoachProfiles> findAllCoach();
	Boolean coachApprovalStatus(User user);
}
