package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Llt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2993Llt extends 1NX {
    public FbUserSession A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public List A05;

    public 1Jx render(2Gk r70) {
        20X r22 = Fv3.A0S(r70, 0);
        1Rt r59 = 2H1.A0U(r22, Fv5.A0l());
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r70, 2132026191);
        20V r36 = 20V.A03;
        2QF r34 = 2QF.A0D;
        MigColorScheme migColorScheme = this.A02;
        ArrayList arrayListA10 = Fv5.A10(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r34, (5Dq) null, r36, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false), arrayListA0z);
        long jA07 = ANS.A07();
        6C6 r24 = 8et.A0U;
        1PS r9 = r70.A0D;
        04s r1 = r9.A03.A01;
        boolean z = r1.A0O;
        XTE xte = r1.A06;
        boolean z2 = r1.A0g;
        Integer num = 0Rv.A00;
        C5727MuZ c5727MuZ = new C5727MuZ(r9);
        List<C2436Lbx> list = this.A05;
        if (list != null) {
            for (C2436Lbx c2436Lbx : list) {
                String str = c2436Lbx.A03;
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme2 = this.A02;
                String str2 = this.A03;
                String str3 = this.A04;
                ThreadKey threadKey = this.A01;
                csz.A0q(fbUserSession, 0);
                C4349MLu c4349MLu = new C4349MLu();
                c4349MLu.A00 = fbUserSession;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                18m.A19(migColorScheme2, str2, str3);
                C3539Lui c3539Lui = new C3539Lui();
                c3539Lui.A00 = fbUserSession;
                c3539Lui.A01 = c2436Lbx;
                c3539Lui.A04 = migColorScheme2;
                c3539Lui.A05 = str2;
                c3539Lui.A06 = str3;
                c3539Lui.A03 = threadKey;
                c3539Lui.A02 = c4349MLu;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5727MuZ.A00(c3539Lui, c5727MuZ, str, false, false);
            }
        }
        arrayListA10.add(new 8er(r24, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A01(r9, xte, AbstractC1601L6u.A03(r9, 1, jA07), z, z2), c5727MuZ.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        arrayListA0z.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
        return new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
