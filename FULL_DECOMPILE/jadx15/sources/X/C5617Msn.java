package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;

/* JADX INFO: renamed from: X.Msn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5617Msn implements 78l {
    public static final C5617Msn A00 = new C5617Msn();

    public Integer AB4(5aM r2) {
        return null;
    }

    public C1661L9c ASN(5LO r4) {
        1js r0;
        float f;
        int iA03 = 4HW.A03(r4);
        if (iA03 != 15) {
            f = 0.0f;
            if (iA03 == 16) {
                r0 = 1js.A2W;
            } else if (iA03 == 19) {
                r0 = 1js.A2c;
                f = 1.0f;
            } else {
                if (iA03 != 20) {
                    return null;
                }
                r0 = 1js.A2d;
            }
        } else {
            r0 = 1js.A2V;
            f = 2.0f;
        }
        return new C1661L9c(r0, f);
    }

    public ColorData AYV(1js r4) {
        int i;
        int i2;
        DspSpectrumRef dspSpectrumRef;
        int i3;
        switch (7Br.A07(r4, 0)) {
            case 15:
            case 203:
            case 294:
                dspSpectrumRef = null;
                i3 = -16751392;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 205:
                dspSpectrumRef = null;
                i3 = -1697477;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 206:
            case 208:
            case 210:
            case 212:
            case 253:
            case 257:
                dspSpectrumRef = null;
                i3 = -1;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 213:
                return new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, 0, 0);
            case 214:
            case 215:
            case 251:
            case 255:
                i = -14931149;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 219:
                return 7Br.A0M(-15787746, -1);
            case 244:
            case 245:
                i = -2169879;
                i2 = -12166551;
                return 7Br.A0M(i, i2);
            case 249:
                dspSpectrumRef = null;
                i3 = 1795162112;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 261:
                i = -12166551;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 276:
                i = -1;
                i2 = -14931149;
                return 7Br.A0M(i, i2);
            case 301:
                dspSpectrumRef = null;
                i3 = -8022620;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            default:
                return null;
        }
    }

    public Integer Aan(4MH r5) {
        int iA03 = 4HW.A03(r5);
        if (iA03 == 6 || iA03 == 8 || iA03 == 9) {
            return 100;
        }
        return iA03 != 92 ? null : 12;
    }

    public 4MG CYi() {
        return 4MG.A04;
    }

    public C2499LdA Fql(5eT r2) {
        return null;
    }

    public Float FuU(5vf r3) {
        float f;
        int iA03 = 4HW.A03(r3);
        if (iA03 == 38) {
            f = 48.0f;
        } else if (iA03 == 40) {
            f = 40.0f;
        } else {
            if (iA03 != 42) {
                return null;
            }
            f = 36.0f;
        }
        return Float.valueOf(f);
    }

    public Float FvD(69D r2) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[PHI: r4
      0x0082: PHI (r4v2 float) = (r4v1 float), (r4v3 float), (r4v4 float) binds: [B:28:0x0066, B:35:0x0080, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    public 2RE G1I(5Hc r11) {
        6Wh r7;
        float fFloatValue;
        Integer num;
        float f;
        2RC r0;
        float f2;
        int iA03 = 4HW.A03(r11);
        switch (iA03) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 21:
                r7 = 6Wh.A0B;
                break;
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 22:
            case 23:
            case 25:
                r7 = 6Wh.A0A;
                break;
            case 11:
            case 20:
            case 24:
            default:
                r7 = null;
                break;
        }
        if (r7 == null) {
            throw 001.A0Q("Required value was null.");
        }
        Float fValueOf = Float.valueOf(32.0f);
        Float fValueOf2 = Float.valueOf(24.0f);
        Float fValueOf3 = Float.valueOf(16.0f);
        Float fValueOf4 = Float.valueOf(12.0f);
        Float fValueOf5 = Float.valueOf(14.0f);
        switch (iA03) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 19:
                fValueOf4 = fValueOf3;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                fValueOf4 = fValueOf5;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case 11:
            case 20:
            case 24:
            default:
                throw 001.A0Q("Required value was null.");
            case 12:
            case 13:
                fValueOf4 = fValueOf;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case 14:
                f2 = 28.0f;
                fValueOf3 = Float.valueOf(f2);
                fValueOf4 = fValueOf3;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case 15:
            case 16:
            case 17:
                fValueOf4 = fValueOf2;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case 18:
                f2 = 22.0f;
                fValueOf3 = Float.valueOf(f2);
                fValueOf4 = fValueOf3;
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
            case 21:
            case 22:
            case 23:
            case 25:
                fFloatValue = fValueOf4.floatValue();
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 21:
                        num = 0Rv.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 18:
                    case 19:
                    case 22:
                    case 23:
                    case 25:
                        num = 0Rv.A0N;
                        break;
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        num = 0Rv.A0C;
                        break;
                }
                f = 40.0f;
                switch (iA03) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 19:
                        r0 = 7Br.A0N(24.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        r0 = 7Br.A0N(20.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 11:
                    case 20:
                    case 24:
                    default:
                        throw 001.A0Q("Required value was null.");
                    case 12:
                    case 13:
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 14:
                        f = 36.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 15:
                    case 16:
                    case 17:
                        r0 = 7Br.A0N(32.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 18:
                        f = 28.0f;
                        r0 = 7Br.A0N(f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                    case 21:
                    case 22:
                    case 23:
                    case 25:
                        r0 = 7Br.A0N(16.0f);
                        return 7Bs.A0H(r0, num, r7, fFloatValue);
                }
        }
    }
}
