package X;

import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Ms3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5571Ms3 implements InterfaceC6735NTd {
    public static final C5571Ms3 A00 = new C5571Ms3();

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
        return 4HW.A03(r3) == 22 ? 7Br.A0M(-16751404, -11818498) : C5570Ms2.A00.AYT(r3);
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
        int iA06 = AbstractC1601L6u.A06(num);
        if (iA06 == 14) {
            r3 = 6IX.A08;
            num2 = 0Rv.A01;
            c1662L9dA00 = C1662L9d.A00(0.9043928f);
            f = 24.0f;
        } else if (iA06 == 20 || iA06 == 21) {
            r3 = 6IX.A08;
            num2 = 0Rv.A00;
            c1662L9dA00 = C1662L9d.A00(0.9161381f);
            f = 11.0f;
        } else if (iA06 != 30) {
            if (iA06 != 35) {
                return C5570Ms2.A00.G1L(num);
            }
            r3 = 6IX.A08;
            num2 = 0Rv.A00;
            c1662L9dA00 = C1662L9d.A00(0.9161381f);
            f = 11.0f;
        } else {
            r3 = 6IX.A08;
            num2 = 0Rv.A01;
            c1662L9dA00 = C1662L9d.A00(1.003192f);
            f = 17.0f;
        }
        return 7Bs.A0H(c1662L9dA00, num2, r3, f);
    }
}
