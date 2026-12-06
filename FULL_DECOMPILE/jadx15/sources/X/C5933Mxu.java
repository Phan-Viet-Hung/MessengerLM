package X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: X.Mxu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5933Mxu implements 52v {
    public final /* synthetic */ 1PX A00;

    public C5933Mxu(1PX r1) {
        this.A00 = r1;
    }

    public static final void A00(View view, 1PX r7) {
        int width;
        int width2;
        int iA04 = 1Zw.A04(001.A00(r7.A00), 0, view.getWidth());
        if (view.getLayoutDirection() == 1) {
            width = view.getWidth() - iA04;
            width2 = view.getWidth();
        } else {
            width = 0;
            width2 = iA04;
        }
        view.setClipBounds(iA04 == view.getWidth() ? null : new Rect(width, 0, width2, view.getHeight()));
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r5, obj);
        1PX r2 = this.A00;
        A00(viewA07, r2);
        C5714MuM c5714MuM = new C5714MuM(viewA07, r2, 1);
        r2.A01.add(c5714MuM);
        return AbstractC1600L6t.A0a(C6571NMt.A02(c5714MuM, viewA07, r2, 71));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
