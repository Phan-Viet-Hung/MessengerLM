package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* JADX INFO: renamed from: X.Kcf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0384Kcf implements Runnable {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowItemActionHandler$onOpenImmersiveProfileForUser$1$1";
    public final /* synthetic */ 8eU A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 8eX A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ UserKey A04;

    public RunnableC0384Kcf(8eU r1, FbUserSession fbUserSession, 8eX r3, ThreadKey threadKey, UserKey userKey) {
        this.A04 = userKey;
        this.A01 = fbUserSession;
        this.A02 = r3;
        this.A03 = threadKey;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Jt8 jt8 = (Jt8) 190.A03(115348);
        User userA0T = HqB.A0T(HqA.A0b(), this.A04.id);
        FbUserSession fbUserSession = this.A01;
        jt8.A01(this.A02.A01, this.A00, fbUserSession, this.A03, userA0T);
    }
}
