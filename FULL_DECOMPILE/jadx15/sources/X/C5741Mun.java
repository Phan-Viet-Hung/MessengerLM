package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mun, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5741Mun implements 9B0 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ 1PX A02;
    public final /* synthetic */ 2np A03;
    public final /* synthetic */ H2J A04;
    public final /* synthetic */ C3136LoC A05;
    public final /* synthetic */ boolean A06;

    public C5741Mun(1PX r1, 2np r2, H2J h2j, C3136LoC c3136LoC, int i, int i2, boolean z) {
        this.A05 = c3136LoC;
        this.A02 = r1;
        this.A04 = h2j;
        this.A06 = z;
        this.A00 = i;
        this.A03 = r2;
        this.A01 = i2;
    }

    public final void F3j(View view, int i) {
        int i2;
        int iMax;
        if (i == 1) {
            C3136LoC c3136LoC = this.A05;
            boolean z = c3136LoC.A0A;
            1PX r1 = this.A02;
            if (z) {
                Fv4.A1G(r1, 0.0f);
                H2J h2j = this.A04;
                if (this.A06) {
                    iMax = Math.max(AbstractC1602L6v.A0C(this.A03), this.A01);
                } else {
                    iMax = 0;
                }
                AP7 ap7 = h2j.A00;
                if (ap7 != null) {
                    ap7.scrollTo(iMax, 0);
                    return;
                }
                return;
            }
            int iA01 = 20T.A01(AbstractC1602L6v.A05(r1));
            List list = c3136LoC.A06;
            int i3 = this.A00;
            csz.A0o(list);
            if (iA01 > 0 && !list.isEmpty()) {
                Iterator it = list.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = iA01;
                        break;
                    }
                    int iA03 = 18m.A03(it) - i3;
                    if (iA03 < 0) {
                        iA03 = 0;
                    }
                    i2 = i4 + iA03;
                    if (iA01 < i2 && iA03 > 0) {
                        if ((iA01 - i4) / iA03 >= 0.3f) {
                            break;
                        }
                        i2 = i4;
                        break;
                    }
                    i4 = i2;
                }
            } else {
                i2 = 0;
            }
            if (i2 != iA01) {
                H2J h2j2 = this.A04;
                int iMax2 = Math.max(AbstractC1602L6v.A0C(this.A03), this.A01);
                boolean z2 = this.A06;
                if (iMax2 < 0) {
                    iMax2 = 0;
                }
                if (i2 < 0) {
                    i2 = 0;
                } else if (i2 > iMax2) {
                    i2 = iMax2;
                }
                if (z2) {
                    i2 = iMax2 - i2;
                }
                AP7 ap8 = h2j2.A00;
                if (ap8 != null) {
                    ap8.smoothScrollTo(i2, 0);
                }
            }
        }
    }
}
