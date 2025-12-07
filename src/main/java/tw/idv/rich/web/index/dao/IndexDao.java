package tw.idv.rich.web.index.dao;

import java.util.List;

import tw.idv.rich.core.dao.CoreDao;
import tw.idv.rich.web.coach.pojo.CoachProfiles;
import tw.idv.rich.web.promotions.pojo.CoursePromo;
import tw.idv.rich.web.user.pojo.User;

public interface IndexDao extends CoreDao<CoursePromo, Integer>{

	List<CoachProfiles> selectAllCoach();

	User selectUserById(Integer userId);

}
