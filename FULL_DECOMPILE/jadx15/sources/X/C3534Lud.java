package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.Lud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3534Lud extends 1NX {
    public final int A00;
    public final 1Rt A01;
    public final 1S9 A02;
    public final C4744Maw A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;

    public C3534Lud(1Rt r4, 1S9 r5, C4744Maw c4744Maw, Integer num, Integer num2, int i) {
        this.A04 = num;
        this.A00 = i;
        this.A06 = "";
        this.A02 = r5;
        this.A01 = r4;
        this.A03 = c4744Maw;
        this.A05 = num2;
        if (18r.A0L(new Object[]{null, c4744Maw}).size() != 1) {
            throw 001.A0O("Supply exactly one of drawableRes or xmdsIcon");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r8) throws 0Up {
        int i;
        csz.A0q(r8, 0);
        C4744Maw c4744Maw = this.A03;
        if (c4744Maw == null) {
            throw 001.A0P();
        }
        int iA09 = AbstractC1600L6t.A09(this.A05);
        if (iA09 == 0) {
            i = c4744Maw.A01;
        } else {
            if (iA09 != 1) {
                throw 18k.A1A();
            }
            i = c4744Maw.A00;
        }
        int iA00 = 4HW.A00(i);
        r8.A09(162669875, 0);
        try {
            int iA04 = 4HW.A04(this.A04, AbstractC4939Me9.A00(r8, MGS.A0F));
            1S9 r0 = this.A02;
            long jA04 = r0 != null ? r0.A00 : Fv3.A04(this.A00);
            r8.A09(162669876, 0);
            Drawable drawableA06 = Fv6.A06(r8, new HiS(r8, iA00, iA04, 8), new Object[]{Integer.valueOf(iA00), Integer.valueOf(iA04)});
            csz.A0p(drawableA06);
            return 2ZU.A01(drawableA06, 2Jv.A07(Fv4.A0S(1Rt.A02, jA04), this.A06).A00(this.A01));
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }

    public C3534Lud() {
        this(1Rt.A02, null, null, null, 0Rv.A00, 24);
    }
}
