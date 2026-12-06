package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: renamed from: X.MzS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6018MzS implements NTV {
    public static final C6018MzS A05 = new C6018MzS(0Rv.A00);
    public final C4986Mev A00;
    public final 0V3 A01;
    public final 0V3 A02;
    public final 0V3 A03;
    public final 0V3 A04;

    public C6018MzS(Integer num) {
        this.A00 = C4986Mev.A00;
        this.A02 = 0Uz.A01(L7G.A03(this, 126));
        this.A01 = 0Uz.A01(L7G.A03(this, 125));
        this.A03 = 0Uz.A01(L7G.A03(this, 127));
        this.A04 = 0Uz.A01(L7G.A03(this, 124));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:95:0x0210  */
    /* JADX WARN: Code duplicated, block: B:97:0x0218  */
    public static final int[] A00(boolean z) throws 0Up {
        int i;
        int i2;
        DspSpectrumRef dspSpectrumRef;
        int i3;
        int i4;
        int i5;
        ColorData colorDataA0M;
        int i6;
        MGS[] mgsArrValues = MGS.values();
        int length = mgsArrValues.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            switch (4HW.A03(mgsArrValues[i7])) {
                case 0:
                    i = 437542631;
                    i2 = 437542631;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    i = 436255814;
                    i2 = 436255814;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 452086602;
                    i2 = 452086602;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 3:
                    dspSpectrumRef = null;
                    i3 = 451945593;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 4:
                    i = 451701795;
                    i2 = 451701795;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 5:
                    i = 445393123;
                    i2 = 445393123;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 6:
                    i4 = -870112994;
                    i5 = -855704585;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 7:
                    i = -1725751010;
                    i2 = -1711342601;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 8:
                    i = 1294147870;
                    i2 = 1308556279;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 9:
                case 35:
                case 47:
                    i = -855704585;
                    i2 = -855704585;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 10:
                    i = -1711342601;
                    i2 = -1711342601;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 11:
                case 18:
                case 19:
                    i4 = -1;
                    i5 = -15659251;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 12:
                    i = -790034;
                    i2 = -15198701;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 13:
                case 95:
                case 102:
                    i = -1053207;
                    i2 = -13685462;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 14:
                    i4 = -1;
                    i5 = -12500930;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 15:
                case 22:
                case 98:
                case 99:
                    i = -790034;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 16:
                case 28:
                case 40:
                case 59:
                case 87:
                case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                case 101:
                    i = -14474978;
                    i2 = -790034;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 17:
                    i = -395276;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 20:
                    i = -1;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 21:
                    i = -395276;
                    i2 = -15198701;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 23:
                    i = -14474978;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 24:
                case 55:
                case 104:
                case 105:
                    i = -1;
                    i2 = -1;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 25:
                    i = -7587840;
                    i2 = -422567;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 26:
                case 89:
                    i = 437542631;
                    i2 = 856973031;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 27:
                    i4 = 1711276032;
                    i5 = -1728053248;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 29:
                case 41:
                    i = -870112994;
                    i2 = -856428050;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 30:
                case 42:
                case 103:
                    i4 = -1507647202;
                    i5 = -1493962258;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 31:
                case 43:
                case 61:
                    i = -2145181410;
                    i2 = -2131496466;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 32:
                case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                    i = 1294147870;
                    i2 = 1307832814;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 33:
                case 34:
                case 36:
                case 45:
                case 46:
                case 48:
                case 56:
                case 85:
                case 86:
                case 92:
                case 94:
                    i = -66569;
                    i2 = -66569;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 37:
                case 49:
                case 70:
                case 83:
                case 91:
                case 93:
                    i = -15442201;
                    i2 = -11367435;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 38:
                case 50:
                    dspSpectrumRef = null;
                    i3 = -898230;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 39:
                case 51:
                    i = -16729018;
                    i2 = -16729018;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 52:
                    i = -16746454;
                    i2 = -11089302;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 53:
                    i = -4456420;
                    i2 = -162178;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 54:
                    i4 = -16777216;
                    i5 = -1;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 57:
                    i = -10132641;
                    i2 = -10132641;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 58:
                    i = -2130706433;
                    i2 = -2144391894;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 60:
                case 107:
                    i = -1579550;
                    i2 = -12500930;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 62:
                    i4 = -2132746790;
                    i5 = 1307832814;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 63:
                    i = 437542631;
                    i2 = 641368063;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 64:
                    i = -15442201;
                    i2 = -14848769;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 65:
                    i = -1053207;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 66:
                    i = -14474978;
                    i2 = -855704585;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 67:
                    i4 = -15442201;
                    i5 = -14848769;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 68:
                    i = -15442201;
                    i2 = -790034;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 69:
                    i = -1053207;
                    i2 = -15659251;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 71:
                    i = -11089302;
                    i2 = -11089302;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 72:
                    i = -898230;
                    i2 = -162178;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 73:
                    i = -1283037;
                    i2 = -422567;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 74:
                    i = -7591709;
                    i2 = -4220936;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 75:
                    i4 = -1039239;
                    i5 = -33117;
                    colorDataA0M = 7Br.A0M(i4, i5);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 76:
                    i = -12124155;
                    i2 = -12124155;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 77:
                    i = -14938788;
                    i2 = -14938788;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 78:
                    dspSpectrumRef = null;
                    i3 = -16770218;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 79:
                    i = -14671325;
                    i2 = -14671325;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 80:
                    i = -13754875;
                    i2 = -13754875;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 81:
                    i = -16766455;
                    i2 = -16766455;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 82:
                    i = -12840192;
                    i2 = -12840192;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 84:
                    i = -15442201;
                    i2 = -15442201;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 88:
                    i = -66569;
                    i2 = -14474978;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 90:
                    i = 452918263;
                    i2 = 452918263;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 96:
                case 97:
                    i = -14474978;
                    i2 = -66569;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 106:
                    i = 436207616;
                    i2 = 234881023;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 108:
                    i = -8224644;
                    i2 = -8224644;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 109:
                    i = -2132746790;
                    i2 = -2143207362;
                    colorDataA0M = 7Br.A0M(i, i2);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 110:
                case 118:
                    dspSpectrumRef = null;
                    i3 = -15258568;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 111:
                case 119:
                    dspSpectrumRef = null;
                    i3 = -15522768;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 112:
                case 120:
                    dspSpectrumRef = null;
                    i3 = -16577776;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 113:
                case 121:
                    dspSpectrumRef = null;
                    i3 = -10236164;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 114:
                    dspSpectrumRef = null;
                    i3 = -10478332;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 115:
                    dspSpectrumRef = null;
                    i3 = -12840446;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 116:
                    dspSpectrumRef = null;
                    i3 = -14088447;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                case 117:
                    dspSpectrumRef = null;
                    i3 = -473535;
                    colorDataA0M = new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
                    if (z) {
                        i6 = colorDataA0M.A00;
                    } else {
                        i6 = colorDataA0M.A01;
                    }
                    iArr[i7] = i6;
                    break;
                default:
                    throw 18k.A1A();
            }
        }
        return iArr;
    }

    @Override // X.NTV
    public int AYR(MGS mgs, boolean z) {
        return ((int[]) (z ? this.A01 : this.A02).getValue())[mgs.ordinal()];
    }

    @Override // X.NTV
    public float Aam(MAP map) {
        return 9999.0f;
    }

    @Override // X.NTV
    public /* bridge */ int ArL(MGR mgr) {
        return G1J(mgr).A02;
    }

    @Override // X.NTV
    public float FuT(6W6 r2) {
        return Float.valueOf(5 - r2.ordinal() != 0 ? 16.0f : 1.0f).floatValue();
    }

    @Override // X.NTV
    public C4663MYl G1J(MGR mgr) {
        return ((C4663MYl[]) this.A03.getValue())[mgr.ordinal()];
    }

    public C6018MzS() {
        this(0Rv.A00);
    }
}
