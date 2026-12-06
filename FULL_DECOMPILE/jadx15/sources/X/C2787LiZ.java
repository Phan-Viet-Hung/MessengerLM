package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2787LiZ extends 1NX {
    public int A00;
    public int A01;
    public long A02;

    public 1Jx render(2Gk r27) {
        int i;
        csz.A0q(r27, 0);
        int i2 = this.A01;
        String strA00 = 000.A00(3);
        if (i2 <= 0) {
            throw 001.A0O(strA00);
        }
        long j = this.A02;
        if (j < 0) {
            throw 001.A0O(strA00);
        }
        Object objA0y = AbstractC1601L6u.A0y(r27, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r27.A08(-472426305);
        try {
            int iA00 = InterfaceC6749NTt.A00(r27, MCS.ACCENT, interfaceC6749NTt);
            r27.A08(-472426304);
            int iA01 = InterfaceC6749NTt.A00(r27, MCS.DIVIDER, interfaceC6749NTt);
            int i3 = this.A00;
            if (i3 < 0) {
                i = 0;
            } else {
                i = i3;
                if (i3 > i2) {
                    i = i2;
                }
            }
            float f = i / i2;
            r27.A09(-472426303, 0);
            1PX r5 = Fv7.A0Q(r27, f);
            r27.A09(-472426302, 0);
            2Vw.A00(r27, new NMG(r5, this, f, 8), new Object[]{Integer.valueOf(i3), Integer.valueOf(i2), Long.valueOf(j)});
            r27.A07();
            boolean z = 18l.A09(r27.A0D.A0B).getLayoutDirection() == 1;
            20X r4 = 1Rt.A02;
            long jA07 = 2J6.A07();
            1Rt r16 = 20Y.A0G(2H1.A09(r4, jA07), iA01);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2IP(5H5.A03(r5, 20Y.A0F(20Y.A0G(2H1.A09(r4, jA07), iA00), z ? 100.0f : 0.0f, 50.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
