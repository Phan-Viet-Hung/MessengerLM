package X;

import android.view.View;

/* JADX INFO: renamed from: X.Mxp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5928Mxp implements 52v {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 2Gk A01;
    public final /* synthetic */ 5WF A02;
    public final /* synthetic */ Object A03;

    public C5928Mxp(2Gk r1, 5WF r2, Object obj, int i) {
        this.A02 = r2;
        this.A03 = obj;
        this.A01 = r1;
        this.A00 = i;
    }

    public /* bridge */ 2bA ARi(1RF r8, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r8, obj);
        long j = ((1S9) this.A02.getValue()).A00;
        2Gk r4 = this.A01;
        int iA0B = AbstractC1602L6v.A0B(r4.A0D, j);
        int i = this.A00;
        viewA07.setScaleX(i > 0 ? iA0B / i : 1.0f);
        return AbstractC1600L6t.A0a(new NMO(i, 5, r4, this.A03, viewA07));
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
