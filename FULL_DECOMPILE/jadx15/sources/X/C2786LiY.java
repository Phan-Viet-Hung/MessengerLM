package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.LiY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2786LiY extends 1NX {
    public int A00;
    public 1Rt A01;
    public MCS A02;

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        Object objA0y = AbstractC1601L6u.A0y(r5, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r5.A08(-664516749);
        try {
            int iA00 = InterfaceC6749NTt.A00(r5, this.A02, interfaceC6749NTt);
            r5.A09(-664516748, 0);
            Drawable drawableA06 = Fv6.A06(r5, new NMI(iA00, 17, r5, this), new Object[]{Integer.valueOf(this.A00), Integer.valueOf(iA00)});
            csz.A0p(drawableA06);
            return 2ZU.A01(drawableA06, this.A01);
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
