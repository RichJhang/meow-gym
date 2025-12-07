package tw.idv.rich.web.blacklist.service;

import tw.idv.rich.web.user.pojo.User;

import java.util.List;


public interface BlockListService {

	List<User> selectAllBlockService();

	int updateBlockStateService(User user);

	int updateUnlockStateService(User user);
}
