package X;

import android.content.Context;
import android.graphics.Paint;
import android.text.style.TextAppearanceSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N0s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6070N0s implements 5uL {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Context A03;

    public C6070N0s(Context context, int i, int i2, int i3) {
        this.A03 = context;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    public List AeJ(C5038Mfp c5038Mfp) {
        int iIntValue;
        csz.A0q(c5038Mfp, 0);
        List listA14 = QJX.A14(C5038Mfp.A00(c5038Mfp), new char[]{'\n'}, 0);
        if (!listA14.isEmpty() && ((CharSequence) QJb.A0z(listA14)).length() == 0) {
            listA14 = listA14.subList(0, AbstractC1600L6t.A0C(listA14, 1));
        }
        int size = listA14.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            String strA0y = 18k.A0y(listA14, i);
            int iOffsetByCodePoints = 0;
            int i2 = 0;
            while (iOffsetByCodePoints < strA0y.length() && strA0y.codePointAt(iOffsetByCodePoints) == 62) {
                i2++;
                iOffsetByCodePoints = strA0y.offsetByCodePoints(iOffsetByCodePoints, 1);
                if (iOffsetByCodePoints < strA0y.length() && strA0y.codePointAt(iOffsetByCodePoints) == 32) {
                    iOffsetByCodePoints = strA0y.offsetByCodePoints(iOffsetByCodePoints, 1);
                }
            }
            if (i2 <= 0) {
                i2 = 1;
            } else if (iOffsetByCodePoints >= strA0y.length()) {
                i2 = 0;
            }
            iArr[i] = i2;
        }
        if (size == 0) {
            iIntValue = 1;
        } else {
            int i3 = iArr[0];
            int i4 = size - 1;
            int i5 = 1;
            if (1 <= i4) {
                while (true) {
                    int i6 = iArr[i5];
                    if (i3 < i6) {
                        i3 = i6;
                    }
                    if (i5 == i4) {
                        break;
                    }
                    i5++;
                }
            }
            iIntValue = Integer.valueOf(i3).intValue();
        }
        Context context = this.A03;
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
        int i7 = ((iIntValue - 1) * 8) + 12;
        DisplayMetrics displayMetricsA0D2 = 7Bs.A0D(context);
        csz.A0a(displayMetricsA0D2);
        M49 m49 = new M49();
        ((AbstractC5425Mpg) m49).A01 = -16777216;
        ((AbstractC5425Mpg) m49).A00 = TypedValue.applyDimension(2, 20.0f, displayMetricsA0D2);
        m49.A03 = size;
        m49.A09 = iArr;
        m49.A06 = AbstractC1600L6t.A0G();
        m49.A07 = AbstractC1600L6t.A0H();
        m49.A08 = new float[8];
        m49.A05 = -1;
        m49.A04 = -1;
        float fApplyDimension = TypedValue.applyDimension(1, 4.0f, displayMetricsA0D2);
        m49.A01 = fApplyDimension;
        m49.A00 = fApplyDimension + TypedValue.applyDimension(1, 4.0f, displayMetricsA0D2);
        m49.A02 = 4.0f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i8 = this.A02;
        ((AbstractC5425Mpg) m49).A01 = i8;
        Paint paint = ((AbstractC5425Mpg) m49).A02;
        if (paint != null) {
            paint.setColor(i8);
        }
        ((AbstractC5425Mpg) m49).A00 = TypedValue.applyDimension(1, i7, displayMetricsA0D);
        int i9 = c5038Mfp.A04 ? this.A01 : this.A00;
        return i9 > 0 ? Arrays.asList(new TextAppearanceSpan(context, i9), m49) : Collections.singletonList(m49);
    }
}
