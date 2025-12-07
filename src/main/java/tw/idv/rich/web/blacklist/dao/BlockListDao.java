package tw.idv.rich.web.blacklist.dao;

import tw.idv.rich.web.user.pojo.User;

import java.util.List;


public interface BlockListDao {

	int updateBlockState(User user);
	
	List<User> selectAllBlock();

}
