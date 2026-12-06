package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBG implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$launchCloseFriendsPicker$1";
    public final /* synthetic */ NTO A00;
    public final /* synthetic */ C1791LFi A01;
    public final /* synthetic */ boolean A02;

    public NBG(NTO nto, C1791LFi c1791LFi, boolean z) {
        this.A01 = c1791LFi;
        this.A00 = nto;
        this.A02 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        MYX myx;
        String strCsh;
        C1791LFi c1791LFi = this.A01;
        CallerContext callerContext = C1791LFi.A0x;
        C5049Mg2 c5049Mg2 = (C5049Mg2) 19I.A0F(c1791LFi.A0b);
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession != null) {
            0YG r0 = 18l.A0E(c1791LFi);
            NTO nto = this.A00;
            int iIntValue = c5049Mg2.A01(r0, fbUserSession, nto).intValue();
            if (iIntValue != 0) {
                boolean z = nto instanceof C5832MwG;
                if (iIntValue != 2) {
                    if (z) {
                        C1791LFi.A06(c1791LFi).A0h(((C5832MwG) nto).A03);
                        Context context = c1791LFi.A00;
                        if (context == null) {
                            AbstractC1600L6t.A1A();
                        } else {
                            C1791LFi.A0c(c1791LFi, context.getString(2132038389));
                        }
                    }
                } else if (z && this.A02) {
                    myx = c1791LFi.A0o;
                    strCsh = ((C5832MwG) nto).A03;
                } else if (z) {
                    C1791LFi.A06(c1791LFi).A0h(((C5832MwG) nto).A03);
                }
                C1791LFi.A06(c1791LFi).A0W();
                return;
            }
            myx = c1791LFi.A0o;
            strCsh = nto.Csh();
            csz.A0n(strCsh);
            C5836MwK c5836MwK = new C5836MwK();
            c5836MwK.A00 = strCsh;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            myx.A01 = c5836MwK;
            return;
        }
        18k.A1I();
        throw 0S4.createAndThrow();
    }
}
