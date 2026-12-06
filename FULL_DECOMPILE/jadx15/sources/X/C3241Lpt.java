package X;

import android.os.SystemClock;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3241Lpt extends 1NX {
    public String A00;
    public Function0 A01;

    public static final 2JV A03(1PX r34, String str) {
        1Rt r25 = 5H5.A06(r34, 2H1.A09(2QL.A0C(AbstractC1600L6t.A0S(), 1S9.A06(9221401712017801216L)), 2J6.A0R()));
        ArrayList arrayListA0z = 001.A0z();
        if (str != null && str.length() != 0) {
            MGV mgv = MGV.A0l;
            arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        0OC r5 = new 0OC(new 0qG() { // from class: X.Mrg
            public final long now() {
                return SystemClock.uptimeMillis();
            }
        });
        r25.A09(-1971679990, 0);
        try {
            Fvk fvk = new Fvk(131);
            Object[] objArr = 1OA.A00;
            2Vu r10 = ANR.A0U(r25, fvk, objArr);
            r25.A09(-1971679989, 0);
            2Vu r11 = ANR.A0U(r25, new Fvk(133), objArr);
            r25.A09(-1971679988, 0);
            float fA01 = Fv8.A01(r25, FwJ.A00(r25, 18), new Object[0]);
            r25.A09(-1971679987, 0);
            2np r9 = Fv3.A0Q(r25, new Fvk(132));
            r25.A09(-1971679986, 0);
            2np r8 = Fv3.A0Q(r25, new Fvk(130));
            r25.A09(-1971679985, 0);
            Float fValueOf = Float.valueOf(fA01);
            1PX r6 = Fv4.A0K(r25, fValueOf);
            r25.A09(-1971679984, 0);
            1PX r7 = Fv4.A0K(r25, fValueOf);
            r25.A09(-1971679983, 0);
            2np r16 = Fv3.A0Q(r25, new C6537NLl(r5, r6, r7, r8, r9, r10, r11, this, fA01, 1));
            r25.A09(-1971679982, 0);
            2Vw.A00(r25, new Vby(6, this, r16, r11, r8, r5, r7, r6, r9, r10), new Object[]{this.A00});
            return new C3248Lq0(MEJ.Default, new Fxj(15, r25, r7, r11, r6, this, r10));
        } finally {
            r25.A07();
        }
    }
}
