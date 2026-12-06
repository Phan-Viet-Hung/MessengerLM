package X;

/* JADX INFO: renamed from: X.Mju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5216Mju {
    public static final C5216Mju A00 = new C5216Mju();

    public static final float A00(C4439MPo c4439MPo, MDL mdl, EnumC4154MDx enumC4154MDx, int i) {
        float f;
        csz.A0g(enumC4154MDx);
        float fA01 = A00.A01(c4439MPo, mdl, i);
        EnumC4133MDc enumC4133MDc = EnumC4133MDc.SIZE_96;
        float fA03 = (c4439MPo != null ? c4439MPo.A04 : 4MF.A02((1PS) null)).A03(i >= enumC4133MDc.sizeDip ? 5vf.A0F : 5vf.A0E);
        if ((mdl == null || enumC4154MDx == EnumC4154MDx.A03) && i < enumC4133MDc.sizeDip) {
            return i;
        }
        float f2 = i;
        if (i < enumC4133MDc.sizeDip) {
            f = 2.0f;
            fA01 += fA03;
        } else {
            f = 6.0f;
            if (mdl == null) {
                f = 2.0f;
            }
        }
        return f2 - (f * fA01);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    public final float A01(C4439MPo c4439MPo, MDL mdl, int i) {
        5vf r1;
        int iOrdinal;
        if (mdl == null || (iOrdinal = mdl.ordinal()) == -1 || iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 1) {
            if (i >= EnumC4133MDc.SIZE_96.sizeDip) {
                r1 = 5vf.A0F;
            } else {
                r1 = 5vf.A0E;
            }
        } else {
            if (iOrdinal != 3) {
                throw 18k.A1A();
            }
            if (i < EnumC4133MDc.SIZE_96.sizeDip) {
                r1 = 5vf.A0C;
            } else {
                r1 = 5vf.A0E;
            }
        }
        return (c4439MPo != null ? c4439MPo.A04 : 4MF.A02((1PS) null)).A03(r1);
    }
}
