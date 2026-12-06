package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kpt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0803Kpt {
    void A5J(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, long j, long j2);

    void A5K(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, ThreadKey threadKey, long j, long j2, long j3);

    void AXB(FbUserSession fbUserSession, CommunityMemberListSource communityMemberListSource, long j, long j2);

    void AfG(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, long j, long j2);

    void Aom(FbUserSession fbUserSession, long j);

    void ApH(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, long j, long j2);

    void ApI(FbUserSession fbUserSession, long j);

    void FSZ(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, ThreadKey threadKey, long j, long j2, long j3);

    void G2t(FbUserSession fbUserSession, ThreadKey threadKey, boolean z);

    void G2w(FbUserSession fbUserSession, long j, long j2, boolean z);

    void G3n(FbUserSession fbUserSession, InterfaceC0645KnK interfaceC0645KnK, MemberRequestApprovalSetting memberRequestApprovalSetting, long j, long j2);

    void G3o(FbUserSession fbUserSession, MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting, ThreadKey threadKey);
}
