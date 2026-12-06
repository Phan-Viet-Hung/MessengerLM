package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;

/* JADX INFO: renamed from: X.Ms2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5570Ms2 implements InterfaceC6735NTd {
    public static final C5570Ms2 A00 = new C5570Ms2();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1600L6t.A0M(num).AB3(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1600L6t.A0M(num).ASO(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (4HW.A03(r4)) {
            case 24:
                i3 = -10654597;
                i4 = -1579033;
                return 7Br.A0M(i3, i4);
            case 26:
                i3 = -2235672;
                i4 = Integer.MIN_VALUE;
                return 7Br.A0M(i3, i4);
            case 46:
                i5 = 16777215;
                i6 = 16777215;
                return 7Br.A0M(i5, i6);
            case 47:
            case 48:
                i = -16777216;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 58:
                i3 = -1;
                i4 = -868730824;
                return 7Br.A0M(i3, i4);
            case 71:
                i = -1579033;
                i2 = 1811939327;
                return 7Br.A0M(i, i2);
            case 145:
                return new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, -16751404, -16751404);
            case 148:
            case 152:
            case 195:
                i3 = -1;
                i4 = -1;
                return 7Br.A0M(i3, i4);
            case 161:
                i5 = 1275068416;
                i6 = -1543503873;
                return 7Br.A0M(i5, i6);
            case 196:
                i = 654311423;
                i2 = 637534208;
                return 7Br.A0M(i, i2);
            case 234:
            case 262:
                i4 = -6904140;
                i3 = -10131348;
                return 7Br.A0M(i3, i4);
            case 248:
                i = -789259;
                i2 = -15066598;
                return 7Br.A0M(i, i2);
            case 260:
                i = -1;
                i2 = 268435455;
                return 7Br.A0M(i, i2);
            case 306:
                i4 = -1;
                i3 = -16751404;
                return 7Br.A0M(i3, i4);
            default:
                return L99.A00.AYT(r4);
        }
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        return AbstractC1600L6t.A0M(num).Aao(num);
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
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 31:
                r3 = 6IX.A08;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.2941f);
                f = 17.0f;
                break;
            case 13:
            case 17:
                r3 = 6IX.A08;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 30.0f;
                break;
            default:
                return L99.A00.G1L(num);
        }
        return new 2RE(c1662L9dA00, num2, r3, f, 0.9f);
    }
}
