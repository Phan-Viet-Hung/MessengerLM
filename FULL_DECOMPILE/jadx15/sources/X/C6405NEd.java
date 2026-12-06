package X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.quizstate.host.StudyQuizArgs;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NEd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6405NEd implements InterfaceC7027Nbw {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ 5Hh A01;
    public final /* synthetic */ Axc A02;
    public final /* synthetic */ Gq7 A03;
    public final /* synthetic */ InterfaceC6707NSb A04;
    public final /* synthetic */ C6403NEb A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ 02y A07;
    public final /* synthetic */ boolean A08;

    public C6405NEd(ThreadKey threadKey, 5Hh r2, Axc axc, Gq7 gq7, InterfaceC6707NSb interfaceC6707NSb, C6403NEb c6403NEb, String str, 02y r8, boolean z) {
        this.A07 = r8;
        this.A08 = z;
        this.A01 = r2;
        this.A03 = gq7;
        this.A00 = threadKey;
        this.A02 = axc;
        this.A04 = interfaceC6707NSb;
        this.A06 = str;
        this.A05 = c6403NEb;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC7027Nbw
    public void Ez0(int i) throws 0S4 {
        C5990Myx c5990Myx;
        Bundle bundleA00;
        5Hh r13;
        if (i == AbstractC1602L6v.A0E(this.A07)) {
            boolean z = this.A08;
            if (z || (r13 = this.A01) == null) {
                c5990Myx = null;
            } else {
                Gq7 gq7 = this.A03;
                2QH r0 = Gq7.A0g;
                FbUserSession fbUserSession = gq7.A02;
                ThreadKey threadKey = this.A00;
                Axc axc = this.A02;
                AZ7 az7 = axc.A01;
                csz.A0n(fbUserSession);
                csz.A0f(az7);
                9RY r9 = ((5rq) 1DJ.A06(fbUserSession, 98618)).A00(threadKey);
                38A r3 = (38A) 195.A02(163871);
                0qG r2 = ANS.A0K();
                Fvv fvv = new Fvv(fbUserSession, threadKey, 64);
                csz.A0i(r3);
                csz.A0j(r2);
                C4670MYs c4670MYs = new C4670MYs();
                c4670MYs.A00 = fbUserSession;
                c4670MYs.A02 = threadKey;
                c4670MYs.A05 = az7;
                c4670MYs.A04 = r13;
                c4670MYs.A06 = r9;
                c4670MYs.A03 = r3;
                c4670MYs.A01 = r2;
                c4670MYs.A08 = fvv;
                String str = ((4w8) az7).A0A;
                String str2 = ((4w8) az7).A08;
                csz.A0q(str2, 1);
                if (str == null || str.length() <= 0) {
                    str = str2;
                }
                c4670MYs.A07 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5990Myx = new C5990Myx(c4670MYs, axc, gq7);
            }
            Gq7 gq8 = this.A03;
            2QH r1 = Gq7.A0g;
            Context context = gq8.A01;
            FbUserSessionImpl fbUserSessionImpl = this.A04;
            ThreadKey threadKey2 = this.A00;
            AZ7 az8 = this.A02.A01;
            String str3 = ((4w8) az8).A08;
            String str4 = ((4w8) az8).A0A;
            csz.A0n(str3);
            String str5 = this.A06;
            long j = ((4w8) az8).A02;
            C6403NEb c6403NEb = this.A05;
            csz.A0n(context);
            if (str4 == null || str4.length() <= 0 || c6403NEb.A1R || str5.length() > 131072) {
                return;
            }
            boolean zA1I = threadKey2.A1I();
            if (z) {
                if (zA1I || c5990Myx != null) {
                    return;
                }
            } else if (!zA1I) {
                return;
            }
            if (!C5267Mkt.A01(fbUserSessionImpl) || (bundleA00 = eCT.A00(c6403NEb.A0V)) == null) {
                return;
            }
            String str6 = ((FbUserSession) fbUserSessionImpl).A00;
            boolean z2 = c6403NEb.A12;
            boolean z3 = c6403NEb.A14;
            csz.A0n(str6);
            StudyQuizArgs studyQuizArgs = new StudyQuizArgs();
            studyQuizArgs.A04 = str6;
            studyQuizArgs.A03 = threadKey2;
            studyQuizArgs.A05 = str3;
            studyQuizArgs.A06 = str4;
            studyQuizArgs.A07 = str5;
            studyQuizArgs.A00 = i;
            studyQuizArgs.A01 = j;
            studyQuizArgs.A02 = bundleA00;
            studyQuizArgs.A08 = z2;
            studyQuizArgs.A09 = z3;
            studyQuizArgs.A0A = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            N5W n5wA00 = AbstractC4499MSa.A00(studyQuizArgs, fbUserSessionImpl);
            if (n5wA00 == null || !MSZ.A00(c6403NEb, n5wA00, str5)) {
                return;
            }
            T0C t0c = T0C.A00;
            MEJ mej = MEJ.Default;
            AbstractC4944MeE.A00(context, studyQuizArgs, AbstractC5336Mmg.A02(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, AbstractC5336Mmg.A00(context), AbstractC5336Mmg.A01(context), T1o.A0d, T1o.A0e, t0c, null, mej, null, null, true), fbUserSessionImpl, new C6524NKy(18, c5990Myx, n5wA00, z));
        }
    }
}
