package X;

import android.content.Context;

/* JADX INFO: renamed from: X.MkH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5237MkH {
    public static final 5eT A0C = 5eT.A02;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public 1js A05;
    public 5eT A06;
    public MDE A07;
    public Integer A08;
    public Integer A09;
    public boolean A0A;
    public boolean A0B;

    public static final float A00(5eT r1, 1PS r2) {
        csz.A0n(r2);
        csz.A0o(r1);
        return 4MF.A01(r2).A0B(r1).A00;
    }

    public static final MDE A01(float f) {
        if (f < 0.2f) {
            return MDE.LARGE;
        }
        return f <= 0.4f ? MDE.MEDIUM : MDE.SMALL;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final float A02(1PS r8) throws 0Up {
        MDE mdeA01;
        csz.A0q(r8, 0);
        int iIntValue = this.A09.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 0 || iIntValue == 2) {
                return 1.0f;
            }
            throw 18k.A1A();
        }
        if (this.A0B) {
            mdeA01 = this.A07;
        } else {
            SlB slB = (SlB) 19I.A0F(new C5036Mfn(r8).A01);
            if (slB == null) {
                return 1.0f;
            }
            Context context = r8.A0B;
            mdeA01 = A01(Math.max(0AL.A00(context, 0.0f) / slB.A06(), 0AL.A00(context, 0.0f) / slB.A05()));
        }
        int iOrdinal = mdeA01.ordinal();
        if (iOrdinal == 2) {
            return 1.05f;
        }
        if (iOrdinal == 1) {
            return 1.03f;
        }
        if (iOrdinal == 0) {
            return 1.01f;
        }
        throw 18k.A1A();
    }

    public final C1720LBm A03(1PS r4) {
        csz.A0n(r4);
        if (AbstractC4865Mcw.A01(this.A09)) {
            return new C1720LBm(0AL.A00(r4.A0B, this.A02), 2);
        }
        return null;
    }
}
