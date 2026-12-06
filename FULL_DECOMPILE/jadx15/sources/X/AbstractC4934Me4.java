package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Me4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4934Me4 {
    public static final int A00(Integer num) {
        190.A03(247639);
        return 5W3.A01(18m.A0H()).FZA(num);
    }

    public static final void A01(TextView textView, FbUserSession fbUserSession, Integer num, Integer num2, boolean z) {
        20V r0;
        csz.A0n(textView);
        csz.A0o(fbUserSession);
        190.A03(247639);
        Context contextA08 = 18l.A08(textView);
        switch (num.intValue()) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r0 = 20V.A08;
                break;
            case 3:
            default:
                r0 = 20V.A04;
                break;
            case 4:
                r0 = 20V.A09;
                break;
        }
        float fA04 = AbstractC1600L6t.A04(r0);
        Typeface typefaceA07 = Fv5.A07(contextA08, r0);
        int iFZA = 5W3.A01(18m.A0H()).FZA(num2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        textView.setTypeface(typefaceA07);
        textView.setTextSize(fA04);
        textView.setTextColor(iFZA);
        064.A0M(textView, z);
    }
}
