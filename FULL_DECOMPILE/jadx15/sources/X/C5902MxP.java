package X;

import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: X.MxP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5902MxP implements 52v {
    public final /* synthetic */ ViewOutlineProvider A00;

    public C5902MxP(ViewOutlineProvider viewOutlineProvider) {
        this.A00 = viewOutlineProvider;
    }

    public /* bridge */ 2bA ARi(1RF r4, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r4, obj);
        ViewOutlineProvider viewOutlineProvider = this.A00;
        if (viewOutlineProvider != null) {
            viewA07.setOutlineProvider(viewOutlineProvider);
        }
        return C6569NMr.A01(viewA07, viewOutlineProvider, 32);
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
