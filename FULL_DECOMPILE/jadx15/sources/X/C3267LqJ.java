package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3267LqJ extends 1NX {
    public int A00;
    public emx A01;
    public static final long A04 = 2J6.A0G();
    public static final long A03 = 2J6.A08();
    public static final long A02 = 2J6.A0b(13.0f);

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        Drawable drawableA0C = AbstractC1601L6u.A0C(r20, 2132541472);
        C4850Mch c4850Mch = this.A01.A0O;
        AbstractC1602L6v.A1A(drawableA0C, 1k7.A02.A03(c4850Mch.A00));
        2JS r13 = 2JS.A04;
        1S9 r9 = 1S9.A06(A03);
        20X r8 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A0v(drawableA0C, Fv4.A0S(r8, A04), arrayListA0z);
        arrayListA0z.add(8hY.A0j(r20, 2ZT.A0I(r20, this.A00), C4850Mch.A00(c4850Mch, 1js.A2C), A02));
        return new 2JV(r8, r9, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
