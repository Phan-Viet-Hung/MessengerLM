package X;

import android.view.animation.DecelerateInterpolator;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2798Lik extends 1NX {
    public 1Rt A00;
    public C3939M5e A01;
    public Function1 A02;

    public 1Jx render(2Gk r25) {
        Object c3291Lqh;
        C3936M5b c3936M5b;
        ImagineSuggestion imagineSuggestion;
        csz.A0q(r25, 0);
        r25.A09(-1388698710, 0);
        try {
            2Vu r20 = C6564NMm.A01(r25, 19);
            r25.A09(-1388698709, 0);
            2np r12 = C6564NMm.A00(r25, 18);
            NRY nry = this.A01.A00;
            r25.A09(-1388698708, 0);
            List listA13 = Fv7.A13(r25, C6571NMt.A02(r25, nry, this, 111), new Object[]{nry});
            boolean z = nry instanceof N4U;
            boolean z2 = !z;
            int size = listA13.size();
            String strA0N = 002.A0N("suggestion_transition_key", r20.getValue());
            String strA0V = size > 0 ? 0SF.A0V("suggestion_transition_key", (Fv7.A04(r20) + 1) % size) : null;
            r25.A09(-1388698707, 0);
            2mN r7 = 1QY.A08(new String[]{strA0N, strA0V});
            float fA01 = Fv6.A01(r7, 2ae.A00);
            r7.A02(fA01);
            Fv3.A1F(new DecelerateInterpolator(), r7, 750);
            2mc.A00(r25, r7);
            r25.A07();
            r25.A09(-1388698706, 0);
            2Vw.A00(r25, new YTB(listA13, r12, r20, size, 2, z2), new Object[]{Boolean.valueOf(z2), Integer.valueOf(size)});
            r25.A07();
            1Rt r14 = 2QR.A06(2QL.A0Q(2H1.A02(this.A00), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), C6613NOk.A04(r12, 54), fA01, fA01);
            2JR r19 = 2JR.A03;
            2JS r18 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            int iA04 = Fv7.A04(r20);
            if (!z) {
                if (iA04 >= 0 && iA04 <= size - 1 && (c3936M5b = (C3936M5b) listA13.get(iA04)) != null && (imagineSuggestion = c3936M5b.A01) != null) {
                    1Rt r5 = 4bK.A01(r25.A0D, 1Rt.A02, strA0N);
                    int i = ((AbstractC4684MZl) c3936M5b).A00;
                    Function1 function1 = this.A02;
                    csz.A0q(function1, 2);
                    C2884Lk8 c2884Lk8 = new C2884Lk8();
                    c2884Lk8.A02 = imagineSuggestion;
                    c2884Lk8.A00 = i;
                    c2884Lk8.A03 = function1;
                    c2884Lk8.A01 = r5;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3291Lqh = c2884Lk8;
                }
                return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
            }
            c3291Lqh = new C3291Lqh(AbstractC1604L6x.A0I(1Rt.A02, 40.0f, 1.0f), C6218N6w.A00, false);
            arrayListA0z.add(c3291Lqh);
            return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
