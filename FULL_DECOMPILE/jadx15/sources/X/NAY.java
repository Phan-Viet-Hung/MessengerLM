package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAY implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$beginCloseFriendsSelection$1";
    public final /* synthetic */ NTO A00;
    public final /* synthetic */ C1791LFi A01;

    public NAY(NTO nto, C1791LFi c1791LFi) {
        this.A01 = c1791LFi;
        this.A00 = nto;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        C1791LFi c1791LFi = this.A01;
        CallerContext callerContext = C1791LFi.A0x;
        C5049Mg2 c5049Mg2 = (C5049Mg2) 19I.A0F(c1791LFi.A0b);
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        0YG r0 = 18l.A0E(c1791LFi);
        NTO nto = this.A00;
        if (c5049Mg2.A01(r0, fbUserSession, nto).intValue() == 0) {
            MYX myx = c1791LFi.A0o;
            String strCsh = nto.Csh();
            csz.A0q(strCsh, 0);
            C5836MwK c5836MwK = new C5836MwK();
            c5836MwK.A00 = strCsh;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            myx.A01 = c5836MwK;
            return;
        }
        StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06(c1791LFi);
        String strCsh2 = nto.Csh();
        csz.A0q(strCsh2, 0);
        C4692MZz c4692MZz = statusComposerViewModelA06.A0o;
        Yoq yoq = c4692MZz.A03;
        C2523Ldq c2523Ldq = (C2523Ldq) yoq.getValue();
        NTO nto2 = c2523Ldq.A02;
        if (strCsh2.equals(nto2 != null ? nto2.Csh() : null)) {
            c4692MZz.A02 = null;
            C2523Ldq.A02(c2523Ldq, null, yoq, 927);
        }
        C1791LFi.A06(c1791LFi).A0W();
    }
}
