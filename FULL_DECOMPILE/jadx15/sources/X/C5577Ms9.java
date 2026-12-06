package X;

import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Ms9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5577Ms9 implements InterfaceC6735NTd {
    public static final C5577Ms9 A00 = new C5577Ms9();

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
        int iA06 = AbstractC1601L6u.A06(num);
        if (iA06 != 13 && iA06 != 17) {
            return L97.A00.G1L(num);
        }
        6IX r3 = 6IX.A08;
        return new 2RE(C1662L9d.A00(1.0001f), 0Rv.A0C, r3, 24.0f, 0.9f);
    }
}
