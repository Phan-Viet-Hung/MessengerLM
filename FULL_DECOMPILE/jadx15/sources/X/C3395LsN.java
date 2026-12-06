package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3395LsN extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public C2404LbR A02;
    public MigColorScheme A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    public static final MDG A03(C2404LbR c2404LbR) {
        5Yo r1 = c2404LbR.A02.A00;
        if (r1.A01) {
            return MDG.A03;
        }
        return r1.A00 > 0 ? MDG.A04 : MDG.A02;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0174  */
    public 1Jx render(2Gk r62) {
        int i;
        int i2;
        String strA0y;
        csz.A0q(r62, 0);
        r62.A09(-76915908, 0);
        try {
            Function1 function1A02 = C6614NOl.A02(r62, this, 157);
            boolean z = this.A05;
            1Rt r9 = AbstractC1601L6u.A0T(this.A01, z ? 206 : 136);
            boolean z2 = (z && this.A06) ? false : true;
            MigColorScheme migColorScheme = this.A03;
            if (z2) {
                Uvi uviA03 = Uvi.A03();
                C2404LbR c2404LbR = this.A02;
                String strA0v = HqA.A0v(c2404LbR.A02.A01);
                if (strA0v == null) {
                    strA0v = "";
                }
                String strA05 = uviA03.A05(strA0v);
                csz.A0p(strA05);
                int iOrdinal = A03(c2404LbR).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        strA0y = 2ZT.A0J(r62, strA05, 2132030332);
                    } else {
                        i2 = 2132030325;
                    }
                    r9 = 20Y.A0T(Fv7.A0a(r9, strA0y), function1A02);
                } else {
                    i2 = 2132030324;
                }
                strA0y = Fv5.A0y(r62, strA05, 2ZT.A0I(r62, i2), 2132030333);
                r9 = 20Y.A0T(Fv7.A0a(r9, strA0y), function1A02);
            }
            FbUserSession fbUserSession = this.A00;
            C2404LbR c2404LbR2 = this.A02;
            Function1 function1 = this.A04;
            2JS r45 = 2JS.A04;
            2JR r56 = z ? 2JR.A05 : 2JR.A06;
            1S9 r52 = Fv5.A0t();
            20X r14 = 1Rt.A02;
            1Rt r51 = 2H1.A0s(AbstractC1601L6u.A0T(r14, z ? 206 : 136), 1S9.A06(z ? 2J6.A0E() : 2J6.A0G()), 1S9.A06(z ? 2J6.A0E() : 2J6.A0G()), Fv5.A0l());
            ArrayList arrayListA0z = 001.A0z();
            2sW r21 = MV5.A00;
            7da r5 = c2404LbR2.A02;
            User user = r5.A01;
            5Yo r7 = r5.A00;
            MDG mdgA03 = A03(c2404LbR2);
            ArrayList arrayListA10 = Fv5.A10(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, r21, 2sZ.A02, mdgA03.badgeType, 2qm.A09, 2sY.A05, migColorScheme, user.A0p, (PicSquare) null, (5WY) null, mdgA03 == MDG.A04 ? Long.valueOf(r7.A00) : null, HqA.A0v(user), "ActiveNowStoryCard", (int[]) null, 0, false, true, false), arrayListA0z);
            20V r25 = 20V.A03;
            String strA0v2 = HqA.A0v(c2404LbR2.A02.A01);
            if (strA0v2 == null) {
                strA0v2 = "";
            }
            2QF r23 = 2QF.A0B;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            5dD r18 = 1VA.A03;
            2QN r22 = 2QN.A04;
            arrayListA10.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r22, r23, (5Dq) null, r25, migColorScheme, (4Yd) null, (4Yc) null, strA0v2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false));
            int iOrdinal2 = A03(c2404LbR2).ordinal();
            if (iOrdinal2 != 0) {
                i = iOrdinal2 == 1 ? 2132030325 : 2132030324;
                arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
                if (z) {
                    1Rt r3 = ANS.A0P(2H1.A02(r14), 2J6.A0G());
                    csz.A0g(function1);
                    C2928Lkq c2928Lkq = new C2928Lkq();
                    c2928Lkq.A00 = fbUserSession;
                    c2928Lkq.A03 = migColorScheme;
                    c2928Lkq.A02 = c2404LbR2;
                    c2928Lkq.A04 = function1;
                    c2928Lkq.A01 = r3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2928Lkq);
                }
                return new GVb(new 2IP(r51, r52, (1S9) null, (2JS) null, r45, r56, (5tT) null, (String) null, arrayListA0z, false), r9, migColorScheme, true);
            }
            arrayListA10.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r22, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r62, i), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false));
            arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
            if (z) {
                1Rt r4 = ANS.A0P(2H1.A02(r14), 2J6.A0G());
                csz.A0g(function1);
                C2928Lkq c2928Lkq2 = new C2928Lkq();
                c2928Lkq2.A00 = fbUserSession;
                c2928Lkq2.A03 = migColorScheme;
                c2928Lkq2.A02 = c2404LbR2;
                c2928Lkq2.A04 = function1;
                c2928Lkq2.A01 = r4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2928Lkq2);
            }
            return new GVb(new 2IP(r51, r52, (1S9) null, (2JS) null, r45, r56, (5tT) null, (String) null, arrayListA0z, false), r9, migColorScheme, true);
        } catch (Throwable th) {
            r62.A07();
            throw th;
        }
    }
}
