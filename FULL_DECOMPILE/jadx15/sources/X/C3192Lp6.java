package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3192Lp6 extends 1NX {
    public float A00;
    public FbUserSession A01;
    public MontageBucketPreview A02;
    public MigColorScheme A03;
    public C5326MmW A04;
    public Ld3 A05;
    public User A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public fum A0I;
    public fum A0J;
    public Fuk A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    public 1Jx render(2Gk r70) {
        List list;
        Ld3 ld3;
        User user;
        String str;
        Function1 function1A03;
        Object c3620Lw1;
        User user2;
        csz.A0q(r70, 0);
        r70.A09(-438799970, 0);
        try {
            C2447LcE c2447LcE = (C2447LcE) 4a9.A01(r70, this.A0K);
            r70.A07();
            Function1 function1 = null;
            if (c2447LcE == null || (list = c2447LcE.A01) == null) {
                list = QJa.A00;
            }
            r70.A09(-438799969, 0);
            L7B l7bA06 = L7B.A06(91);
            Object[] objArr = 1OA.A00;
            2Vu r23 = ANR.A0U(r70, l7bA06, objArr);
            r70.A09(-438799968, 0);
            2Vu r18 = ANR.A0U(r70, L7B.A06(92), objArr);
            Object value = r23.getValue();
            boolean zA1X = 4HX.A1X(r18);
            String str2 = this.A07;
            C2451LcI c2451LcI = null;
            obj = null;
            Object obj = null;
            if (!list.isEmpty()) {
                if (!zA1X && list.size() > 1) {
                    for (Object obj2 : list) {
                        if (csz.areEqual(((C2451LcI) obj2).A02, str2)) {
                            obj = obj2;
                            break;
                        }
                    }
                } else {
                    for (Object obj3 : list) {
                        if (csz.areEqual(((C2451LcI) obj3).A02, value)) {
                            obj = obj3;
                            break;
                        }
                    }
                }
                c2451LcI = (C2451LcI) obj;
                if (c2451LcI == null) {
                    c2451LcI = (C2451LcI) QJb.A0z(list);
                }
            }
            boolean z = list.size() > 1;
            r70.A09(-438799967, 0);
            2Vw.A00(r70, new NLK(7, r23, r18, c2451LcI, this, z), new Object[]{list, Boolean.valueOf(z), c2451LcI != null ? c2451LcI.A02 : null});
            r70.A07();
            if (c2451LcI != null) {
                if (c2447LcE == null || (user2 = c2447LcE.A00) == null) {
                    user2 = this.A05.A02;
                }
                ld3 = new Ld3(this.A05.A00, c2451LcI.A00, user2, c2451LcI.A01, c2451LcI.A03);
            } else {
                ld3 = this.A05;
            }
            if (c2447LcE != null) {
                User user3 = c2447LcE.A00;
                user = user3;
                if (user3 == null) {
                    user = this.A06;
                }
            } else {
                user = this.A06;
            }
            1Rt r59 = 2QR.A04(20Y.A0c(1Rt.A02, false), C6611NOi.A03(this, 107));
            ArrayList arrayListA0z = 001.A0z();
            MigColorScheme migColorScheme = this.A03;
            User user4 = ld3.A02;
            FbUserSession fbUserSession = this.A01;
            Long l = ld3.A03;
            MontageBucketPreview montageBucketPreview = ld3.A00;
            boolean z2 = ld3.A04;
            if (c2451LcI == null || (str = c2451LcI.A02) == null) {
                str = str2;
            }
            C6559NMh c6559NMhA02 = z2 ? C6559NMh.A02(this, 168) : null;
            boolean z3 = this.A0N;
            boolean z4 = this.A0O;
            MontageBucketPreview montageBucketPreview2 = this.A02;
            C1664L9f c1664L9f = new C1664L9f(this, c2451LcI, 63);
            C6559NMh c6559NMhA03 = C6559NMh.A02(this, 169);
            L7G l7gA03 = L7G.A03(this, 0);
            C6611NOi c6611NOiA03 = C6611NOi.A03(this, 110);
            L7G l7gA04 = L7G.A03(this, 1);
            C1664L9f c1664L9f2 = new C1664L9f(this, c2451LcI, 64);
            C6611NOi c6611NOiA04 = C6611NOi.A03(this, 111);
            csz.A0q(migColorScheme, 0);
            csz.A0q(user4, 1);
            csz.A0q(fbUserSession, 2);
            C3630LwC c3630LwC = new C3630LwC();
            c3630LwC.A03 = migColorScheme;
            c3630LwC.A04 = user4;
            c3630LwC.A00 = fbUserSession;
            c3630LwC.A05 = l;
            c3630LwC.A02 = montageBucketPreview;
            c3630LwC.A09 = c1664L9f;
            c3630LwC.A0G = true;
            c3630LwC.A0B = c6559NMhA03;
            c3630LwC.A0C = l7gA03;
            c3630LwC.A0E = c6611NOiA03;
            c3630LwC.A0A = l7gA04;
            c3630LwC.A0F = z2;
            c3630LwC.A07 = c6559NMhA02;
            c3630LwC.A08 = c1664L9f2;
            c3630LwC.A06 = str;
            c3630LwC.A0H = z3;
            c3630LwC.A01 = montageBucketPreview2;
            c3630LwC.A0I = z4;
            c3630LwC.A0D = c6611NOiA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3630LwC);
            if (c2447LcE == null) {
                C2518LdT c2518LdT = ld3.A01;
                boolean z5 = this.A0L;
                C6611NOi c6611NOiA05 = C6611NOi.A03(this, 112);
                C6616NOn c6616NOnA02 = C6616NOn.A02(c2451LcI, this, 161);
                float f = this.A00;
                C1664L9f c1664L9f3 = new C1664L9f(this, c2451LcI, 61);
                Function0 c1664L9f4 = (c2451LcI == null || this.A0F == null) ? this.A09 : new C1664L9f(this, c2451LcI, 62);
                C5326MmW c5326MmW = this.A04;
                4NT r30 = 4NS.A0N();
                c3620Lw1 = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT, c5326MmW, user, null, null, r30, r30, L7B.A06(37), L7B.A06(38), null, null, null, null, c1664L9f3, c1664L9f4, null, L82.A01(14), L82.A01(15), c6611NOiA05, c6616NOnA02, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, f, true, z5, true, false, false);
            } else {
                String str3 = c2451LcI != null ? c2451LcI.A02 : null;
                Function1 function2 = this.A0F;
                if (function2 != null) {
                    function1A03 = C6616NOn.A02(function2, list, 162);
                } else {
                    Function0 function0 = this.A09;
                    if (function0 != null) {
                        function1A03 = C6611NOi.A03(function0, 108);
                    }
                    boolean z6 = this.A0L;
                    float f2 = this.A00;
                    boolean z7 = this.A0M;
                    C5326MmW c5326MmW2 = this.A04;
                    Function0 function3 = this.A08;
                    Function0 function4 = this.A0B;
                    L95 l95 = new L95(14, r23, list, this);
                    L7H l7hA02 = L7H.A02(this, 51);
                    L81 l81A0K = L81.A0K(list, this, 16);
                    C6616NOn c6616NOnA03 = C6616NOn.A02(list, this, 163);
                    csz.A0q(function4, 14);
                    C3170Lok c3170Lok = new C3170Lok();
                    c3170Lok.A01 = fbUserSession;
                    c3170Lok.A04 = c2447LcE;
                    c3170Lok.A02 = migColorScheme;
                    c3170Lok.A05 = str3;
                    c3170Lok.A0C = l95;
                    c3170Lok.A0A = l7hA02;
                    c3170Lok.A0B = l81A0K;
                    c3170Lok.A08 = function1;
                    c3170Lok.A09 = c6616NOnA03;
                    c3170Lok.A0D = z6;
                    c3170Lok.A00 = f2;
                    c3170Lok.A0E = z7;
                    c3170Lok.A03 = c5326MmW2;
                    c3170Lok.A06 = function3;
                    c3170Lok.A07 = function4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3620Lw1 = c3170Lok;
                }
                function1 = function1A03;
                boolean z8 = this.A0L;
                float f3 = this.A00;
                boolean z9 = this.A0M;
                C5326MmW c5326MmW3 = this.A04;
                Function0 function5 = this.A08;
                Function0 function6 = this.A0B;
                L95 l96 = new L95(14, r23, list, this);
                L7H l7hA03 = L7H.A02(this, 51);
                L81 l81A0K2 = L81.A0K(list, this, 16);
                C6616NOn c6616NOnA04 = C6616NOn.A02(list, this, 163);
                csz.A0q(function6, 14);
                C3170Lok c3170Lok2 = new C3170Lok();
                c3170Lok2.A01 = fbUserSession;
                c3170Lok2.A04 = c2447LcE;
                c3170Lok2.A02 = migColorScheme;
                c3170Lok2.A05 = str3;
                c3170Lok2.A0C = l96;
                c3170Lok2.A0A = l7hA03;
                c3170Lok2.A0B = l81A0K2;
                c3170Lok2.A08 = function1;
                c3170Lok2.A09 = c6616NOnA04;
                c3170Lok2.A0D = z8;
                c3170Lok2.A00 = f3;
                c3170Lok2.A0E = z9;
                c3170Lok2.A03 = c5326MmW3;
                c3170Lok2.A06 = function5;
                c3170Lok2.A07 = function6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3620Lw1 = c3170Lok2;
            }
            arrayListA0z.add(c3620Lw1);
            return new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
