package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5050Mg3 {
    public static final C5050Mg3 A00 = new C5050Mg3();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public final 1js A00(EnumC4150MDt enumC4150MDt, MCB mcb, boolean z) throws 0Up {
        1js r2;
        1js r1;
        csz.A0n(enumC4150MDt);
        csz.A0o(mcb);
        switch (mcb.ordinal()) {
            case 0:
            case 3:
            case 4:
            case 5:
                if (!z) {
                    return enumC4150MDt.disabledIconColor;
                }
                return enumC4150MDt.iconColor;
            case TonePalette.NEUTRAL /* 1 */:
                if (!z) {
                    return 1js.A0g;
                }
                r2 = 1js.A1f;
                r1 = 1js.A2A;
                switch (enumC4150MDt.ordinal()) {
                    case 0:
                    case 6:
                    case 7:
                        return r2;
                    case TonePalette.NEUTRAL /* 1 */:
                        return r1;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                        return enumC4150MDt.iconColor;
                    default:
                        throw 18k.A1A();
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!z) {
                    return 1js.A0h;
                }
                r2 = 1js.A1g;
                r1 = 1js.A2B;
                switch (enumC4150MDt.ordinal()) {
                    case 0:
                    case 6:
                    case 7:
                        return r2;
                    case TonePalette.NEUTRAL /* 1 */:
                        return r1;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                        return enumC4150MDt.iconColor;
                    default:
                        throw 18k.A1A();
                }
            default:
                throw 18k.A1A();
        }
    }
}
