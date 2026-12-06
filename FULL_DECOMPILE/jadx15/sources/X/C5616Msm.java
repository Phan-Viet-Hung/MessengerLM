package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Msm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5616Msm implements 78l {
    public static final C5616Msm A00 = new C5616Msm();

    public Integer AB4(5aM r2) {
        return null;
    }

    public C1661L9c ASN(5LO r2) {
        return null;
    }

    public ColorData AYV(1js r2) {
        return null;
    }

    public Integer Aan(4MH r4) {
        int iA03 = 4HW.A03(r4);
        int i = 16;
        if (iA03 != 6) {
            i = 28;
            if (iA03 != 8 && iA03 != 9) {
                return null;
            }
        }
        return Integer.valueOf(i);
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
            f = 100.0f;
        } else {
            if (iA03 != 40) {
                return null;
            }
            f = 60.0f;
        }
        return Float.valueOf(f);
    }

    public Float FvD(69D r2) {
        return null;
    }

    public 2RE G1I(5Hc r6) {
        6Wh r2;
        Integer num;
        6Wh r3;
        Integer num2;
        2RC r0;
        switch (4HW.A03(r6)) {
            case 0:
            case 8:
                r3 = 6Wh.A0A;
                num2 = 0Rv.A01;
                r0 = 7Br.A0N(28.0f);
                return 7Bs.A0H(r0, num2, r3, 28.0f);
            case TonePalette.NEUTRAL /* 1 */:
                r3 = 6Wh.A0A;
                num2 = 0Rv.A0N;
                r0 = 7Br.A0N(28.0f);
                return 7Bs.A0H(r0, num2, r3, 28.0f);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 6:
            case 9:
                r2 = 6Wh.A0A;
                num = 0Rv.A01;
                return 7Bs.A0H(7Br.A0N(24.0f), num, r2, 24.0f);
            case 3:
                r2 = 6Wh.A0A;
                num = 0Rv.A0N;
                return 7Bs.A0H(7Br.A0N(24.0f), num, r2, 24.0f);
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                return null;
            case 12:
                r3 = 6Wh.A0A;
                num2 = 0Rv.A0N;
                r0 = 7Br.A0N(32.0f);
                return 7Bs.A0H(r0, num2, r3, 28.0f);
        }
    }
}
