package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.MsC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5580MsC implements InterfaceC6735NTd {
    public static final C5580MsC A00 = new C5580MsC();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1604L6x.A09(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r2) {
        csz.A0n(r2);
        return L97.A00.AYT(r2);
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        return AbstractC1604L6x.A06(num);
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        return AbstractC1604L6x.A1a(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1604L6x.A02(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        return AbstractC1604L6x.A01(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        6IX r3;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.3333334f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            case 5:
            case 23:
            case 25:
            case 32:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.3333334f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 30:
            case 31:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.3333334f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 6:
            case 28:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.3846154f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 7:
            case 27:
            case 29:
            case 34:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.3846154f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 8:
            case 10:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.1458334f);
                f = 48.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 9:
            default:
                return L97.A00.G1L(num);
            case 11:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.1627907f);
                f = 43.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 12:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.2058823f);
                f = 34.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 13:
            case 17:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.2916666f);
                f = 24.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.2941177f);
                f = 17.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 20:
            case 21:
            case 35:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.3636364f);
                f = 11.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 26:
            case 33:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.3846154f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
        }
    }
}
