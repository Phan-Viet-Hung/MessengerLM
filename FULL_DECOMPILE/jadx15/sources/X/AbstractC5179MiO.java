package X;

/* JADX INFO: renamed from: X.MiO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5179MiO {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A00(EnumC4090MBk enumC4090MBk) throws 0Up {
        int iA07 = 7Br.A07(enumC4090MBk, 0);
        if (iA07 == 0) {
            return MEL.BODY1;
        }
        if (iA07 == 1) {
            return MEL.BODY2;
        }
        if (iA07 == 2) {
            return MEL.BODY3;
        }
        if (iA07 == 3) {
            return MEL.BODY4;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A01(EnumC4090MBk enumC4090MBk) throws 0Up {
        int iA07 = 7Br.A07(enumC4090MBk, 0);
        if (iA07 == 0) {
            return MEL.BODY1_LINK;
        }
        if (iA07 == 1) {
            return MEL.BODY2_LINK;
        }
        if (iA07 == 2) {
            return MEL.BODY3_LINK;
        }
        if (iA07 == 3) {
            return MEL.BODY4_LINK;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A02(EnumC4090MBk enumC4090MBk, Integer num) throws 0Up {
        boolean zA1Q = 18m.A1Q(enumC4090MBk, num);
        int iOrdinal = enumC4090MBk.ordinal();
        if (iOrdinal == 0) {
            return MEL.HEADLINE1;
        }
        if (iOrdinal == zA1Q) {
            return MEL.HEADLINE2;
        }
        if (iOrdinal == 2) {
            int iIntValue = num.intValue();
            if (iIntValue == zA1Q) {
                return MEL.HEADLINE3_EMPHASIZED;
            }
            if (iIntValue == 2) {
                return MEL.HEADLINE3_DEEMPHASIZED;
            }
            if (iIntValue == 0) {
                return MEL.HEADLINE3;
            }
            throw 18k.A1A();
        }
        if (iOrdinal != 3) {
            throw 18k.A1A();
        }
        int iIntValue2 = num.intValue();
        if (iIntValue2 == zA1Q) {
            return MEL.HEADLINE4_EMPHASIZED;
        }
        if (iIntValue2 == 2) {
            return MEL.HEADLINE4_DEEMPHASIZED;
        }
        if (iIntValue2 == 0) {
            return MEL.HEADLINE4;
        }
        throw 18k.A1A();
    }
}
