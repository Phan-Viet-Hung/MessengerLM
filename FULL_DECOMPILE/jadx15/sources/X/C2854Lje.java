package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lje, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2854Lje extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public Function0 A03;

    public 1Jx render(2Gk r48) {
        int iA02;
        csz.A0q(r48, 0);
        MigColorScheme migColorScheme = this.A01;
        boolean zA1A = csz.A1A(migColorScheme.FZH(MV8.A00));
        int i = zA1A ? 218103807 : -1907223;
        if (zA1A) {
            Context context = r48.A0D.A0B;
            if (context == null) {
                throw 001.A0P();
            }
            iA02 = 1k7.A02.A02(1k7.A02(context));
        } else {
            iA02 = 0;
        }
        long jA0d = 2J6.A0d(1);
        1PW r4 = r48.A0D.A0E;
        int iA08 = AbstractC1600L6t.A08(r4, 1, jA0d);
        float fA08 = AbstractC1600L6t.A08(r4, 1, 2J6.A03());
        r48.A09(-1673364787, 0);
        try {
            String str = this.A02;
            CharSequence charSequence = (CharSequence) 2Gp.A00(r48, new C6552NMa(this, fA08, 5), new Object[]{str, Float.valueOf(fA08)});
            r48.A07();
            r48.A09(-1673364786, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r48, new SWx(iA02, iA08, i, 1), new Object[]{Integer.valueOf(i), Integer.valueOf(iA02), Integer.valueOf(iA08)});
            2JS r41 = 2JS.A04;
            20X r6 = 1Rt.A02;
            1Rt r36 = L8W.A00(Fv7.A0Z(20Y.A0N(20Y.A02(gradientDrawableA09, 2H1.A0U(Fv5.A0V(r6, 34), Fv5.A0u())), Fv6.A0u(7)), str), this, 13);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new QqW(this.A00, Fv6.A0Q(AbstractC1602L6v.A0b(r6), 2J6.A08()), 0.0f, 2132479400, 0));
            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0C, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            return new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
