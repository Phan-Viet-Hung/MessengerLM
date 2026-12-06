package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lwy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3678Lwy extends 579 {
    public final Drawable A00;
    public final ImageView.ScaleType A01;
    public final 1Rt A02;

    public C3678Lwy(Drawable drawable, ImageView.ScaleType scaleType, 1Rt r3) {
        csz.A0n(drawable);
        csz.A0o(scaleType);
        this.A00 = drawable;
        this.A01 = scaleType;
        this.A02 = r3;
    }

    public 2L5 A08(2Ks r10) {
        csz.A0n(r10);
        Drawable drawable = this.A00;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f = intrinsicWidth / intrinsicHeight;
        long j = ((long) intrinsicWidth) | 9221401712017801216L;
        1Ra r2 = new 1Ra();
        r2.A00 = f;
        r2.A02 = j;
        r2.A01 = ((long) intrinsicHeight) | 9221401712017801216L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC1600L6t.A0Q(this.A02, r2, AbstractC1602L6v.A0o(r10, new 1Rc(1SN.A00, C5885Mx8.A00, (Function1) null, 15, true), C1612L7f.A03(this, 58)));
    }
}
