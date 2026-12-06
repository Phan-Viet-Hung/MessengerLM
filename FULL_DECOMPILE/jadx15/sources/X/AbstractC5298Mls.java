package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5298Mls {
    public static final CallerContext A00;
    public static final 1cg A01;

    static {
        1cf r1 = new 1cf();
        r1.A01 = 001.A0L();
        r1.A00 = 001.A0M();
        A01 = r1.A00();
        A00 = CallerContext.A0A("WatchPartyTeamLogo");
    }

    public static final 8f0 A00(CallerContext callerContext, 8f6 r9, 65P r10, 9A6 r11, String str, String str2, float f, float f2) {
        csz.A0o(str);
        8f2 r3 = AbstractC1601L6u.A0J(r10);
        Fv4.A1B(r3, str, (java.util.Map) null);
        int iA02 = Fv4.A02(r10, f);
        int iA03 = Fv4.A02(r10, f2);
        2Qr r5 = new 2Qr(2Qp.A0i);
        r5.A0O = new 8ve(iA02, iA03, 2048.0f, 0.6666667f);
        r5.A08(2Qt.A05);
        r5.A0M = r9;
        r5.A06(r11);
        r5.A0F = 2Qt.A09;
        ANS.A1A(r3, r5);
        r3.A28(callerContext);
        r3.A0f(f);
        r3.A0S(f2);
        r3.A0I();
        r3.A11(2);
        r3.A1q(str2);
        return Fv5.A0C(r3);
    }

    public static final 8f0 A01(65P r4, MigColorScheme migColorScheme, String str, float f) {
        csz.A0g(migColorScheme);
        int iFZ9 = migColorScheme.FZ9(1gz.A0I);
        9A6 r3 = Fv3.A0Z();
        AbstractC1602L6v.A1C(r3, iFZ9);
        return A00(A00, null, r4, r3, str, "watch_party_team_logo", f, f);
    }

    public static final String A02(MigColorScheme migColorScheme, String str, String str2) {
        csz.A0f(migColorScheme);
        if (str == null || QJX.A19(str)) {
            str = null;
        }
        return (!001.A1V(migColorScheme.FZH(A01)) || str2 == null || QJX.A19(str2)) ? str : str2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:45:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x001e A[SYNTHETIC] */
    public static final boolean A03(List list, List list2) {
        Iterator it;
        C2444LcB c2444LcB;
        String str;
        boolean zA1Q = 18m.A1Q(list, list2);
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            if (list instanceof Collection) {
            }
            it = list.iterator();
            while (it.hasNext()) {
                c2444LcB = (C2444LcB) it.next();
                if (c2444LcB.A02 == U6T.A02) {
                    str = c2444LcB.A0I;
                    String str2 = c2444LcB.A0J;
                    if (str == null) {
                    }
                }
            }
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            C2453LcK c2453LcK = (C2453LcK) it2.next();
            String str3 = c2453LcK.A04;
            String str4 = c2453LcK.A05;
            if ((str3 == null || QJX.A19(str3)) && (str4 == null || QJX.A19(str4))) {
            }
        }
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                c2444LcB = (C2444LcB) it.next();
                if (c2444LcB.A02 == U6T.A02) {
                    str = c2444LcB.A0I;
                    String str5 = c2444LcB.A0J;
                    if ((str == null && !QJX.A19(str)) || (str5 != null && !QJX.A19(str5))) {
                        String str6 = c2444LcB.A0A;
                        String str7 = c2444LcB.A0B;
                        if ((str6 == null || QJX.A19(str6)) && (str7 == null || QJX.A19(str7))) {
                        }
                    }
                }
            }
        }
        return false;
        return zA1Q;
    }
}
