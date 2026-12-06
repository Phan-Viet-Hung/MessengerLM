package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Set;

/* JADX INFO: renamed from: X.KRf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0103KRf implements 60H {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K4t A02;
    public final /* synthetic */ MailboxCallback A03;
    public final /* synthetic */ String A04;

    public C0103KRf(FbUserSession fbUserSession, K4t k4t, MailboxCallback mailboxCallback, String str, long j) {
        this.A02 = k4t;
        this.A00 = j;
        this.A04 = str;
        this.A03 = mailboxCallback;
        this.A01 = fbUserSession;
    }

    public final void F8S(Set set) {
        if (set.contains("tam_query_report")) {
            K4t k4t = this.A02;
            long j = this.A00;
            String str = this.A04;
            MailboxCallback mailboxCallback = this.A03;
            FbUserSession fbUserSession = this.A01;
            MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession, 116160);
            5He r0 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r0);
            18m.A15(mailboxFutureImplA03, r0, new HvE(mailboxFeatureA0W, mailboxFutureImplA03, str, 11, j), false);
            mailboxFutureImplA03.A08(19I.A0G(k4t.A01));
            mailboxFutureImplA03.FnP(new Hr9(35, fbUserSession, mailboxCallback, k4t));
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
