package test.karina.mobileapp.exercise4;

import test.karina.mobileapp.example4.networking.NetworkErrorException;
import test.karina.mobileapp.exercise4.networking.UserProfileHttpEndpointSync;
import test.karina.mobileapp.exercise4.users.User;
import test.karina.mobileapp.exercise4.users.UsersCache;
import test.karina.mobileapp.exercise4.networking.UserProfileHttpEndpointSync.EndpointResult;

public class FetchUserProfileUseCaseSync {

    public enum UseCaseResult {
        SUCCESS,
        FAILURE,
        NETWORK_ERROR
    }

    private final UserProfileHttpEndpointSync mUserProfileHttpEndpointSync;
    private final UsersCache mUsersCache;

    public FetchUserProfileUseCaseSync(UserProfileHttpEndpointSync userProfileHttpEndpointSync,
                                       UsersCache usersCache) {
        mUserProfileHttpEndpointSync = userProfileHttpEndpointSync;
        mUsersCache = usersCache;
    }

    public UseCaseResult fetchUserProfileSync(String userId) {
        EndpointResult endpointResult;
        try {
            // the bug here is that userId is not passed to endpoint - fixed
            endpointResult = mUserProfileHttpEndpointSync.getUserProfile(userId);
            // the bug here is that I don't check for successful result and it's also a duplication
            // of the call later in this method - fixed by removing the code below
//            mUsersCache.cacheUser(
//                    new User(userId, endpointResult.getFullName(), endpointResult.getImageUrl()));
        } catch (NetworkErrorException e) {
            return UseCaseResult.NETWORK_ERROR;
        }

        if (isSuccessfulEndpointResult(endpointResult)) {
            mUsersCache.cacheUser(
                    new User(userId, endpointResult.getFullName(), endpointResult.getImageUrl()));

            return UseCaseResult.SUCCESS; // added fix
        }

        // the bug here is that I return wrong result in case of an unsuccessful server response - fixed
        return UseCaseResult.FAILURE;
    }

    private boolean isSuccessfulEndpointResult(EndpointResult endpointResult) {
        return endpointResult.getStatus() == UserProfileHttpEndpointSync.EndpointResultStatus.SUCCESS;
    }
}
