package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.facebook.fds.text.FDSText;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lfx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2626Lfx extends 1NX {
    public StatusElementModel.StatusLocationElementModel A00;

    public 1Jx render(2Gk r35) {
        csz.A0q(r35, 0);
        String strA0b = 0SF.A0b("📍 ", this.A00.A04);
        4MF r3 = 4MF.A00((4sq) null);
        Context context = r35.A0D.A0B;
        Typeface typefaceA04 = 6jp.A04(context, r3, MEL.HEADLINE4);
        if (typefaceA04 == null) {
            typefaceA04 = Typeface.DEFAULT;
        }
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
        r35.A09(-1177869936, 0);
        try {
            int iA03 = Fv8.A03(r35, new C6553NMb(displayMetricsA0D, typefaceA04, strA0b, 11), new Object[]{strA0b});
            2JS r25 = 2JS.A04;
            2JR r26 = 2JR.A03;
            20X r4 = 1Rt.A02;
            1Rt r20 = 20Y.A0B(20Y.A0c(20Y.A0S(r4, "StatusBubbleLocationElement"), false));
            ArrayList arrayListA0z = 001.A0z();
            5Hc r30 = 5Hc.A0K;
            arrayListA0z.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A06((AbstractC1610L7d) L78.A00.A0Q(Fv5.A06(iA03)).A0F(null, 2H1.A01(r4)), Fv6.A0o()).A0K(), r30, null, new C2496Ld7(TextUtils.TruncateAt.END, null, 2Qs.A02, null, "..", null, 3, 516007, 0L, false, false), strA0b));
            return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
