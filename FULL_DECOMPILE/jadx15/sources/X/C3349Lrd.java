package X;

import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Lrd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3349Lrd extends 1NX {
    public final long A00;
    public final 1Rt A01;
    public final List A02;
    public final int A03;
    public final boolean A04;

    public C3349Lrd(1Rt r1, List list, int i, long j, boolean z) {
        csz.A0n(list);
        this.A02 = list;
        this.A00 = j;
        this.A03 = i;
        this.A04 = z;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r19) {
        int[] iArr;
        float f;
        1Rt r1;
        float f2;
        csz.A0q(r19, 0);
        List list = this.A02;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA03 = 18m.A03(it);
            001.A1M(arrayListA02, Color.argb(Dhl.A00((this.A03 * 255) / 100), Color.red(iA03), Color.green(iA03), Color.blue(iA03)));
        }
        if (arrayListA02.isEmpty()) {
            iArr = new int[]{0, 0};
        } else if (arrayListA02.size() == 1) {
            iArr = new int[]{7Bt.A0A(arrayListA02, 0), 7Bt.A0A(arrayListA02, 0)};
        } else {
            int size = arrayListA02.size();
            int iA0A = 7Bt.A0A(arrayListA02, 0);
            iArr = size == 2 ? new int[]{iA0A, 7Bt.A0A(arrayListA02, 1), 7Bt.A0A(arrayListA02, 0)} : new int[]{iA0A, 7Bt.A0A(arrayListA02, 1), 7Bt.A0A(arrayListA02, 2), 7Bt.A0A(arrayListA02, 0)};
        }
        if (this.A04) {
            20X r4 = 1Rt.A02;
            r19.A09(-705377149, 0);
            try {
                long j = this.A00;
                int iFzs = r19.Fzs(j);
                float fA00 = Fv3.A00(r19, j) * 0.15f;
                int size2 = list.size();
                if (size2 != 2) {
                    f2 = -120.0f;
                    if (size2 != 3) {
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 210.0f;
                }
                r19.A09(-572481201, 0);
                try {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) 2Gp.A00(r19, new NLB(r19, this, iArr, f2, fA00, iFzs), new Object[]{18r.A0I(iArr), Integer.valueOf(iFzs), Float.valueOf(f2), Float.valueOf(fA00)});
                    r19.A07();
                    r19.A07();
                    r1 = Fv4.A0S(20Y.A02(bitmapDrawable, r4), j);
                } catch (Throwable th) {
                    r19.A07();
                    throw th;
                }
            } catch (Throwable th2) {
                r19.A07();
                throw th2;
            }
        } else {
            int i = Build.VERSION.SDK_INT;
            20X r9 = 1Rt.A02;
            long j2 = this.A00;
            1Rt r0 = 20Y.A01(i >= 31 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP, r9, Fv3.A00(r19, j2) * 0.15f, Fv3.A00(r19, j2) * 0.15f);
            GradientDrawable gradientDrawableA09 = Fv3.A09();
            gradientDrawableA09.setColors(iArr);
            gradientDrawableA09.setGradientType(2);
            gradientDrawableA09.setShape(1);
            gradientDrawableA09.setGradientRadius(Fv3.A00(r19, j2) * 0.5f);
            1Rt r7 = 20Y.A02(gradientDrawableA09, r9);
            int size3 = list.size();
            if (size3 != 2) {
                f = -120.0f;
                if (size3 != 3) {
                    f = 0.0f;
                }
            } else {
                f = 210.0f;
            }
            r1 = Fv4.A0S(20Y.A0D(r7, f), j2).A00(r0);
        }
        return Fv8.A0a(r1.A00(this.A01), false);
    }
}
