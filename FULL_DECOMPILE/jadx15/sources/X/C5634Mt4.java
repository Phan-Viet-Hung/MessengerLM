package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.Mt4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5634Mt4 implements InterfaceC6733NTb {
    public final /* synthetic */ 65P A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ boolean A02;

    public C5634Mt4(65P r1, 2Vu r2, boolean z) {
        this.A00 = r1;
        this.A02 = z;
        this.A01 = r2;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        AoM aoMA03 = AoL.A03(C3564Lv7.A0A, 0Rv.A0N, th);
        AbstractC5256Mki.A01(this.A00, aoMA03);
        aoMA03.A03();
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r5, int i, long j) {
        AoM aoMA03 = AoL.A03(C3564Lv7.A0A, 0Rv.A0C, (Throwable) null);
        AbstractC5256Mki.A01(this.A00, aoMA03);
        aoMA03.A03();
        if (this.A02) {
            this.A01.A01();
        }
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejg(long j, Throwable th) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejk(5Md r1, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void EvI(Drawable drawable, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void F04(long j) {
    }

    @Override // X.InterfaceC6733NTb
    public void F8t(long j, Object obj) {
        AoM aoMA03 = AoL.A03(C3564Lv7.A0A, 0Rv.A01, (Throwable) null);
        AbstractC5256Mki.A01(this.A00, aoMA03);
        aoMA03.A03();
        if (this.A02) {
            this.A01.A00();
        }
    }
}
