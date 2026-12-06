package X;

import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Ms5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5573Ms5 implements InterfaceC6735NTd {
    public static final C5573Ms5 A00 = new C5573Ms5();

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
        int iA03 = 4HW.A03(r3);
        if (iA03 == 106) {
            i = -14931149;
            i2 = -920329;
        } else {
            if (iA03 != 248) {
                return C5567Mrz.A00.AYT(r3);
            }
            i = -1;
            i2 = -14931149;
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
        csz.A0n(mgq);
        return C5567Mrz.A00.FvC(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        csz.A0n(num);
        return C5567Mrz.A00.G1L(num);
    }
}
