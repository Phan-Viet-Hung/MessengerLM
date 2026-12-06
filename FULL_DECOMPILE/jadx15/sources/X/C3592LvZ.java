package X;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LvZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3592LvZ extends 1NX {
    public static final long A06 = 2J6.A0J();
    public MQL A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public static final Gad A03(65P r9, 7HS r10, String str, boolean z) {
        int iA06 = AbstractC5346Mmq.A06(r9, z ? MGY.A1b : MGY.A1c, null);
        20X r1 = 1Rt.A02;
        Float fA0i = ANR.A0i();
        return new Gad(2Jv.A07(Fv4.A0S(2QL.A0Q(r1, (1S9) null, fA0i, fA0i, (Float) null), 2J6.A0K()), str), r10, (Integer) null, Integer.valueOf(iA06), str, (Function1) null, 12, 1, true);
    }

    public static final void A04(1PS r2, String str) {
        Object systemService = r2.A0B.getSystemService("accessibility");
        csz.A0t(systemService, 18j.A00(198));
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (4nZ.A03(accessibilityManager, true)) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public 1Jx render(2Gk r35) {
        long j;
        1S9 r13;
        1Rt r12;
        ArrayList arrayListA0z;
        7HS r11;
        int i;
        Gad gadA03;
        7HS r14;
        int i2;
        7HS r15;
        int i3;
        2JS r3 = Fv3.A0r(r35, 0);
        20X r4 = 1Rt.A02;
        1Rt r23 = 2QL.A0R(r4, r3);
        ArrayList arrayListA0z2 = 001.A0z();
        if (this.A04) {
            boolean z = this.A05;
            j = A06;
            r13 = null;
            r12 = 20Y.A0T(2H1.A0M(r4, 1S9.A06(j)), new L7L(14, this, r35, z));
            arrayListA0z = 001.A0z();
            if (z) {
                r15 = 7HS.A0G;
                i3 = 2132029904;
            } else {
                r15 = 7HS.A0F;
                i3 = 2132029903;
            }
            gadA03 = A03(r35, r15, 2ZT.A0I(r35, i3), true);
        } else {
            boolean z2 = this.A02;
            boolean z3 = this.A01;
            j = A06;
            r13 = null;
            r12 = 20Y.A0T(2H1.A0M(r4, 1S9.A06(j)), new NOO(r35, this, 5, z3, z2));
            arrayListA0z = 001.A0z();
            if (z2) {
                r11 = 7HS.A09;
                i = 2132029959;
            } else {
                r11 = 7HS.A0A;
                i = 2132029917;
            }
            gadA03 = A03(r35, r11, 2ZT.A0I(r35, i), z3);
        }
        arrayListA0z.add(gadA03);
        1S9 r20 = r13;
        arrayListA0z2.add(new 2JV(r12, r13, r13, r13, r13, r13, r13, r13, r20, arrayListA0z, false));
        boolean z4 = this.A03;
        boolean z5 = this.A01;
        1Rt r16 = 20Y.A0T(r4, new NOO(r35, this, 6, z5, z4));
        ArrayList arrayListA0z3 = 001.A0z();
        if (z4) {
            r14 = 7HS.A27;
            i2 = 2132029958;
        } else {
            r14 = 7HS.A26;
            i2 = 2132029916;
        }
        arrayListA0z3.add(A03(r35, r14, 2ZT.A0I(r35, i2), z5));
        1S9 r17 = r13;
        1S9 r18 = r13;
        1S9 r19 = r13;
        1S9 r110 = r13;
        1S9 r111 = r13;
        1S9 r112 = r13;
        1Rt r113 = C6609NOg.A00(2H1.A0y(r4, r13, r13, r13, AbstractC1601L6u.A0i(new 2JV(r16, r13, r17, r18, r19, r110, r111, r112, r20, arrayListA0z3, false), arrayListA0z2, j), r13, r17, r18, r19, r110), this, 60);
        ArrayList arrayListA0z4 = 001.A0z();
        arrayListA0z4.add(A03(r35, 7HS.A0i, 2ZT.A0I(r35, 2132029957), true));
        arrayListA0z2.add(new 2JV(r113, r13, r17, r18, r19, r110, r111, r112, r20, arrayListA0z4, false));
        return new 2JV(r23, r13, r13, r13, r13, r3, r13, r13, r13, arrayListA0z2, false);
    }
}
