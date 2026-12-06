package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2984Llk extends 1NX {
    public FbUserSession A00;
    public ThreadKey A01;
    public MOC A02;
    public Integer A03;
    public Function0 A04;

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        r23.A09(1310544963, 0);
        try {
            2mN r1 = Fv3.A0X("memory_notification_transition_key");
            Fv8.A1L(r1);
            AbstractC1601L6u.A1S(r1, 400);
            2mc.A00(r23, r1);
            r23.A07();
            19I r2 = 19h.A00(131078);
            MOC moc = this.A02;
            String str = moc.A00;
            if (str == null) {
                return null;
            }
            18w r8 = 18w.A00(99851);
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            String str2 = moc.A01;
            String str3 = moc.A02;
            CharSequence charSequenceA08 = str;
            charSequenceA08 = str;
            if (str2 != null && str3 != null) {
                FvI fvI = (FvI) r8.get();
                Context context = r23.A0D.A0B;
                SmX smXA00 = fvI.A00(context, new ViewOnClickListenerC5441Mpw(r23, this, r2, str3, 1), 2QF.A0D, migColorSchemeA0H, 0Rv.A00, (String) null);
                0BZ r9 = Fv7.A0J(context);
                r9.A02(0SF.A0b(str, " "));
                r9.A04(smXA00, 33);
                charSequenceA08 = Fv8.A08(r9, str2);
            }
            20X r10 = 1Rt.A02;
            2QH r7 = 2QH.A03;
            1Rt r11 = 2H1.A02(2H1.A0x(r10, (1S9) null, (1S9) null, (1S9) null, 1S9.A07(r7), (1S9) null, 1S9.A07(r7), 1S9.A07(r7)));
            1PS r12 = r23.A0D;
            1Rt r13 = 2QR.A01(4bK.A01(r12, r11, "memory_notification_transition_key"), C6615NOm.A04(r2, this, 163));
            ArrayList arrayListA0z = 001.A0z();
            2Qm r3 = Fv3.A0h(r12, migColorSchemeA0H, 0);
            r3.A2T(charSequenceA08);
            r3.A25();
            r3.A2B();
            r3.A26();
            7Bt.A1M(r3, arrayListA0z);
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
