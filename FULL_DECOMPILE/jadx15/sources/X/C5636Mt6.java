package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.Mt6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5636Mt6 implements InterfaceC6733NTb {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C5636Mt6(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.$t = i;
        this.A01 = obj;
        this.A03 = z;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        if (this.$t != 0) {
            AbstractC5256Mki.A03(AoL.A03(C3390LsI.A0A, 0Rv.A0N, th), this.A01);
            return;
        }
        GZk gZk = (GZk) this.A02;
        if (gZk.A01 != null) {
            Fv3.A1W(this.A00);
        }
        InterfaceC6733NTb interfaceC6733NTb = gZk.A00;
        if (interfaceC6733NTb != null) {
            interfaceC6733NTb.Edm(drawable, th, j);
        }
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r8, int i, long j) {
        if (this.$t == 0) {
            if (this.A03) {
                Fv3.A1X(this.A01);
            }
            InterfaceC6733NTb interfaceC6733NTb = ((GZk) this.A02).A00;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.Eej(drawable, r8, i, j);
                return;
            }
            return;
        }
        AbstractC5256Mki.A03(AoL.A03(C3390LsI.A0A, 0Rv.A0C, (Throwable) null), this.A01);
        if (this.A03) {
            MO3 mo3 = (MO3) this.A02;
            if (mo3 == null || mo3.A00 == null) {
                Fv3.A1X(this.A00);
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void Ejg(long j, Throwable th) {
        InterfaceC6733NTb interfaceC6733NTb;
        if (this.$t != 0 || (interfaceC6733NTb = ((GZk) this.A02).A00) == null) {
            return;
        }
        interfaceC6733NTb.Ejg(j, th);
    }

    @Override // X.InterfaceC6733NTb
    public void Ejk(5Md r2, long j) {
        InterfaceC6733NTb interfaceC6733NTb;
        if (this.$t != 0 || (interfaceC6733NTb = ((GZk) this.A02).A00) == null) {
            return;
        }
        interfaceC6733NTb.Ejk(r2, j);
    }

    @Override // X.InterfaceC6733NTb
    public void EvI(Drawable drawable, long j) {
        InterfaceC6733NTb interfaceC6733NTb;
        if (this.$t != 0 || (interfaceC6733NTb = ((GZk) this.A02).A00) == null) {
            return;
        }
        interfaceC6733NTb.EvI(drawable, j);
    }

    @Override // X.InterfaceC6733NTb
    public void F04(long j) {
        InterfaceC6733NTb interfaceC6733NTb;
        if (this.$t != 0 || (interfaceC6733NTb = ((GZk) this.A02).A00) == null) {
            return;
        }
        interfaceC6733NTb.F04(j);
    }

    @Override // X.InterfaceC6733NTb
    public void F8t(long j, Object obj) {
        if (this.$t == 0) {
            if (this.A03) {
                Fv3.A1W(this.A01);
            }
            InterfaceC6733NTb interfaceC6733NTb = ((GZk) this.A02).A00;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.F8t(j, obj);
                return;
            }
            return;
        }
        AbstractC5256Mki.A03(AoL.A03(C3390LsI.A0A, 0Rv.A01, (Throwable) null), this.A01);
        if (this.A03) {
            MO3 mo3 = (MO3) this.A02;
            if (mo3 == null || mo3.A00 == null) {
                Fv3.A1W(this.A00);
            }
        }
    }
}
