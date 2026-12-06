package X;

import android.view.View;

/* JADX INFO: renamed from: X.MxO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5901MxO implements 52v {
    public final /* synthetic */ boolean A00;

    public C5901MxO(boolean z) {
        this.A00 = z;
    }

    public /* bridge */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r4, obj);
        boolean zIsClickable = viewA07.isClickable();
        viewA07.setClickable(this.A00);
        return AbstractC1600L6t.A0a(C6565NMn.A00(viewA07, 5, zIsClickable));
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
