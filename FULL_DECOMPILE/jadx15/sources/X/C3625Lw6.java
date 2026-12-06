package X;

import android.content.Context;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lw6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3625Lw6 extends 1NX {
    public static final CallerContext A09 = CallerContext.A0A("QuicksilverSeparateProcessNavBar");
    public FbUserSession A00;
    public InterfaceC6743NTl A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    private final 5bU A03(FbUserSession fbUserSession, 1Jx r36, 65P r37, String str, boolean z) {
        2JS r26 = 2JS.A04;
        2JR r12 = 2JR.A03;
        20X r2 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        GXo gXo = new GXo(new 2LP((1PS) null, (Function0) null, C6615NOm.A04(r37, this, 1)), 2Jv.A07(20Y.A0S(r2, "quicksilver_close_button"), str), (Integer) null, 2132607089, 48, 24);
        Context contextA05 = Fv3.A05(r37);
        int color = MaterialYouTheme.getColor(contextA05, 2132344972);
        float fA00 = 0AL.A00(contextA05, 2.1324105E9f);
        1Rt r1 = Fv5.A0b(Fv4.A0W(r2, r37, 2132410389), r37, 2132410389);
        Float fA0i = ANR.A0i();
        arrayListA0z.add(new 2IP(20Y.A02(MSI.A00(fA00, color), 2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null)), (1S9) null, (1S9) null, (2JS) null, r26, r12, (5tT) null, (String) null, 18l.A0w(gXo), false));
        2IP r3 = new 2IP(r2, (1S9) null, (1S9) null, r26, (2JS) null, r12, (5tT) null, (String) null, arrayListA0z, false);
        1Rt r9 = 2H1.A0s(r2, 1S9.A05(8.0f), Fv7.A0w(z ? 8.0f : 0.0f), Fv7.A0w(z ? 8.0f : 0.0f));
        ArrayList arrayListA0z2 = 001.A0z();
        C3259LqB c3259LqB = new C3259LqB();
        c3259LqB.A01 = null;
        c3259LqB.A00 = fbUserSession;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c3259LqB);
        2JV r8 = new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        Float fA0d = 7Bs.A0d();
        1Rt r7 = 2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null);
        if (z) {
            1Rt r21 = Fv6.A0N(r7, 2J6.A0W());
            ArrayList arrayListA0w = 18l.A0w(r36);
            1Rt r10 = 2QL.A0Q(r2, (1S9) null, fA0d, fA0i, (Float) null);
            ArrayList arrayListA0w2 = 18l.A0w(r8);
            arrayListA0w2.add(r3);
            arrayListA0w.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0w2, false));
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
        }
        1Rt r11 = Fv6.A0O(r7, 2J6.A0U());
        ArrayList arrayListA0z3 = 001.A0z();
        1Rt r22 = 2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null);
        ArrayList arrayListA0w3 = 18l.A0w(r3);
        arrayListA0w3.add(r8);
        arrayListA0z3.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0w3, false));
        arrayListA0z3.add(r36);
        return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
    }

    private final 5bU A04(65P r26, boolean z) {
        C1840LHs c1840LHs = new C1840LHs(new 1PS(1k7.A02(Fv3.A05(r26)), (1uG) null, (1Pk) null));
        c1840LHs.A0V(ady.AEF);
        c1840LHs.A0W(EnumC4250MHz.OUTLINE);
        ((AbstractC1819LGl) c1840LHs).A03 = EnumC4248MHx.SIZE_24;
        ((AbstractC1819LGl) c1840LHs).A01 = 36;
        c1840LHs.A0Y(1js.A09);
        c1840LHs.A0X(1js.A1y);
        1Jx r2 = c1840LHs.A0D(A09);
        1Rt r4 = C6616NOn.A00(1Rt.A02, r26, this, 167);
        2JS r8 = 2JS.A04;
        2JR r10 = 2JR.A03;
        ArrayList arrayListA0v = ANS.A0v(r2);
        return z ? new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, r8, (2JS) null, r10, (5tT) null, (String) null, arrayListA0v, false) : new 2IP(r4, (1S9) null, (1S9) null, r8, (2JS) null, r10, (5tT) null, (String) null, arrayListA0v, false);
    }

    private final GXo A05(65P r8) {
        return new GXo(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r8, this, 168)), (1Rt) null, (Integer) null, 2132476302, 48, 24);
    }

    private final GXo A06(65P r8, String str) {
        return new GXo(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r8, this, 169)), 2Jv.A07(1Rt.A02, str), (Integer) null, 2132607098, 48, 24);
    }

    public 1Jx render(2Gk r42) {
        FbUserSession fbUserSession;
        1Jx r2;
        String str;
        boolean z;
        csz.A0q(r42, 0);
        if (this.A05) {
            FbUserSession fbUserSession2 = this.A00;
            String str2 = this.A02;
            boolean z2 = this.A08;
            boolean z3 = this.A04;
            String str3 = this.A03;
            boolean z4 = this.A06;
            boolean z5 = this.A07;
            5yS r11 = 18k.A0X(fbUserSession2, 0);
            20X r0 = 1Rt.A02;
            1Rt r14 = 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            z = true;
            if (z4) {
                arrayListA0z.add(A04(r42, true));
            }
            if (z3 && !18k.A1Y(r11, 72341564391498884L)) {
                arrayListA0z.add(A06(r42, str3));
            }
            if (z2 && !18k.A1Y(r11, 72341564391629958L)) {
                arrayListA0z.add(new GXo(new 2LP((1PS) null, (Function0) null, C6615NOm.A04(r42, this, 0)), (1Rt) null, (Integer) null, 2132476629, 48, 24));
            }
            if (z5) {
                arrayListA0z.add(A05(r42));
            }
            2IP r13 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            fbUserSession = fbUserSession2;
            r2 = new 2IP(2H1.A00(20Y.A0G(r0, MaterialYouTheme.getColor(r42.A0D.A0B, 2132345574))), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A06, (5tT) null, (String) null, 18l.A0w(r13), false);
            str = str2;
        } else {
            FbUserSession fbUserSession3 = this.A00;
            String str4 = this.A02;
            String str5 = this.A03;
            boolean z6 = this.A08;
            boolean z7 = this.A04;
            boolean z8 = this.A06;
            boolean z9 = this.A07;
            20X r5 = 1Rt.A02;
            2JV r16 = new 2JV(2H1.A0H(r5, 1S9.A06(2ZT.A03(r42))), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            5yS r6 = 18k.A0X(fbUserSession3, 0);
            1Rt r18 = 2QL.A0Q(Fv6.A0L(r5, 2ZT.A03(r42)), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            if (z6 && !18k.A1Y(r6, 72341564391629958L)) {
                arrayListA0z2.add(new GXo(new 2LP((1PS) null, (Function0) null, C6615NOm.A04(r42, this, 0)), (1Rt) null, (Integer) null, 2132476629, 48, 24));
            }
            if (z9) {
                arrayListA0z2.add(A05(r42));
            }
            if (z7 && !18k.A1Y(r6, 72341564391498884L)) {
                arrayListA0z2.add(A06(r42, str5));
            }
            if (z8) {
                arrayListA0z2.add(A04(r42, false));
            }
            2JV r17 = new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            1Rt r3 = 2H1.A0E(r5, ANS.A07());
            Float fA0d = 7Bs.A0d();
            1Rt r30 = 2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new 2JV(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r16), false));
            2JR r24 = 2JR.A05;
            arrayListA0z3.add(new 2JV(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r24, (5tT) null, (String) null, 18l.A0w(r17), false));
            fbUserSession = fbUserSession3;
            r2 = new 2JV(20Y.A0G(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), MaterialYouTheme.getColor(r42.A0D.A0B, 2132345574)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, r24, (5tT) null, (String) null, 18l.A0w(new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false)), false);
            str = str4;
            z = false;
        }
        return A03(fbUserSession, r2, r42, str, z);
    }
}
