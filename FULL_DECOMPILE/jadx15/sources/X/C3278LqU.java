package X;

import com.facebook.presence.status.data.activity.model.StatusActivityModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LqU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3278LqU extends 1NX {
    public final Function1 A00;
    public final boolean A01;
    public final Fuk A02;

    public C3278LqU(Function1 function1, Fuk fuk, boolean z) {
        csz.A0o(fuk);
        this.A01 = z;
        this.A02 = fuk;
        this.A00 = function1;
    }

    public 1Jx render(2Gk r55) {
        csz.A0q(r55, 0);
        r55.A09(278287666, 0);
        try {
            C2494Ld2 c2494Ld2 = (C2494Ld2) 4a9.A01(r55, this.A02);
            r55.A07();
            r55.A09(278287667, 0);
            62i r17 = AbstractC1601L6u.A0b(r55);
            r55.A09(278287668, 0);
            Function1 function1A0r = Fv4.A0r(r55, C6611NOi.A03(this, 40));
            float f = this.A01 ? 60.0f : 89.0f;
            String str = c2494Ld2.A00;
            int i = -1;
            if (str != null) {
                Iterator it = c2494Ld2.A01.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (str.equals(((StatusActivityModel) it.next()).A02)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            20X r4 = 1Rt.A02;
            long jA03 = Fv3.A03(f);
            1Rt r24 = 2H1.A0C(2H1.A0A(2H1.A09(r4, jA03), jA03), jA03);
            long jA0U = 2J6.A0U();
            8ej r20 = 8ei.A00(r55, (1S9) null, Fv6.A0t(), 1S9.A06(jA0U), 1S9.A06(jA0U));
            L7X l7xA00 = L7X.A00(r17, i, 20);
            long jA07 = ANS.A07();
            6C6 r19 = 8et.A0U;
            1PS r7 = r55.A0D;
            04s r2 = r7.A03.A01;
            XTE xte = r2.A06;
            boolean z = r2.A0O;
            boolean z2 = r2.A0g;
            Integer num = 0Rv.A00;
            8ek r6 = Fv3.A0b(r7);
            8ek.A05(r6, c2494Ld2.A01, L82.A01(19), new L95(11, c2494Ld2, function1A0r, this));
            return new 8er(r19, r20, (5yA) null, (9S6) null, (2Cj) null, r24, (2rI) null, (5pK) null, 9Pv.A07(r7, xte, AbstractC1601L6u.A03(r7, 1, jA07), z, z2), r6.A01, r17, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, l7xA00, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
