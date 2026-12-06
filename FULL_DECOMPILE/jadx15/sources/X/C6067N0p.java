package X;

import android.text.Editable;
import android.util.DisplayMetrics;
import java.util.Collections;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N0p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6067N0p implements 5uL {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C6067N0p(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0033  */
    public final List AeJ(C5038Mfp c5038Mfp) {
        Object m48;
        float f;
        float fFloatValue;
        float fFloatValue2;
        Integer num;
        float f2;
        float fFloatValue3;
        float fFloatValue4;
        boolean z;
        if (this.$t != 0) {
            csz.A0q(c5038Mfp, 0);
            String strA00 = C5038Mfp.A00(c5038Mfp);
            C5303Mly c5303Mly = (C5303Mly) this.A01;
            String strA12 = 4HW.A12(strA00);
            if (!18m.A1N(strA12, C5303Mly.A01(c5303Mly, "^\\s*[*-]\\s+.*", 0))) {
                z = 18m.A1N(strA12, C5303Mly.A01(c5303Mly, "^\\s*[0-9]{1,2}\\.\\s+.*", 0));
            }
            MNK mnk = (MNK) this.A00;
            int i = z ? mnk.A00 : mnk.A01;
            C5429Mpk c5429Mpk = new C5429Mpk();
            c5429Mpk.A00 = i;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return Collections.singletonList(c5429Mpk);
        }
        csz.A0q(c5038Mfp, 0);
        Editable editable = c5038Mfp.A02;
        int i2 = c5038Mfp.A01;
        int iA00 = AbstractC4989Mey.A00(editable, i2, c5038Mfp.A00);
        C5303Mly c5303Mly2 = (C5303Mly) this.A01;
        MQ8 mq8 = c5303Mly2.A04;
        C4700Ma9 c4700Ma9 = null;
        if (mq8 == null || !mq8.A0A) {
            Integer num2 = iA00 == 0 ? 0Rv.A00 : 0Rv.A01;
            Integer num3 = c5038Mfp.A03;
            int iIntValue = num3 != null ? num3.intValue() : c5303Mly2.A01;
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(c5303Mly2.A02);
            csz.A0a(displayMetricsA0D);
            if (mq8 != null && mq8.A07) {
                Float f3 = mq8.A05;
                Float f4 = mq8.A06;
                if (f3 == null || f4 == null) {
                    f = mq8.A00;
                    fFloatValue = 0.18f;
                    fFloatValue2 = 0.3f;
                } else {
                    f = mq8.A00;
                    fFloatValue = f3.floatValue();
                    fFloatValue2 = f4.floatValue();
                }
                c4700Ma9 = new C4700Ma9(f, fFloatValue, fFloatValue2, 1.0f);
            }
            m48 = new M48(displayMetricsA0D, c4700Ma9, num2, iA00, iIntValue, iA00);
        } else {
            java.util.Map map = (java.util.Map) this.A00;
            Number number = (Number) 001.A0W(map, i2);
            int iIntValue2 = number != null ? number.intValue() : iA00;
            if (iIntValue2 != 0) {
                num = iIntValue2 != 1 ? 0Rv.A0N : 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            if (map.isEmpty()) {
                iIntValue2 = iA00;
            } else if (iIntValue2 > 2) {
                iIntValue2 = 2;
            }
            int i3 = mq8.A03;
            Integer num4 = c5038Mfp.A03;
            int iIntValue3 = num4 != null ? num4.intValue() : c5303Mly2.A01;
            DisplayMetrics displayMetricsA0D2 = 7Bs.A0D(c5303Mly2.A02);
            csz.A0a(displayMetricsA0D2);
            boolean z2 = c5303Mly2.A0Y;
            int i4 = mq8.A02;
            float f5 = mq8.A01;
            if (mq8.A07) {
                Float f6 = mq8.A05;
                Float f7 = mq8.A06;
                if (f6 == null || f7 == null) {
                    f2 = mq8.A00;
                    fFloatValue3 = 0.18f;
                    fFloatValue4 = 0.3f;
                } else {
                    f2 = mq8.A00;
                    fFloatValue3 = f6.floatValue();
                    fFloatValue4 = f7.floatValue();
                }
                c4700Ma9 = new C4700Ma9(f2, fFloatValue3, fFloatValue4, f5);
            }
            m48 = new M4D(displayMetricsA0D2, c4700Ma9, num, f5, iA00, i3, iIntValue3, i4, iIntValue2, z2);
        }
        return Collections.singletonList(m48);
    }
}
