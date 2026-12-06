package X;

import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;

/* JADX INFO: renamed from: X.Mrr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5559Mrr implements InterfaceC6735NTd {
    public static final C5559Mrr A00 = new C5559Mrr();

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
        int iA07 = 7Br.A07(r4, 0);
        if (iA07 != 218) {
            return (iA07 == 248 || iA07 == 260) ? 7Br.A0M(-1, -16777216) : L97.A00.AYT(r4);
        }
        return new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, 0, 0);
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
