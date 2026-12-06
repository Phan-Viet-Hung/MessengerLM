package X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lo9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3133Lo9 extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public 1Rt A02;
    public MigColorScheme A03;
    public Integer A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;

    public 1Jx render(2Gk r56) {
        csz.A0q(r56, 0);
        MigColorScheme migColorScheme = this.A03;
        5W3 r5 = 5W3.A01(migColorScheme);
        1Rt r13 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        2JS r9 = 2JS.A04;
        1Rt r44 = 2QR.A07(20Y.A0T(this.A02, new FzH(this, 78)), new FzH(this, 79), 0.0f, 0.0f);
        ArrayList arrayListA0z2 = 001.A0z();
        String strA00 = StringLocaleUtil.A00(2ZT.A0I(r56, 2132033727), new Object[]{this.A05});
        20V r24 = 20V.A09;
        2QF r22 = 2QF.A0A;
        20X r2 = 1Rt.A02;
        arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 20Y.A0S(2QL.A0R(r2, r9), "ai_bot_composer_start_text"), (2Qs) null, 2QN.A04, r22, (5Dq) null, r24, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        arrayListA0z.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r9, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (this.A0A) {
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r17 = 2QL.A07(Fv5.A0b(2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null), r56, 2132410377), 1.0f);
            1Rt r8 = Fv6.A0O(2H1.A0I(2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null), Fv8.A0l()), 2ZT.A04(r56));
            GZE gze = new GZE(ImageView.ScaleType.CENTER, this.A00, r17, 20V.A0C, migColorScheme, new Fws(this, 135), new Fws(this, 136), r5.FZA(0Rv.A0m), false, true, false);
            Integer num = this.A04;
            arrayListA0z.add(new FyD(gze, r8, Integer.valueOf(num != null ? num.intValue() : r5.FZA(0Rv.A0M)), 2132410370));
        }
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
