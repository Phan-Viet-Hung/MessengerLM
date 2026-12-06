package X;

import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: renamed from: X.Lun, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3544Lun extends 1NX {
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public Drawable A00;
    public 1Jx A01;
    public 2lj A02;
    public C4640MXo A03;
    public String A04;
    public List A05;
    public List A06;

    static {
        2QH r2 = 2QH.A06;
        A08 = r2.A00();
        2QH r1 = 2QH.A04;
        A07 = r1.A00();
        A0A = r1.A00();
        A09 = r2.A00();
    }

    public static final 2ZY A03(65P r3, List list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new 2ZY(2H1.A0h(1Rt.A02, Fv7.A0x(i), Fv7.A0x(i2)), list, r3.BMg().A0E.A03(ANR.A01(2QH.A04)));
    }

    public 1Jx render(2Gk r6) {
        csz.A0n(r6);
        Drawable drawableA01 = this.A00;
        if (drawableA01 == null) {
            drawableA01 = 2QY.A01(0.0f, -1, 520093696, 520093696);
        }
        C1642L8j c1642L8j = new C1642L8j(r6.A0D, new C1640L8h());
        c1642L8j.A24(this.A01);
        C1640L8h c1640L8h = c1642L8j.A01;
        c1640L8h.A02 = drawableA01;
        c1640L8h.A09 = this.A02;
        c1640L8h.A07 = null;
        c1640L8h.A0C = this.A04;
        c1640L8h.A0B = this.A03;
        2ZY r0 = A03(r6, this.A05, A08, A07);
        if (r0 != null) {
            c1640L8h.A05 = r0.makeShallowCopy();
        }
        2ZY r1 = A03(r6, this.A06, A0A, A09);
        if (r1 != null) {
            c1640L8h.A06 = r1.makeShallowCopy();
        }
        return c1642L8j.A22();
    }
}
