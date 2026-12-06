package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3482Ltm extends 1NX {
    public FbUserSession A00;
    public Integer A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public static final 1Rt A03() {
        1Rt r3 = AbstractC1600L6t.A0S();
        long jA0d = 2J6.A0d(-12);
        return 2QL.A0N(r3, 1S9.A06(jA0d), (1S9) null, 1S9.A06(jA0d));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r51) throws 0Up {
        2IP r3;
        1S9 r15;
        1S9 r16;
        5tT r20;
        EnumC4250MHz enumC4250MHz;
        2JV c1834LHb;
        2IP lhy;
        20X r8 = Fv3.A0S(r51, 0);
        1Rt r24 = 2H1.A0U(2H1.A02(Fv5.A0V(r8, 56)), Fv5.A0l());
        2JS r29 = 2JS.A04;
        2JR r30 = 2JR.A08;
        ArrayList arrayListA0z = 001.A0z();
        Integer num = this.A01;
        boolean z = this.A0B;
        String str = this.A02;
        Function0 function0 = this.A04;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            1Rt r13 = 2H1.A0U(A03(), Fv5.A0m());
            2JR r18 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r51, 2132038398);
            5Hc r46 = 5Hc.A0J;
            1js r44 = 1js.A1h;
            2Qs r34 = 2Qs.A02;
            C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, r34, null, null, null, 0, 516095, 0L, false, false);
            L79 l79 = L78.A00;
            arrayListA0z2.add(new FDSText(r44, (L78) l79.A0K(), r46, null, c2496Ld7, strA0I));
            if (z) {
                arrayListA0z2.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A07(l79, Fv5.A0u()), 5Hc.A08, null, new C2496Ld7(null, null, r34, null, null, null, 0, 516095, 0L, false, false), str));
            }
            r15 = null;
            r16 = null;
            r20 = null;
            r3 = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r29, r18, (5tT) null, (String) null, arrayListA0z2, false);
        } else if (iIntValue == 1) {
            1Rt r14 = A03();
            2JR r19 = 2JR.A03;
            ArrayList arrayListA0z3 = 001.A0z();
            C6559NMh c6559NMhA02 = C6559NMh.A02(function0, 108);
            C2682Lgs c2682Lgs = new C2682Lgs();
            c2682Lgs.A01 = c6559NMhA02;
            c2682Lgs.A00 = 32;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2682Lgs);
            r15 = null;
            r16 = null;
            r20 = null;
            r3 = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, r19, (5tT) null, (String) null, arrayListA0z3, false);
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            r15 = null;
            r16 = null;
            r20 = null;
            r3 = new 2IP(A03(), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        arrayListA0z.add(r3);
        boolean z2 = this.A0E;
        boolean z3 = this.A0F;
        Function0 function1 = this.A03;
        Function0 function2 = this.A06;
        if (z2) {
            1Rt r17 = AbstractC5181MiQ.A01(5eT.A02, r51.A0D, r8, 24.0f);
            ArrayList arrayListA0z4 = 001.A0z();
            ady adyVar = ady.A76;
            enumC4250MHz = EnumC4250MHz.FILLED;
            arrayListA0z4.add(new LHK(adyVar, enumC4250MHz, MDS.A05, EnumC4104MBy.PRIMARY, null, new C5087Mgl("", C6611NOi.A03(function2, 64)), 0Rv.A0C, false));
            c1834LHb = new 2JV(r17, (1S9) null, r15, r16, (2JS) null, (2JS) null, (2JR) null, r20, (String) null, arrayListA0z4, false);
        } else {
            ady adyVar2 = ady.A76;
            enumC4250MHz = EnumC4250MHz.FILLED;
            c1834LHb = new C1834LHb(adyVar2, z3 ? EnumC4248MHx.SIZE_24 : EnumC4248MHx.SIZE_32, enumC4250MHz, 1js.A1e, L78.A00.A0R(C6611NOi.A03(function1, 65)), false);
        }
        arrayListA0z.add(c1834LHb);
        boolean z4 = this.A0D;
        boolean z5 = this.A0A;
        boolean z6 = this.A0C;
        boolean z7 = this.A09;
        Function0 function3 = this.A05;
        Function0 function4 = this.A07;
        Function0 function5 = this.A08;
        if (z2) {
            lhy = new LHK(ady.A5g, enumC4250MHz, MDS.A05, EnumC4104MBy.PRIMARY, null, new C5087Mgl(2ZT.A0I(r51, 2132038377), C6611NOi.A03(function3, 66)), 0Rv.A00, false);
        } else if (z4) {
            String strA1V = 0SF.A1V("share_button_enabled_", z5);
            lhy = new LHY(MCX.A02, null, 0Rv.A00, 2ZT.A0I(r51, 2132038399), C6611NOi.A03(function5, 67), z5);
            AjZ.A00(lhy, strA1V);
        } else if (z6) {
            lhy = new LHY(MCX.A02, null, 0Rv.A00, 2ZT.A0I(r51, 2132038397), C6611NOi.A03(function4, 68), z7);
        } else {
            lhy = new 2IP(Fv7.A0U(r8), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        arrayListA0z.add(lhy);
        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, r30, (5tT) null, (String) null, arrayListA0z, false);
    }
}
