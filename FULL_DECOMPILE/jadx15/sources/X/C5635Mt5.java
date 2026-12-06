package X;

import android.graphics.drawable.Drawable;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mt5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5635Mt5 implements InterfaceC6733NTb {
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ C4404MOf A01;
    public final /* synthetic */ C3445LtB A02;

    public C5635Mt5(2Vu r1, C4404MOf c4404MOf, C3445LtB c3445LtB) {
        this.A02 = c3445LtB;
        this.A01 = c4404MOf;
        this.A00 = r1;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        C6223N7b c6223N7b;
        InterfaceC6699NRt interfaceC6699NRt = this.A02.A04;
        String str = (!(interfaceC6699NRt instanceof C6223N7b) || (c6223N7b = (C6223N7b) interfaceC6699NRt) == null) ? null : c6223N7b.A00;
        C4404MOf c4404MOf = this.A01;
        if (c4404MOf.A02) {
            return;
        }
        Fqo fqoA04 = (str == null || str.length() == 0) ? 8f3.A04 : 8f3.A04(str, (java.util.Map) null);
        2Vu r3 = this.A00;
        Drawable drawable2 = c4404MOf.A00;
        csz.A0q(drawable2, 1);
        C4404MOf c4404MOf2 = new C4404MOf();
        c4404MOf2.A01 = fqoA04;
        c4404MOf2.A00 = drawable2;
        c4404MOf2.A02 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r3.A02(c4404MOf2);
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r2, int i, long j) {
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
    }
}
