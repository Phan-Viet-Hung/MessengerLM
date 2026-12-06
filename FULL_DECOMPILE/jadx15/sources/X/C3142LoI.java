package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3142LoI extends 1NX {
    public FbUserSession A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public MOC A03;
    public MOC A04;
    public MOD A05;
    public N1N A06;
    public String A07;
    public String A08;
    public Function0 A09;
    public 5zU A0A;
    public boolean A0B;

    public 1Jx render(2Gk r55) {
        2QO c2734Lhi;
        csz.A0q(r55, 0);
        r55.A09(-1507739628, 0);
        try {
            MLQ mlq = (MLQ) 2Gp.A00(r55, C6557NMf.A02(this, 157), new Object[0]);
            r55.A07();
            r55.A09(-1507739627, 0);
            C5118MhI c5118MhI = (C5118MhI) 4a9.A01(r55, mlq.A04);
            r55.A07();
            r55.A09(-1507739626, 0);
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 156);
            Object[] objArr = 1OA.A00;
            2Vu r11 = Fv5.A0I(r55, c6557NMfA02, objArr);
            r55.A09(-1507739625, 0);
            2Vu r31 = C6566NMo.A04(r55, objArr, 115);
            r55.A09(-1507739624, 0);
            2Vu r10 = C6566NMo.A04(r55, objArr, 114);
            r55.A09(-1507739623, 0);
            2Vu r8 = C6566NMo.A04(r55, objArr, 112);
            r55.A09(-1507739622, 0);
            2Vu r17 = ANR.A0U(r55, C6557NMf.A02(this, 155), objArr);
            r55.A09(-1507739621, 0);
            XLx xLx = (XLx) C6566NMo.A05(r55, new Object[0], 113);
            r55.A07();
            r55.A09(-1507739620, 0);
            2Vw.A00(r55, new C6554NMc(2, r8, r17, this, r31, mlq), new Object[]{this.A07});
            r55.A07();
            r55.A09(-1507739619, 0);
            C6569NMr.A04(r55, r11, this, new Object[]{this.A05}, 38);
            r55.A07();
            r55.A09(504711867, 0);
            C6569NMr.A04(r55, xLx, r10, new Object[]{r10.getValue()}, 39);
            r55.A07();
            2JS r48 = 2JS.A04;
            String str = this.A08;
            2JR r49 = str.length() == 0 ? 2JR.A03 : 2JR.A05;
            20X r7 = 1Rt.A02;
            1Rt r44 = 2H1.A0V(2H1.A08(r7, 100.0f), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            if (this.A0B) {
                c2734Lhi = new 2QO(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A09, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r55, 2132039903), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false);
            } else if (str.length() > 0) {
                MigColorScheme migColorScheme = this.A02;
                csz.A0q(migColorScheme, 1);
                c2734Lhi = new C2734Lhi();
                c2734Lhi.A01 = str;
                c2734Lhi.A00 = migColorScheme;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                1Rt r9 = Fv5.A0Q(r7, 100.0f);
                2RK r6 = 2RK.A0A;
                c2734Lhi = AbstractC5327MmX.A00(r55, 2H1.A0U(2H1.A0A(r9, 1S9.A04(2J6.A0b(r6.textSizeSp), 5)), Fv6.A0u(28)), xLx, null, new C6585NNi(4, xLx, r31, r10, r8, this, c5118MhI, r11), null, L7H.A02(r8, 9), null, 1, ANS.A07(), 2J6.A0b(r6.textSizeSp), false, true, true, false, false, true);
            }
            arrayListA0z.add(c2734Lhi);
            return new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r48, r49, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
