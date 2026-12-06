package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mjz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5220Mjz {
    public int A00;

    public static final GK1 A00(TUi tUi, 1PS r4, 5nA r5) {
        1Rt r0;
        FbUserSession fbUserSessionA08 = 392.A08(r4.A0B, 18m.A0F());
        20X r1 = 1Rt.A02;
        if (tUi != null) {
            r0 = 2QR.A04(r1, C6611NOi.A03(r5, 141));
        } else {
            tUi = null;
            r0 = 2QR.A04(r1, C6611NOi.A03(r5, 142));
        }
        GK1 gk1 = new GK1();
        gk1.A00 = fbUserSessionA08;
        gk1.A01 = tUi;
        gk1.A02 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gk1;
    }

    public static final C3361Lrp A01(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, 1PS r4, MigColorScheme migColorScheme, eUU euu) {
        csz.A0o(migColorScheme);
        FbUserSession fbUserSessionA08 = 392.A08(r4.A0B, 18m.A0F());
        C3361Lrp c3361Lrp = new C3361Lrp();
        c3361Lrp.A02 = fbUserSessionA08;
        c3361Lrp.A03 = migColorScheme;
        c3361Lrp.A04 = euu;
        c3361Lrp.A00 = onClickListener;
        c3361Lrp.A01 = onClickListener2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3361Lrp;
    }

    public final C3769LyS A02(FbUserSession fbUserSession, TUi tUi, TUi tUi2, 1PS r8, InterfaceC6743NTl interfaceC6743NTl, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        csz.A0q(fbUserSession, 0);
        csz.A0d(interfaceC6743NTl);
        if (z6) {
            this.A00++;
        }
        C2578LfB c2578LfBA06 = C3769LyS.A06(r8);
        C3769LyS c3769LyS = c2578LfBA06.A01;
        c3769LyS.A01 = fbUserSession;
        c2578LfBA06.A02.set(0);
        c3769LyS.A04 = interfaceC6743NTl;
        c2578LfBA06.A1p(0SF.A0V("ArcadeNavBar_", this.A00));
        C3769LyS c3769LyS2 = c2578LfBA06.A01;
        c3769LyS2.A0A = z;
        BitSet bitSet = c2578LfBA06.A02;
        bitSet.set(1);
        c3769LyS2.A0B = z2;
        bitSet.set(2);
        c3769LyS2.A0D = z3;
        bitSet.set(4);
        c3769LyS2.A02 = tUi;
        c3769LyS2.A03 = tUi2;
        c3769LyS2.A00 = i;
        c3769LyS2.A0C = z4;
        bitSet.set(3);
        c3769LyS2.A09 = z5;
        c3769LyS2.A08 = z7;
        c3769LyS2.A07 = list;
        3DF.A05(bitSet, c2578LfBA06.A03, 5);
        c2578LfBA06.A0B();
        C3769LyS c3769LyS3 = c2578LfBA06.A01;
        csz.A0a(c3769LyS3);
        return c3769LyS3;
    }
}
