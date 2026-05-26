package manon.service.user.impl;

import lombok.RequiredArgsConstructor;
import manon.document.user.FriendshipEntity;
import manon.document.user.FriendshipRequestEntity;
import manon.document.user.UserEntity;
import manon.err.user.FriendshipExistsException;
import manon.err.user.FriendshipRequestExistsException;
import manon.err.user.FriendshipRequestNotFoundException;
import manon.model.user.FriendshipEventCode;
import manon.repository.user.FriendshipRequestRepository;
import manon.service.user.FriendshipEventService;
import manon.service.user.FriendshipRequestService;
import manon.service.user.FriendshipService;
import manon.service.user.UserService;
import manon.util.ExistForTesting;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import static manon.model.user.FriendshipEventCode.TARGET_ACCEPTED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.TARGET_CANCELED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.TARGET_REJECTED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.TARGET_SENT_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.YOU_ACCEPTED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.YOU_CANCELED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.YOU_REJECTED_FRIEND_REQUEST;
import static manon.model.user.FriendshipEventCode.YOU_SENT_FRIEND_REQUEST;

@Service
@RequiredArgsConstructor
@Transactional
public class FriendshipRequestServiceImpl implements FriendshipRequestService {

    private final FriendshipRequestRepository friendshipRequestRepository;

    private final FriendshipService friendshipService;

    private final FriendshipEventService friendshipEventService;

    private final UserService userService;

    @Override
    public void askFriendship(long userIdFrom, long userIdTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptFriendshipRequest(long userIdFrom, long userIdTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rejectFriendshipRequest(long userIdFrom, long userIdTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancelFriendshipRequest(long userIdFrom, long userIdTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void deleteFriendshipRequest(long userIdFrom, long userIdTo, FriendshipEventCode eventCodeFrom, FriendshipEventCode eventCodeTo) {
        if (friendshipRequestRepository.countCouple(userIdFrom, userIdTo) > 0) {
            friendshipRequestRepository.deleteCouple(userIdFrom, userIdTo);
        } else {
            throw new FriendshipRequestNotFoundException();
        }
        friendshipEventService.registerEvents(userIdFrom, userIdTo, eventCodeFrom, eventCodeTo);
    }

    @Override
    @ExistForTesting(why = "AbstractIntegrationTest")
    public void deleteAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "FriendshipWSIntegrationTest")
    public long countFriendshipRequestCouple(long userId1, long userId2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "FriendshipWSIntegrationTest")
    public List<FriendshipRequestEntity> findAllFriendshipRequestsByRequestFrom(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "FriendshipWSIntegrationTest")
    public List<FriendshipRequestEntity> findAllFriendshipRequestsByRequestTo(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FriendshipRequestEntity> findAllFriendshipRequestsByRequestFromOrTo(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
