package X;

import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3620Lw1 extends 1NX {
    public static final CallerContext A0c = CallerContext.A0A("StatusBubbleWidget");
    public static final java.util.Map A0d = 18k.A13();
    public final float A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final C2518LdT A03;
    public final C5326MmW A04;
    public final User A05;
    public final Boolean A06;
    public final String A07;
    public final java.util.Map A08;
    public final java.util.Map A09;
    public final Function0 A0A;
    public final Function0 A0B;
    public final Function0 A0C;
    public final Function0 A0D;
    public final Function0 A0E;
    public final Function0 A0F;
    public final Function0 A0G;
    public final Function0 A0H;
    public final Function0 A0I;
    public final Function1 A0J;
    public final Function1 A0K;
    public final Function1 A0L;
    public final Function1 A0M;
    public final Function1 A0N;
    public final Function1 A0O;
    public final fum A0P;
    public final fum A0Q;
    public final fum A0R;
    public final fum A0S;
    public final fum A0T;
    public final 1X3 A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;

    public C3620Lw1(FbUserSession fbUserSession, MigColorScheme migColorScheme, C2518LdT c2518LdT, C5326MmW c5326MmW, User user, Boolean bool, String str, java.util.Map map, java.util.Map map2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function1 function9, Function1 function10, Function1 function11, Function1 function12, Function1 function13, Function1 function14, fum fumVar, fum fumVar2, fum fumVar3, fum fumVar4, fum fumVar5, 1X3 r33, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        18n.A1B(fbUserSession, migColorScheme, user, c2518LdT);
        csz.A0k(map);
        csz.A0l(map2);
        csz.A0q(function11, 12);
        this.A01 = fbUserSession;
        this.A02 = migColorScheme;
        this.A05 = user;
        this.A03 = c2518LdT;
        this.A07 = str;
        this.A0a = z;
        this.A0Y = z2;
        this.A08 = map;
        this.A09 = map2;
        this.A0Z = z3;
        this.A0N = function9;
        this.A0J = function10;
        this.A0K = function11;
        this.A0E = function0;
        this.A0M = function12;
        this.A0Q = fumVar;
        this.A0P = fumVar2;
        this.A0I = function1;
        this.A0U = r33;
        this.A0C = function2;
        this.A0V = z4;
        this.A0S = fumVar3;
        this.A0T = fumVar4;
        this.A0R = fumVar5;
        this.A0L = function13;
        this.A0O = function14;
        this.A00 = f;
        this.A0W = true;
        this.A0A = function3;
        this.A0D = function4;
        this.A0b = z5;
        this.A0G = function5;
        this.A06 = bool;
        this.A0X = true;
        this.A0F = function6;
        this.A0B = function7;
        this.A04 = c5326MmW;
        this.A0H = function8;
    }

    public static final float A03(FbUserSession fbUserSession, 0ry r4) {
        csz.A0n(fbUserSession);
        csz.A0o(r4);
        190.A03(98874);
        0ry r3 = 0ry.A05;
        if (18k.A1Y(1B2.A06(), r4 == r3 ? 72342728329736284L : 72342522174516615L)) {
            return 18k.A1Y(1B2.A06(), r4 == r3 ? 72342728329670747L : 72342522174188930L) ? 124.0f : 100.0f;
        }
        return 100.0f;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009e  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x0259  */
    /* JADX WARN: Code duplicated, block: B:42:0x0260  */
    /* JADX WARN: Code duplicated, block: B:45:0x0271 A[PHI: r11
      0x0271: PHI (r11v3 boolean) = (r11v0 boolean), (r11v0 boolean), (r11v0 boolean), (r11v4 boolean) binds: [B:18:0x009f, B:41:0x025e, B:43:0x026d, B:16:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    public static final 2IP A04(1PX r33, C3620Lw1 c3620Lw1, 1S9 r35, long j) {
        boolean z;
        boolean z2;
        5yS r3;
        long j2;
        Function0 function0 = c3620Lw1.A0F;
        C5326MmW c5326MmW = c3620Lw1.A04;
        2JR r22 = 2JR.A03;
        2JS r21 = 2JS.A04;
        1Rt r2 = 2H1.A09(2QL.A0R(Fv4.A0N(r33, 1Rt.A02), r21), j);
        if (r35 != null) {
            r2 = 2H1.A0C(r2, r35.A00);
        }
        1Rt r20 = 20Y.A0c(2H1.A02(r2), false);
        if (function0 != null || c5326MmW != null) {
            r20 = 2QR.A01(r20, C6616NOn.A02(function0, c5326MmW, 155));
        }
        ArrayList arrayListA0z = 001.A0z();
        19H.A02(213751);
        FbUserSession fbUserSession = c3620Lw1.A01;
        int iA09 = 18k.A09(18k.A0X(fbUserSession, 0), 72624284908062785L);
        19H.A02(213752);
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36321254228509416L);
        0ry r4 = (0ry) AbstractC1600L6t.A0y();
        18w r5 = 18w.A00(98874);
        C2518LdT c2518LdT = c3620Lw1.A03;
        boolean z3 = c2518LdT.A0A;
        if (z3) {
            r5.get();
            int iA07 = 7Br.A07(r4, 1);
            if (iA07 == 1) {
                r3 = 1B2.A06();
                j2 = 72342728333602946L;
            } else if (iA07 == 0) {
                r3 = 1B2.A06();
                j2 = 72342522177990056L;
            } else {
                z = false;
                if (!z3) {
                    r5.get();
                    csz.A0o(r4);
                    if (r4 == 0ry.A05 || !18k.A1Y(1B2.A06(), 72342728332292218L)) {
                        r5.get();
                        z2 = r4 != 0ry.A09 && 18k.A1Y(1B2.A06(), 72342522177531299L);
                    }
                }
            }
            z = true;
            if (!18k.A1Y(r3, j2)) {
                z = false;
                if (!z3) {
                    r5.get();
                    csz.A0o(r4);
                    if (r4 == 0ry.A05) {
                        r5.get();
                        if (r4 != 0ry.A09) {
                        }
                    } else {
                        r5.get();
                        if (r4 != 0ry.A09) {
                        }
                    }
                }
            }
        } else {
            z = false;
            if (!z3) {
                r5.get();
                csz.A0o(r4);
                if (r4 == 0ry.A05) {
                    r5.get();
                    if (r4 != 0ry.A09) {
                    }
                } else {
                    r5.get();
                    if (r4 != 0ry.A09) {
                    }
                }
            }
        }
        List list = c2518LdT.A06;
        boolean z4 = list.isEmpty() && c2518LdT.A08.isEmpty() && (c2518LdT.A0B || c2518LdT.A07.isEmpty());
        2Qp r1 = C3604Lvl.A0L;
        MigColorScheme migColorScheme = c3620Lw1.A02;
        User user = c3620Lw1.A05;
        long jA0c = 2J6.A0c(200.0f);
        long jA03 = Fv3.A03(A03(fbUserSession, r4));
        String str = c3620Lw1.A07;
        Function0 function1 = c3620Lw1.A0H;
        boolean z5 = c2518LdT.A0B;
        int size = c2518LdT.A07.size();
        List list2 = c2518LdT.A08;
        StatusElementModel statusElementModel = c2518LdT.A02;
        String strA01 = statusElementModel != null ? statusElementModel.A01() : null;
        Function0 function2 = c3620Lw1.A0B;
        csz.A0o(migColorScheme);
        csz.A0f(user);
        csz.A0i(list);
        csz.A0q(list2, 17);
        C3604Lvl c3604Lvl = new C3604Lvl();
        c3604Lvl.A04 = fbUserSession;
        c3604Lvl.A05 = migColorScheme;
        c3604Lvl.A07 = user;
        c3604Lvl.A02 = jA0c;
        c3604Lvl.A03 = jA03;
        c3604Lvl.A0A = list;
        c3604Lvl.A00 = iA09;
        c3604Lvl.A0G = z3;
        c3604Lvl.A09 = str;
        c3604Lvl.A0H = zA1Y;
        c3604Lvl.A0I = z4;
        c3604Lvl.A06 = c5326MmW;
        c3604Lvl.A0D = function1;
        c3604Lvl.A0J = z2;
        c3604Lvl.A0F = z5;
        c3604Lvl.A01 = size;
        c3604Lvl.A0B = list2;
        c3604Lvl.A08 = strA01;
        c3604Lvl.A0E = z;
        c3604Lvl.A0C = function2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3604Lvl);
        boolean z6 = c3620Lw1.A0a;
        boolean z7 = c3620Lw1.A0Y;
        java.util.Map map = c3620Lw1.A08;
        java.util.Map map2 = c3620Lw1.A09;
        boolean z8 = c3620Lw1.A0Z;
        Function1 function3 = c3620Lw1.A0N;
        Function1 function4 = c3620Lw1.A0J;
        Function1 function5 = c3620Lw1.A0K;
        Function0 function6 = c3620Lw1.A0E;
        Function1 function7 = c3620Lw1.A0M;
        fum fumVar = c3620Lw1.A0Q;
        fum fumVar2 = c3620Lw1.A0P;
        Function0 function8 = c3620Lw1.A0I;
        1X3 r0 = c3620Lw1.A0U;
        Function0 function9 = c3620Lw1.A0C;
        boolean z9 = c3620Lw1.A0V;
        fum fumVar3 = c3620Lw1.A0S;
        fum fumVar4 = c3620Lw1.A0T;
        fum fumVar5 = c3620Lw1.A0R;
        Function1 function10 = c3620Lw1.A0L;
        Function1 function11 = c3620Lw1.A0O;
        boolean z10 = c3620Lw1.A0W;
        Function0 function12 = c3620Lw1.A0A;
        Function0 function13 = c3620Lw1.A0D;
        boolean z11 = c3620Lw1.A0b;
        Function0 function14 = c3620Lw1.A0G;
        Boolean bool = c3620Lw1.A06;
        boolean z12 = c3620Lw1.A0X;
        csz.A0i(map);
        csz.A0j(map2);
        csz.A0l(function3);
        AbstractC1602L6v.A1R(function4, function5, function6);
        Dhi.A19(fumVar, fumVar2);
        csz.A0q(function8, 15);
        C3633LwF c3633LwF = new C3633LwF();
        c3633LwF.A01 = fbUserSession;
        c3633LwF.A02 = migColorScheme;
        c3633LwF.A03 = c2518LdT;
        c3633LwF.A0V = z6;
        c3633LwF.A0T = z7;
        c3633LwF.A06 = map;
        c3633LwF.A07 = map2;
        c3633LwF.A0U = z8;
        c3633LwF.A0I = function3;
        c3633LwF.A0E = function4;
        c3633LwF.A0F = function5;
        c3633LwF.A0B = function6;
        c3633LwF.A0H = function7;
        c3633LwF.A0L = fumVar;
        c3633LwF.A0K = fumVar2;
        c3633LwF.A0D = function8;
        c3633LwF.A0P = r0;
        c3633LwF.A09 = function9;
        c3633LwF.A0Q = z9;
        c3633LwF.A0N = fumVar3;
        c3633LwF.A0O = fumVar4;
        c3633LwF.A0M = fumVar5;
        c3633LwF.A0G = function10;
        c3633LwF.A0J = function11;
        c3633LwF.A00 = 50.0f;
        c3633LwF.A0R = z10;
        c3633LwF.A08 = function12;
        c3633LwF.A0A = function13;
        c3633LwF.A0W = z11;
        c3633LwF.A0C = function14;
        c3633LwF.A05 = bool;
        c3633LwF.A0S = z12;
        c3633LwF.A04 = c5326MmW;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3633LwF);
        return Fv5.A0c(r20, r21, r22, arrayListA0z);
    }

    public 1Jx render(2Gk r12) {
        ArrayList arrayListA0z;
        1QY r0;
        2IP r4;
        csz.A0q(r12, 0);
        C2518LdT c2518LdT = this.A03;
        boolean z = c2518LdT.A0A;
        if (z) {
            List listA11 = 7Bs.A11("mood_emoji_placeholder_key", "mood_emoji_key");
            arrayListA0z = 001.A0z();
            Iterator it = listA11.iterator();
            while (it.hasNext()) {
                String strA0n = 001.A0n(it);
                1L5 r1 = new 1L5(0, 2);
                ArrayList arrayListA02 = 39B.A02(r1);
                Iterator it2 = r1.iterator();
                while (it2.hasNext()) {
                    2mN r2 = 1QY.A07(0SF.A0i(strA0n, "_", 18k.A06(it2)));
                    r2.A02(Fv6.A01(r2, 2ae.A05));
                    AbstractC1601L6u.A1S(r2, 240);
                    arrayListA02.add(r2);
                }
                QJc.A1p(arrayListA02, arrayListA0z);
            }
        } else {
            arrayListA0z = null;
        }
        r12.A09(147837570, 0);
        if (arrayListA0z != null) {
            try {
                Interpolator interpolator = 1QY.A00;
                1QY[] r3 = (1QY[]) arrayListA0z.toArray(new 1QY[0]);
                r0 = 1QY.A01((1QY[]) Arrays.copyOf(r3, r3.length));
            } catch (Throwable th) {
                r12.A07();
                throw th;
            }
        } else {
            r0 = null;
        }
        2mc.A00(r12, r0);
        r12.A07();
        r12.A09(147837571, 0);
        1PX r6 = Fv7.A0Q(r12, 1.0f);
        r12.A09(147837572, 0);
        C1664L9f.A04(r12, r6, this, new Object[]{Float.valueOf(this.A00)}, 47);
        r12.A07();
        r12.A09(147837573, 0);
        List listA15 = Fv6.A15(r12, C1664L9f.A03(r12, this, 48), new Object[]{c2518LdT.A07});
        if (c2518LdT.A0H) {
            r4 = A04(r6, this, z ? 1S9.A05(200.0f) : null, 2J6.A0c(350.0f));
        } else {
            r4 = AbstractC1600L6t.A0T(new L95(10, listA15, r6, this));
        }
        190.A03(98874);
        return (!18k.A1Y(18l.A0M(this.A01), 72342522172484980L) || 18l.A09(Fv3.A05(r12)).fontScale <= 1.0f) ? r4 : new C3677Lwx(r4, null, 1.0f);
    }
}
