package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5865Mwo implements 4Hf {
    public static final C5865Mwo A00 = new C5865Mwo();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        LBS lbs = new LBS(context);
        Paint paintA0A = AbstractC1601L6u.A0A();
        7Bs.A1B(paintA0A, PorterDuff.Mode.SRC_IN);
        lbs.A04 = paintA0A;
        lbs.A03 = new Matrix();
        lbs.A08 = new int[0];
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lbs;
    }
}
