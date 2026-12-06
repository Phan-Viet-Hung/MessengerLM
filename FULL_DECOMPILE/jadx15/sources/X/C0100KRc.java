package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* JADX INFO: renamed from: X.KRc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0100KRc implements 60H {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JsE A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public C0100KRc(FbUserSession fbUserSession, JsE jsE, SettableFuture settableFuture, String str) {
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A01 = jsE;
        this.A02 = settableFuture;
    }

    public void F8S(Set set) {
        if (set == null || !set.contains("rtc_contact_social_context")) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession, 65581);
        long j = Long.parseLong(this.A03);
        C0123KRz c0123KRz = new C0123KRz(6, fbUserSession, this.A02, this.A01, this);
        5He r0 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
        MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, c0123KRz);
        if (r0.Faj(new Hr8(50, j, mailboxFeatureA0W, mailboxFutureImplA05))) {
            return;
        }
        mailboxFutureImplA05.cancel(false);
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
