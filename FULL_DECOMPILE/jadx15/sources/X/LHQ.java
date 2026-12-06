package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHQ extends AbstractC3495Ltz {
    public final NQN A00;
    public final Integer A01;

    public LHQ(NQN nqn, Integer num) {
        super("FDSExpressiveIconAsset");
        this.A00 = nqn;
        this.A01 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final int A03(NQN nqn, Integer num) throws 0Up {
        boolean zA1S = 18m.A1S(nqn, num);
        if (nqn instanceof MI1) {
            int iOrdinal = ((MI1) nqn).ordinal();
            if (iOrdinal == 0) {
                switch (num.intValue()) {
                    case 0:
                        return 2132476151;
                    case TonePalette.NEUTRAL /* 1 */:
                        return 2132476152;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        return 2132476153;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return 2132476154;
                    default:
                        throw 18k.A1A();
                }
            }
            if (iOrdinal != zA1S) {
                throw 18k.A1A();
            }
            switch (num.intValue()) {
                case 0:
                    return 2132476146;
                case TonePalette.NEUTRAL /* 1 */:
                    return 2132476147;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return 2132476148;
                case 3:
                    return 2132476149;
                case 4:
                case 5:
                    return 2132476150;
                case 6:
                    return 2132476145;
                default:
                    throw 18k.A1A();
            }
        }
        if (!(nqn instanceof adz)) {
            throw 18k.A1A();
        }
        adz adzVar = (adz) nqn;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return adzVar.ordinal() == 2 ? 2132476138 : 0;
        }
        if (iIntValue == zA1S) {
            int iOrdinal2 = adzVar.ordinal();
            if (iOrdinal2 != 2) {
                return iOrdinal2 == 3 ? 2132476115 : 0;
            }
            return 2132476139;
        }
        if (iIntValue == 2) {
            switch (adzVar.ordinal()) {
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return 2132476140;
                case 3:
                default:
                    return 0;
                case 4:
                    return 2132476128;
                case 5:
                    return 2132476113;
                case 6:
                    return 2132476124;
                case 7:
                    return 2132476136;
                case 8:
                    return 2132476111;
                case 9:
                    return 2132476114;
                case 10:
                    return 2132476118;
                case 11:
                    return 2132476116;
                case 12:
                    return 2132476117;
                case 13:
                    return 2132476119;
                case 14:
                    return 2132476121;
                case 15:
                    return 2132476122;
                case 16:
                    return 2132476125;
                case 17:
                    return 2132476127;
                case 18:
                    return 2132476130;
                case 19:
                    return 2132476131;
                case 20:
                    return 2132476133;
                case 21:
                    return 2132476134;
                case 22:
                    return 2132476135;
                case 23:
                    return 2132476142;
                case 24:
                    return 2132476143;
                case 25:
                    return 2132476132;
                case 26:
                    return 2132476126;
                case 27:
                    return 2132476129;
                case 28:
                    return 2132476123;
                case 29:
                    return 2132476120;
            }
        }
        if (iIntValue == 3) {
            switch (adzVar.ordinal()) {
                case 0:
                    return 2132476137;
                case TonePalette.NEUTRAL /* 1 */:
                    return 2132738065;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                case 10:
                default:
                    return 0;
                case 4:
                    return 2132476128;
                case 5:
                    return 2132476113;
                case 6:
                    return 2132476124;
                case 7:
                    return 2132476136;
                case 8:
                    return 2132476111;
                case 9:
                    return 2132476114;
                case 11:
                    return 2132476116;
                case 12:
                    return 2132476117;
                case 13:
                    return 2132476119;
                case 14:
                    return 2132476121;
                case 15:
                    return 2132476122;
                case 16:
                    return 2132476125;
                case 17:
                    return 2132476127;
                case 18:
                    return 2132476130;
                case 19:
                    return 2132476131;
                case 20:
                    return 2132476133;
                case 21:
                    return 2132476134;
                case 22:
                    return 2132476135;
                case 23:
                    return 2132476142;
                case 24:
                    return 2132476143;
                case 25:
                    return 2132476132;
                case 26:
                    return 2132476126;
                case 27:
                    return 2132476129;
                case 28:
                    return 2132476123;
                case 29:
                    return 2132476120;
            }
        }
        if (iIntValue != 4) {
            return 0;
        }
        switch (adzVar.ordinal()) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 2132476141;
            case 3:
            case 10:
            default:
                return 0;
            case 4:
                return 2132476128;
            case 5:
                return 2132476113;
            case 6:
                return 2132476124;
            case 7:
                return 2132476136;
            case 8:
                return 2132476111;
            case 9:
                return 2132476114;
            case 11:
                return 2132476116;
            case 12:
                return 2132476117;
            case 13:
                return 2132476119;
            case 14:
                return 2132476121;
            case 15:
                return 2132476122;
            case 16:
                return 2132476125;
            case 17:
                return 2132476127;
            case 18:
                return 2132476130;
            case 19:
                return 2132476131;
            case 20:
                return 2132476133;
            case 21:
                return 2132476134;
            case 22:
                return 2132476135;
            case 23:
                return 2132476142;
            case 24:
                return 2132476143;
            case 25:
                return 2132476132;
            case 26:
                return 2132476126;
            case 27:
                return 2132476129;
            case 28:
                return 2132476123;
            case 29:
                return 2132476120;
        }
    }

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r5, MM5 mm5) {
        int i;
        csz.A0n(r5);
        NQN nqn = this.A00;
        Integer num = this.A01;
        Drawable drawableA0F = 2ZT.A0F(r5, A03(nqn, num));
        20X r2 = 1Rt.A02;
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                i = 20;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 24;
                break;
            case 3:
                i = 32;
                break;
            case 4:
                i = 40;
                break;
            case 5:
                i = 60;
                break;
            case 6:
                i = 96;
                break;
            default:
                i = 16;
                break;
        }
        return Fv7.A0e(drawableA0F, Fv7.A0X(r2, i));
    }
}
