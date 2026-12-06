package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;

/* JADX INFO: renamed from: X.Kpp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0800Kpp {
    Object G6M(FbUserSession fbUserSession, AdditionalActionsPage additionalActionsPage);

    Object G6N(FbUserSession fbUserSession, BlockPage blockPage);

    Object G6O(FbUserSession fbUserSession, EvidencePage evidencePage);

    Object G6P(FbUserSession fbUserSession, FeedbackPage feedbackPage);

    Object G6Q(FbUserSession fbUserSession, GroupMembersPage groupMembersPage);

    Object G6R(FbUserSession fbUserSession, MarketplaceFeedbackPage marketplaceFeedbackPage);

    Object G6f(EvidenceSearchPage evidenceSearchPage);
}
