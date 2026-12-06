package X;

import android.text.Editable;
import android.util.DisplayMetrics;
import app.hushmessenger.extension.TonePalette;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N0n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6065N0n implements 5uL {
    public final int $t;
    public final Object A00;

    public C6065N0n(C5303Mly c5303Mly, int i) {
        this.$t = i;
        this.A00 = c5303Mly;
    }

    public final List AeJ(C5038Mfp c5038Mfp) {
        Object obj;
        Object m4b;
        switch (this.$t) {
            case 0:
                Integer num = ((C5303Mly) this.A00).A07;
                C1699LAp c1699LAp = new C1699LAp(-256);
                c1699LAp.A00 = num;
                obj = c1699LAp;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                C5303Mly c5303Mly = (C5303Mly) this.A00;
                int i = c5303Mly.A00;
                if (i == -1) {
                    i = c5303Mly.A01;
                }
                LBB lbb = new LBB();
                lbb.A00 = i;
                lbb.A01 = 2;
                lbb.A02 = 16;
                obj = lbb;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(c5038Mfp, 0);
                C5303Mly c5303Mly2 = (C5303Mly) this.A00;
                Matcher matcher = C5303Mly.A01(c5303Mly2, "\\[(?:[^\\]]+)\\]\\(([^()]*(?:\\([^()]*\\)[^()]*)*)\\)", 0).matcher(C5038Mfp.A00(c5038Mfp));
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    if (strGroup.length() != 0) {
                        String strA00 = C5303Mly.A00(strGroup);
                        if (strA00.length() != 0) {
                            Integer num2 = c5303Mly2.A08;
                            InterfaceC6708NSc interfaceC6708NSc = c5303Mly2.A03;
                            C1703LAt c1703LAt = new C1703LAt();
                            LBL lbl = new LBL(interfaceC6708NSc, num2, strA00, true, false);
                            c1703LAt.A00 = lbl;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Object obj2 = c1703LAt;
                            if (!c5303Mly2.A0e) {
                                obj2 = lbl;
                            }
                            return Collections.singletonList(obj2);
                        }
                    }
                }
                return QJa.A00;
            case 3:
                csz.A0n(c5038Mfp);
                Editable editable = c5038Mfp.A02;
                int i2 = c5038Mfp.A01;
                int i3 = c5038Mfp.A00;
                int iA00 = AbstractC4989Mey.A00(editable, i2, i3);
                Integer num3 = c5038Mfp.A03;
                int iIntValue = num3 != null ? num3.intValue() : ((C5303Mly) this.A00).A01;
                C5303Mly c5303Mly3 = (C5303Mly) this.A00;
                DisplayMetrics displayMetricsA0D = 7Bs.A0D(c5303Mly3.A02);
                csz.A0a(displayMetricsA0D);
                MQ8 mq8 = c5303Mly3.A04;
                m4b = new M4A(editable, displayMetricsA0D, mq8.A01, iA00, i2, i3, iIntValue, mq8.A03, mq8.A02, mq8.A09, c5303Mly3.A0Y);
                return Collections.singletonList(m4b);
            case 4:
                csz.A0q(c5038Mfp, 0);
                Editable editable2 = c5038Mfp.A02;
                int i4 = c5038Mfp.A01;
                int i5 = c5038Mfp.A00;
                Integer num4 = c5038Mfp.A03;
                int iIntValue2 = num4 != null ? num4.intValue() : ((C5303Mly) this.A00).A01;
                DisplayMetrics displayMetricsA0D2 = 7Bs.A0D(((C5303Mly) this.A00).A02);
                csz.A0a(displayMetricsA0D2);
                m4b = new M4B(editable2, displayMetricsA0D2, 0, i4, i5, iIntValue2);
                return Collections.singletonList(m4b);
            default:
                csz.A0q(c5038Mfp, 0);
                m4b = new LBL(null, ((C5303Mly) this.A00).A08, C5303Mly.A00(C5038Mfp.A00(c5038Mfp)), true, false);
                return Collections.singletonList(m4b);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        m4b = obj;
        return Collections.singletonList(m4b);
    }
}
