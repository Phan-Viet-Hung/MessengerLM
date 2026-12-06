package X;

import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;

/* JADX INFO: renamed from: X.Mrs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5560Mrs implements InterfaceC6735NTd {
    public static final C5560Mrs A00 = new C5560Mrs();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        csz.A0n(num);
        return C5558Mrq.A00.ASO(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) {
        return 4HW.A03(r4) == 157 ? new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, -1, -1) : C5558Mrq.A00.AYT(r4);
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        int iA06 = AbstractC1601L6u.A06(num);
        if (iA06 == 18) {
            return 8;
        }
        if (iA06 == 22) {
            return 12;
        }
        if (iA06 != 26) {
            return C5558Mrq.A00.Aao(num);
        }
        return 8;
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        csz.A0n(num);
        return C5567Mrz.A00.Aqf(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1604L6x.A02(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        int iA03 = 4HW.A03(mgq);
        if (iA03 == 42) {
            return 52.0f;
        }
        if (iA03 == 54 || iA03 == 55) {
            return 6.0f;
        }
        return C5558Mrq.A00.FvC(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        csz.A0n(num);
        return C5558Mrq.A00.G1L(num);
    }
}
