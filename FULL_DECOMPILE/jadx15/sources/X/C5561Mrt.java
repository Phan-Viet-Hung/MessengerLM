package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Mrt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5561Mrt implements InterfaceC6735NTd {
    public static final C5561Mrt A00 = new C5561Mrt();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        int iA06 = AbstractC1601L6u.A06(num);
        return (iA06 == 12 || iA06 == 13) ? new C1661L9c(3IL.A0H, 1.0f) : C5567Mrz.A00.ASO(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r3) {
        int i;
        int i2;
        switch (4HW.A03(r3)) {
            case 8:
                i = -526861;
                i2 = -16117740;
                break;
            case 24:
                i = -16117740;
                i2 = -526086;
                break;
            case 26:
                i = -7498343;
                i2 = -9669254;
                break;
            case 106:
                i = -14931149;
                i2 = -920329;
                break;
            case 128:
                i = -1441736;
                i2 = -307103;
                break;
            case 145:
            case 242:
            case 298:
            case 306:
                i = -15264234;
                i2 = -328966;
                break;
            case 152:
                i = -436207617;
                i2 = -452984832;
                break;
            case 212:
                i = -12954268;
                i2 = -14565277;
                break;
            case 218:
                i = -4998723;
                i2 = -12695731;
                break;
            case 233:
            case 234:
            case 262:
                i = -10787992;
                i2 = -7498343;
                break;
            case 244:
                i = -921877;
                i2 = -14408154;
                break;
            case 248:
                i = -1;
                i2 = -14931149;
                break;
            default:
                return C5567Mrz.A00.AYT(r3);
        }
        return 7Br.A0M(i, i2);
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        csz.A0n(num);
        return C5567Mrz.A00.Aao(num);
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        int iA09 = AbstractC1600L6t.A09(num);
        if (iA09 == 0 || iA09 == 2) {
            return false;
        }
        return C5567Mrz.A00.Aqf(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1604L6x.A02(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        int iA03 = 4HW.A03(mgq);
        if (iA03 == 44) {
            return 0.0f;
        }
        if (iA03 != 66) {
            return C5567Mrz.A00.FvC(mgq);
        }
        return 4.0f;
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        6IX r7;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        float f2;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r7 = 6IX.A0A;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.430143f);
                f = 14.0f;
                f2 = 0.25f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
            case 30:
                r7 = 6IX.A0B;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 14.0f;
                f2 = 0.25f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 31:
                r7 = 6IX.A0A;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.50015f);
                f = 16.0f;
                f2 = 0.2f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 3:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 20:
            case 21:
            case 23:
            case 25:
            case 26:
            case 27:
            case 29:
            default:
                return C5567Mrz.A00.G1L(num);
            case 6:
            case 28:
                r7 = 6IX.A0A;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.33f);
                f = 12.0f;
                f2 = 0.2f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 13:
            case 17:
                r7 = 6IX.A0A;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.27f);
                f = 22.0f;
                f2 = 0.0f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 15:
            case 16:
            case 18:
            case 19:
                r7 = 6IX.A0A;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.5f);
                f = 16.0f;
                f2 = 0.2f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
        }
    }
}
