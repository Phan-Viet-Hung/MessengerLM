package X;

import android.content.Context;
import android.graphics.Paint;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5871Mwu implements 4Hf {
    public static final C5871Mwu A00 = new C5871Mwu();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        LBR lbr = new LBR(context);
        lbr.A04 = new int[0];
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        paintA0F.setColor(0);
        lbr.A02 = paintA0F;
        lbr.A00 = AbstractC1602L6v.A02(lbr) * 12.0f;
        lbr.A03 = new Rv3(lbr, 1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lbr;
    }
}
