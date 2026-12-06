package X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Arrays;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3326LrG extends 1NX {
    public static final long A04 = 2J6.A0d(35);
    public FbUserSession A00;
    public MWn A01;
    public LDP A02;
    public MigColorScheme A03;

    /* JADX WARN: Code duplicated, block: B:10:0x00ec  */
    public 1Jx render(2Gk r60) {
        boolean z;
        csz.A0q(r60, 0);
        190.A03(247418);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        MWn mWn = this.A01;
        boolean zA1Q = 18m.A1Q(fbUserSession, migColorScheme);
        csz.A0q(mWn, 2);
        MLU mlu = new MLU();
        mlu.A00 = fbUserSession;
        mlu.A04 = migColorScheme;
        mlu.A02 = mWn;
        1i4 r1 = 1i4.A3w;
        C2406LbT c2406LbT = new C2406LbT();
        c2406LbT.A00 = 2132024511;
        c2406LbT.A02 = zA1Q;
        c2406LbT.A01 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1i4 r2 = 1i4.A3v;
        C2406LbT c2406LbT2 = new C2406LbT();
        c2406LbT2.A00 = 2132019592;
        c2406LbT2.A02 = false;
        c2406LbT2.A01 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        mlu.A05 = Arrays.asList(c2406LbT, c2406LbT2);
        mlu.A03 = (UtS) 190.A03(100006);
        mlu.A01 = 4HX.A0I();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r60.A09(283686562, 0);
        try {
            LDP ldp = this.A02;
            C2512LdN c2512LdN = (C2512LdN) 4a9.A01(r60, ldp.A0N);
            r60.A07();
            String str = c2512LdN.A02;
            String str2 = c2512LdN.A01;
            boolean z2 = c2512LdN.A05;
            2JR r54 = 2JR.A06;
            20X r4 = 1Rt.A02;
            1PS r3 = r60.A0D;
            9BM r11 = 1Oi.A01(r3);
            r11.A02(4MF.A01(r3).A08(4MH.A0l));
            2J8 r5 = 2J8.A02;
            2QH r16 = 2QH.A05;
            r11.A06(r5, ANR.A01(r16));
            1Rt r6 = 2QL.A00(r11.A01(), r4);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r49 = 2H1.A03(2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null), 18k.A0J(AbstractC1600L6t.A0U(ldp.A05), 72620934837240200L));
            ArrayList arrayListA0z = 001.A0z();
            NIU niuA14 = AbstractC1600L6t.A14(mWn, 49);
            NIY niyA13 = AbstractC1600L6t.A13(mWn, 16);
            if (str != null && str.length() != 0) {
                z = z2 ? false : true;
            }
            C2997Llx c2997Llx = new C2997Llx();
            c2997Llx.A00 = fbUserSession;
            c2997Llx.A02 = migColorScheme;
            c2997Llx.A03 = niuA14;
            c2997Llx.A04 = niyA13;
            c2997Llx.A01 = mlu;
            c2997Llx.A05 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2997Llx);
            String str3 = c2512LdN.A03;
            if (str3 != null) {
                20V r29 = 20V.A0D;
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0V(2H1.A0H(r4, 1S9.A07(2QH.A04)), 1S9.A07(r16)), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, r29, migColorScheme, (4Yd) null, (4Yc) null, str3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, zA1Q, false, zA1Q, false, false, false, false));
            }
            if ((str == null || str.length() == 0) && str2 == null) {
                1Rt r0 = Fv6.A0X(r4, 2ZT.A0C(r60, 2132410485));
                2JS r20 = 2JS.A04;
                2JR r21 = 2JR.A03;
                1Rt r17 = 2QL.A0Q(r0, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new C3673Lwt(new ed4((Uri) null, ImageView.ScaleType.FIT_CENTER, Fv4.A0S(r4, 2ZT.A02(r60)), 2131951884, (Integer) null, (Integer) null)));
                arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r20, r21, (5tT) null, (String) null, arrayListA0z2, false));
            } else {
                1Rt r26 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
                NNQ nnq = new NNQ(this, c2512LdN, str2, str, 0, z2);
                long jA07 = ANS.A07();
                arrayListA0z.add(AbstractC5327MmX.A04(r60, r26, nnq, jA07, jA07));
            }
            return new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r60.A07();
            throw th;
        }
    }
}
