package X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3238Lpq extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;

    public C3238Lpq(FbUserSession fbUserSession, 1Rt r3) {
        this.A00 = fbUserSession;
        this.A01 = r3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r11) {
        csz.A0q(r11, 0);
        18w r8 = 18w.A00(98455);
        FvI fvI = (FvI) 190.A03(99851);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        MobileConfigUnsafeContext mobileConfigUnsafeContextA09 = 1B2.A09();
        String strDA0 = mobileConfigUnsafeContextA09.DA0(36884126871258638L, 18j.A00(1334));
        csz.A0a(strDA0);
        String strDA1 = mobileConfigUnsafeContextA09.DA0(36884126871193101L, "Learn more");
        csz.A0a(strDA1);
        1PS r4 = r11.A0D;
        Context context = r4.A0B;
        SmX smXA01 = fvI.A01(context, new HFb(r8, this, 51), migColorSchemeA0H);
        0BZ r1 = Fv7.A0J(context);
        r1.A02(strDA0);
        r1.A04(smXA01, 33);
        SpannableString spannableStringA08 = Fv8.A08(r1, strDA1);
        20X r2 = this.A01;
        if (r2 == null) {
            r2 = 1Rt.A02;
        }
        return new 7FB(4bK.A01(r4, r2, "ai_disclosure"), 2Qs.A02, spannableStringA08, 0Rv.A0u, 0Rv.A0f, Integer.MAX_VALUE, false);
    }
}
