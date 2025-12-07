package tw.idv.rich.web.coach.dao;

import tw.idv.rich.web.coach.pojo.CoachCertificates;
import tw.idv.rich.web.coach.pojo.CoachEducations;
import tw.idv.rich.web.coach.pojo.CoachExperiences;
import tw.idv.rich.web.coach.pojo.CoachProfiles;
import tw.idv.rich.web.user.pojo.User;

import java.util.List;


public interface CoachDao {
	
	List<User> selectAllUser();
	
	CoachProfiles selectByUserId(Integer userId);
	
	CoachCertificates selectCertificateByCoachId(Integer coachId);
	
	CoachEducations selectEducationByCoachId(Integer coachId);
	
	CoachExperiences selectExperienceByCoachId(Integer coachId);
	
	int updateRole(Integer userId);
	
	int insertCoachProfiles(CoachProfiles coachProfiles);
	
	int insertCoachCertificates(CoachCertificates certificates);
	
	int insertCoachEducations(CoachEducations educations);
	
	int insertCoachExperiences(CoachExperiences experiences);
	
	int updateProfileBio(CoachProfiles profile);
	
	int updateEducation(CoachEducations education);
	
	int updateExperience(CoachExperiences experience);
	
	int updateCertificate(CoachCertificates certificate);

	User selectUserById(Integer userId);

	int updateApprovalStatus(CoachProfiles profile);
}
