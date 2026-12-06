package X;

import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: X.Mxd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5916Mxd implements 52v {
    public final /* synthetic */ Lc6 A00;

    public C5916Mxd(Lc6 lc6) {
        this.A00 = lc6;
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r5, obj);
        Lc6 lc6 = this.A00;
        lc6.A05.A03(viewA07);
        Interpolator interpolator = AbstractC5194MjW.A00;
        if (viewA07 != null) {
            float fA02 = (AbstractC1602L6v.A02(viewA07) * 300.0f) / 2.0f;
            viewA07.setPivotX(fA02);
            viewA07.setPivotY(fA02);
        }
        return AbstractC1600L6t.A0a(C1664L9f.A03(lc6, viewA07, 46));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
