package manon.service.user.impl;

import lombok.RequiredArgsConstructor;
import manon.document.user.FriendshipEventEntity;
import manon.document.user.UserEntity;
import manon.model.user.FriendshipEventCode;
import manon.repository.user.FriendshipEventRepository;
import manon.service.user.FriendshipEventService;
import manon.service.user.UserService;
import manon.util.ExistForTesting;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FriendshipEventServiceImpl implements FriendshipEventService {

    private final FriendshipEventRepository friendshipEventRepository;

    private final UserService userService;

    @Override
    public List<FriendshipEventEntity> findAllFriendshipEventsByUserOrderByCreationDateDesc(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerEvents(long userIdFrom, long userIdTo, FriendshipEventCode eventCodeFrom, FriendshipEventCode eventCodeTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Keep only {@link FriendshipEventEntity.Validation#MAX_EVENTS_PER_USER} recent friendshipEvents on users.
     */
    private void keepEvents(long... userIds) {
        for (long userId : userIds) {
            List<FriendshipEventEntity> events = friendshipEventRepository.findAllByUserOrderByCreationDateDesc(userId);
            if (events.size() > FriendshipEventEntity.Validation.MAX_EVENTS_PER_USER) {
                friendshipEventRepository.deleteAll(events.subList(FriendshipEventEntity.Validation.MAX_EVENTS_PER_USER, events.size()));
            }
        }
    }

    @Override
    @ExistForTesting(why = "FriendshipWSIntegrationTest")
    public long countAllFriendshipEventsByUser(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "FriendshipWSIntegrationTest")
    public void deleteAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
