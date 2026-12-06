package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: renamed from: X.LnI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3080LnI extends 1NX {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public 1Jx A05;
    public 1Jx A06;
    public 1Rt A07;

    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[PHI: r5
      0x0060: PHI (r5v2 boolean) = (r5v7 boolean), (r5v8 boolean) binds: [B:31:0x005e, B:29:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    public 1Jx render(2Gk r18) {
        2J8 r1;
        boolean z;
        boolean z2;
        2JS r10;
        2JS r11;
        2JR r12;
        20X r6;
        List listA10;
        2IP r5;
        1Rt r13;
        csz.A0n(r18);
        int i = this.A03;
        if (i == 1) {
            r1 = 2J8.A03;
        } else if (i != 2) {
            r1 = i != 3 ? 2J8.A04 : 2J8.A09;
        } else {
            r1 = 2J8.A08;
        }
        2Km r0 = null;
        1Jx r4 = i == 2 ? this.A06 : null;
        Drawable drawable = this.A04;
        if (drawable != null) {
            int iOrdinal = r1.ordinal();
            if (iOrdinal == 1) {
                r13 = 2H1.A0S(1Rt.A02, ANT.A0U(this.A02));
            } else if (iOrdinal == 3) {
                r13 = 2H1.A0R(1Rt.A02, ANT.A0U(this.A02));
            } else if (iOrdinal != 4) {
                r13 = 1Rt.A02;
                if (iOrdinal == 5) {
                    r13 = 2H1.A0O(r13, ANT.A0U(this.A02));
                }
            } else {
                r13 = 2H1.A0T(1Rt.A02, ANT.A0U(this.A02));
            }
            float f = this.A01;
            if (f != -1.0f) {
                r13 = Fv5.A0P(r13, f);
            }
            float f2 = this.A00;
            if (f2 != -1.0f) {
                r13 = Fv6.A0J(r13, f2);
            }
            r0 = new 2Km(drawable, ImageView.ScaleType.FIT_CENTER, r13, true);
        }
        if (i != 1 && i != 3) {
            z = false;
            if (i != 2) {
            }
            r10 = 2JS.A07;
            r11 = 2JS.A04;
            r12 = 2JR.A03;
            r6 = 1Rt.A02;
            1Rz r2 = AbstractC1601L6u.A0a(r4);
            r2.A00(r0);
            listA10 = Fv3.A10(this.A05, r2);
            if (z) {
                r5 = new 2IP(r6, (1S9) null, (1S9) null, r10, r11, r12, (5tT) null, (String) null, listA10, z2);
            } else {
                r5 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, r10, r11, r12, (5tT) null, (String) null, listA10, z2);
            }
            2Ib r3 = Fv4.A0Y(r5, r18.A0D);
            2Ii.A00(r3, this.A07);
            return r3.A23();
        }
        z = true;
        z2 = i == 3;
        r10 = 2JS.A07;
        r11 = 2JS.A04;
        r12 = 2JR.A03;
        r6 = 1Rt.A02;
        1Rz r7 = AbstractC1601L6u.A0a(r4);
        r7.A00(r0);
        listA10 = Fv3.A10(this.A05, r7);
        if (z) {
            r5 = new 2IP(r6, (1S9) null, (1S9) null, r10, r11, r12, (5tT) null, (String) null, listA10, z2);
        } else {
            r5 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, r10, r11, r12, (5tT) null, (String) null, listA10, z2);
        }
        2Ib r8 = Fv4.A0Y(r5, r18.A0D);
        2Ii.A00(r8, this.A07);
        return r8.A23();
    }
}
