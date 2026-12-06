package X;

import android.view.View;

/* JADX INFO: renamed from: X.Mxz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5938Mxz implements 4He {
    public 1Rc A00;

    public /* bridge */ boolean BqV() {
        return false;
    }

    public /* bridge */ boolean Dxs(4He r2) {
        return 18m.A1R(r2, this);
    }

    public 1RW E95(1RU r4, long j) {
        csz.A0n(r4);
        View viewA00 = this.A00.A00(r4.A00.A05);
        viewA00.measure(2Zd.A03(j), 2Zd.A02(j));
        return AbstractC1603L6w.A0X(viewA00.getMeasuredWidth(), viewA00.getMeasuredHeight());
    }

    public /* bridge */ int EIl(1RU r2, long j) {
        return 98G.A00(this, r2, j);
    }

    public /* bridge */ int EIp(1RU r2, long j) {
        return 98G.A01(this, r2, j);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return 18m.A1R(obj, this);
    }
}
