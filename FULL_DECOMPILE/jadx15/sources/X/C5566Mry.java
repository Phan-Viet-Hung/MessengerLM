package X;

import app.hushmessenger.extension.MaterialYouTheme;
import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Mry, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5566Mry implements InterfaceC6735NTd {
    public static final C5566Mry A00 = new C5566Mry();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1604L6x.A09(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r3) {
        return 4HW.A03(r3) == 167 ? 7Br.A0M(MaterialYouTheme.DARK_080809, -854793) : L97.A00.AYT(r3);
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
        float f2;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r3 = 6IX.A0A;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.2857f);
                f = 14.0f;
                f2 = -0.15f;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
            case 13:
            case 17:
                r3 = 6IX.A0A;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.2857f);
                f = 14.0f;
                f2 = -0.154f;
                break;
            default:
                return L97.A00.G1L(num);
        }
        return new 2RE(c1662L9dA00, num2, r3, f, f2);
    }
}
