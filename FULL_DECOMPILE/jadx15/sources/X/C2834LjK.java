package X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LjK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2834LjK extends 1NX {
    public FbUserSession A00;
    public ThreadKey A01;
    public MOD A02;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        FvI fvI = (FvI) 190.A03(99851);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        19I r2 = 19h.A00(131078);
        1PS r6 = r21.A0D;
        Context context = r6.A0B;
        2QF r5 = 2QF.A0B;
        SmX smXA00 = fvI.A00(context, new HFd(24, r21, r2, this), r5, migColorSchemeA0H, 0Rv.A00, (String) null);
        0BZ r9 = Fv7.A0J(context);
        MOD mod = this.A02;
        r9.A02(0SF.A0b(mod.A00, " "));
        r9.A04(smXA00, 33);
        SpannableString spannableStringA08 = Fv8.A08(r9, mod.A01);
        20X r10 = 1Rt.A02;
        2QH r0 = 2QH.A03;
        1Rt r11 = 2QR.A01(4bK.A01(r6, 2H1.A02(2H1.A0x(r10, (1S9) null, (1S9) null, (1S9) null, 1S9.A07(r0), (1S9) null, 1S9.A07(r0), 1S9.A07(r0))), "p13n_transition_key"), new FxY(r2, this, 28));
        ArrayList arrayListA0z = 001.A0z();
        2Qm r1 = Fv3.A0h(r6, migColorSchemeA0H, 0);
        r1.A2T(spannableStringA08);
        r1.A2P(2Qs.A08);
        r1.A2B();
        r1.A2Q(r5);
        7Bt.A1M(r1, arrayListA0z);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
