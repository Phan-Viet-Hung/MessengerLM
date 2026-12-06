package X;

import android.content.Context;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5870Mwt implements 4Hf {
    public static final C5870Mwt A00 = new C5870Mwt();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        LBW lbw = new LBW(context);
        PointF pointF = new PointF(0.5f, 0.5f);
        C2352Lab c2352Lab = new C2352Lab();
        c2352Lab.A01 = pointF;
        c2352Lab.A00 = 0.5f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lbw.A02 = c2352Lab;
        lbw.A01 = (int) (30.0f * 1.7777778f);
        1L5 r0 = new 1L5(0, 30);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            int iA06 = 18k.A06(it);
            1L5 r1 = new 1L5(0, lbw.A01);
            ArrayList arrayListA02 = 39B.A02(r1);
            Iterator it2 = r1.iterator();
            while (it2.hasNext()) {
                18l.A1P(Integer.valueOf(iA06), Integer.valueOf(18k.A06(it2)), arrayListA02);
            }
            QJc.A1p(arrayListA02, arrayListA0z);
        }
        ArrayList arrayListA03 = 39B.A02(arrayListA0z);
        Iterator it3 = arrayListA0z.iterator();
        while (it3.hasNext()) {
            02y r2 = 18k.A1B(it3);
            PointF pointF2 = new PointF((AbstractC1602L6v.A0E(r2) + 1) / 32.0f, (AbstractC1602L6v.A0D(r2) + 1) / (lbw.A01 + 2));
            int iA07 = 1KD.A01.A06(0, 100);
            MK8 mk8 = new MK8();
            mk8.A01 = pointF2;
            mk8.A00 = iA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA03.add(mk8);
        }
        lbw.A03 = arrayListA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lbw;
    }
}
