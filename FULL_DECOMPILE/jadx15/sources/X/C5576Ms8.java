package X;

import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;

/* JADX INFO: renamed from: X.Ms8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5576Ms8 implements InterfaceC6735NTd {
    public static final C5576Ms8 A00 = new C5576Ms8();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1604L6x.A09(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) {
        int i;
        int i2;
        int iA03 = 4HW.A03(r4);
        if (iA03 == 65) {
            i = -1;
            i2 = -15392473;
        } else {
            if (iA03 == 209) {
                return new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, 16777215, 16777215);
            }
            if (iA03 != 260) {
                return L97.A00.AYT(r4);
            }
            i = -1;
            i2 = -14931149;
        }
        return 7Br.A0M(i, i2);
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
        csz.A0n(num);
        return L97.A00.G1L(num);
    }
}
