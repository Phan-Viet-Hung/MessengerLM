package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lsm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3420Lsm extends 1NX {
    public static final CallerContext A08 = CallerContext.A0A("NameBadge");
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public 1Jx A05;
    public 1Rt A06;
    public String A07;

    public 1Jx render(2Gk r34) {
        2Km r0;
        1Rt r1;
        1Rt r2;
        csz.A0q(r34, 0);
        int i = this.A03;
        2J8 r3 = i != 2 ? 2J8.A04 : 2J8.A08;
        Drawable drawable = this.A04;
        if (drawable != null) {
            int iOrdinal = r3.ordinal();
            if (iOrdinal != 4) {
                r2 = 1Rt.A02;
                r1 = r2;
                if (iOrdinal == 5) {
                    r2 = 2H1.A0O(r2, ANT.A0U(this.A02));
                }
            } else {
                r1 = 1Rt.A02;
                r2 = 2H1.A0T(r1, ANT.A0U(this.A02));
            }
            1Rt r10 = 2Jv.A07(r2, this.A07);
            float f = this.A01;
            if (f != -1.0f) {
                r10 = r10.A00(Fv5.A0P(r1, f));
            }
            float f2 = this.A00;
            if (f2 != -1.0f) {
                r10 = r10.A00(Fv6.A0J(r1, f2));
            }
            r0 = new 2Km(drawable, ImageView.ScaleType.FIT_CENTER, r10, true);
        } else {
            r0 = null;
        }
        boolean z = i == 2;
        20X r5 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        1Rt r22 = 2QL.A0Q(r5, (1S9) null, (Float) null, fA0d, (Float) null).A00(this.A06);
        1Jx r4 = this.A05;
        2JV r12 = r4 != null ? new 2JV(2QL.A0Q(r5, (1S9) null, (Float) null, fA0d, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false) : null;
        2JS r26 = 2JS.A07;
        2JS r27 = 2JS.A04;
        2JR r28 = 2JR.A03;
        ArrayList arrayListA0v = ANS.A0v(r0);
        if (r12 != null) {
            arrayListA0v.add(r12);
        }
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, r26, r27, r28, (5tT) null, (String) null, arrayListA0v, z);
    }
}
