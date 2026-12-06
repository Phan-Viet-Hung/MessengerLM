package X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickEventImpl;
import java.util.regex.Pattern;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mrm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5554Mrm implements 4G6 {
    public iMJ A00;
    public volatile MZM A04;
    public volatile Pattern A06;
    public volatile boolean A07;
    public final Context A01 = 0ZN.A00();
    public final 0V3 A02 = C6566NMo.A06(56);
    public final Handler A03 = 001.A07();
    public volatile Integer A05 = 0Rv.A00;
    public volatile int A08 = -1;

    public C5554Mrm() {
        4NT r0 = 4NS.A0N();
        MZM mzm = new MZM();
        mzm.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = mzm;
    }

    public static final void A00(MZM mzm, C5554Mrm c5554Mrm) {
        c5554Mrm.A04 = mzm;
        FbUserSession fbUserSessionA00 = 19p.A00((5Xr) c5554Mrm.A02.getValue());
        iMJ imj = c5554Mrm.A00;
        if (imj != null) {
            LithoView lithoView = imj.A04;
            if (lithoView.A01 != null) {
                MWF mwf = imj.A00;
                csz.A0n(fbUserSessionA00);
                csz.A0f(mwf);
                C2746Lhu c2746Lhu = new C2746Lhu();
                c2746Lhu.A00 = fbUserSessionA00;
                c2746Lhu.A01 = mzm;
                c2746Lhu.A02 = mwf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A12(c2746Lhu);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final void A01(17O r6) throws 0Up {
        if (this.A07 && iNX.A00(this.A06, r6.getMarkerId())) {
            int iIntValue = this.A05.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                int i = r6.getMarkerId() == 10236297 ? 3000 : 2000;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                short s = ((QuickEventImpl) r6).A0K;
                if (s != 4 && s != 3 && r6.BYY() < i) {
                    return;
                }
            }
            if (!this.A04.A00.containsKey(Integer.valueOf(((QuickEventImpl) r6).A04)) && this.A08 > 0) {
                this.A03.postDelayed(new RunnableC6298N9z(this, r6), HqB.A01(this.A08));
            }
            A00(this.A04.A01(r6, false), this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void Enu(17O r1) throws 0Up {
        A01(r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void Eny(17O r1, int i, long j) throws 0Up {
        A01(r1);
    }

    public void FjY(Integer num) {
        this.A05 = num;
    }

    public void Flj(Pattern pattern) {
        this.A06 = pattern;
    }

    public void G2l(int i) {
        this.A08 = i;
    }

    public void onMarkerDrop(17O r3) {
        if (this.A07 && iNX.A00(this.A06, r3.getMarkerId())) {
            A00(this.A04.A01(r3, true), this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onMarkerRestart(17O r1) throws 0Up {
        A01(r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onMarkerStart(17O r1) throws 0Up {
        A01(r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onMarkerStop(17O r1) throws 0Up {
        A01(r1);
    }

    public void setEnabled(boolean z) {
        this.A07 = z;
        if (!z) {
            iMJ imj = this.A00;
            if (imj != null) {
                ((Handler) 19I.A0F(imj.A01)).post(new N83(imj));
                return;
            }
            return;
        }
        Context context = this.A01;
        MWF mwf = new MWF(this);
        iMJ imj2 = new iMJ();
        imj2.A00 = mwf;
        imj2.A05 = C6566NMo.A06(55);
        imj2.A02 = 1EB.A00(context, 196612);
        imj2.A01 = 19h.A00(16394);
        imj2.A03 = AbstractC1600L6t.A0P();
        imj2.A04 = Fv5.A0G(context);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MZM mzm = this.A04;
        csz.A0n(mzm);
        ((Handler) 19I.A0F(imj2.A01)).post(new NB2(19p.A00((5Xr) imj2.A05.getValue()), mzm, imj2));
        this.A00 = imj2;
    }
}
