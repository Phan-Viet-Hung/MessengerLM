package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Ms1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5569Ms1 implements InterfaceC6735NTd {
    public static final C5569Ms1 A00 = new C5569Ms1();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1600L6t.A0M(num).AB3(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1600L6t.A0M(num).ASO(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r3) {
        int i;
        int i2;
        int iA03 = 4HW.A03(r3);
        if (iA03 == 26) {
            i = 201326592;
            i2 = 268435455;
        } else if (iA03 != 248) {
            if (iA03 != 260) {
                return C5570Ms2.A00.AYT(r3);
            }
            i = 201326592;
            i2 = 268435455;
        } else {
            i = -197380;
            i2 = -16448251;
        }
        return 7Br.A0M(i, i2);
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        if (AbstractC1601L6u.A06(num) == 18) {
            return 12;
        }
        return L99.A00.Aao(num);
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        return AbstractC1600L6t.A0M(num).Aqf(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1600L6t.A0M(num).FuV(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        return AbstractC1600L6t.A0M(mgq).FvC(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        6IX r3;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
            case 5:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.062832f);
                f = 15.0f;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 30:
            case 31:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(0.9377929f);
                f = 17.0f;
                break;
            case 6:
            case 28:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.1387485f);
                f = 14.0f;
                break;
            case 13:
            case 17:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(0.89676446f);
                f = 32.0f;
                break;
            case 26:
            case 33:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.2263446f);
                f = 13.0f;
                break;
            default:
                return C5570Ms2.A00.G1L(num);
        }
        return 7Bs.A0H(c1662L9dA00, num2, r3, f);
    }
}
