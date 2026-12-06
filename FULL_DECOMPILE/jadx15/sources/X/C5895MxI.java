package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;
import java.util.Arrays;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MxI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5895MxI implements 4Hf {
    public static final C5895MxI A00 = new C5895MxI();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        C1710LBa c1710LBa = new C1710LBa(context, null);
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0F.setStyle(style);
        7Bs.A1B(paintA0F, PorterDuff.Mode.SRC_IN);
        c1710LBa.A02 = paintA0F;
        Paint paintA0B = AbstractC1601L6u.A0B(style, 1);
        paintA0B.setColor(-7829368);
        c1710LBa.A03 = paintA0B;
        c1710LBa.A05 = AbstractC1600L6t.A0H();
        c1710LBa.A04 = AbstractC1600L6t.A0G();
        c1710LBa.A08 = 001.A0z();
        c1710LBa.A07 = MC8.NONE;
        c1710LBa.A06 = MB5.GRAY;
        c1710LBa.A00 = 6.0f;
        c1710LBa.A01 = 5.0f;
        iRz[][] irzArr = new iRz[4][];
        for (int i = 0; i < 4; i++) {
            iRz[] irzArr2 = new iRz[25];
            int i2 = 0;
            do {
                iI7 ii7 = iI7.A02;
                iRz irz = new iRz();
                irz.A00 = 6.0f;
                irz.A01 = ii7;
                irz.A02 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                irzArr2[i2] = irz;
                i2++;
            } while (i2 < 25);
            irzArr[i] = irzArr2;
        }
        c1710LBa.A0H = irzArr;
        c1710LBa.A0G = new PointF[]{new PointF(0.2f, 1.0f), new PointF(0.4f, 0.75f), new PointF(0.6f, 0.5f), new PointF(0.8f, 0.25f), new PointF(1.0f, 0.0f)};
        3CK r0 = 1GE.A00;
        c1710LBa.A0A = Dhh.A10(1vc.A00, new 1Eg((5Jf) null));
        1L5 r1 = new 1L5(0, 24);
        ArrayList arrayListA0T = Dhq.A0T(r1);
        5dB it = r1.iterator();
        while (it.hasNext()) {
            it.A00();
            arrayListA0T.add(iI7.A02);
        }
        ArrayList arrayListA11 = 001.A11(arrayListA0T);
        iI7 ii8 = iI7.A03;
        arrayListA11.set(2, ii8);
        arrayListA11.set(9, ii8);
        arrayListA11.set(14, ii8);
        arrayListA11.set(16, ii8);
        ArrayList arrayListA12 = 001.A11(arrayListA0T);
        arrayListA12.set(5, ii8);
        arrayListA12.set(7, ii8);
        arrayListA12.set(12, ii8);
        arrayListA12.set(18, ii8);
        arrayListA12.set(23, ii8);
        ArrayList arrayListA13 = 001.A11(arrayListA0T);
        arrayListA13.set(0, ii8);
        arrayListA13.set(1, ii8);
        arrayListA13.set(3, ii8);
        arrayListA13.set(4, ii8);
        arrayListA13.set(6, ii8);
        arrayListA13.set(10, ii8);
        arrayListA13.set(11, ii8);
        arrayListA13.set(12, ii8);
        arrayListA13.set(13, ii8);
        arrayListA13.set(15, ii8);
        arrayListA13.set(16, ii8);
        arrayListA13.set(17, ii8);
        arrayListA13.set(19, ii8);
        arrayListA13.set(20, ii8);
        arrayListA13.set(22, ii8);
        c1710LBa.A09 = Arrays.asList(arrayListA0T, arrayListA11, arrayListA12, arrayListA13);
        c1710LBa.A0F = new int[]{MaterialYouTheme.parseColor("#FF74D7"), MaterialYouTheme.parseColor("#015CF3"), MaterialYouTheme.parseColor("#1D5FF0"), MaterialYouTheme.parseColor("#08F2E0")};
        c1710LBa.A0E = new float[]{0.0f, 0.24f, 0.73f, 1.0f};
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1710LBa;
    }
}
