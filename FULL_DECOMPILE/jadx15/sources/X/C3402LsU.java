package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3402LsU extends 1NX {
    public EnumC4242MHr A00;
    public InterfaceC6707NSb A01;
    public 7HQ A02;
    public Mm8 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    public static final 2JV A03(65P r35, 7HS r36, CharSequence charSequence, boolean z) {
        2JS r33 = 2JS.A07;
        2JR r34 = 2JR.A06;
        20X r7 = 1Rt.A02;
        long jA07 = 2J6.A07();
        long jA0d = z ? 2J6.A0d(15) : 2J6.A0H();
        1Rt r28 = 2H1.A0x(r7, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0d), 1S9.A06(jA07), 1S9.A06(jA0d));
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A0v(AbstractC5346Mmq.A0D(r35, r36, MGY.A2b), Fv6.A0X(2H1.A0M(2QL.A05(2H1.A0E(r7, 2J6.A0K())), Fv5.A0m()), jA07), arrayListA0z);
        arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A05, GqK.A00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032 A[PHI: r12
      0x0032: PHI (r12v1 boolean) = (r12v0 boolean), (r12v4 boolean) binds: [B:7:0x002a, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r53) {
        boolean z;
        csz.A0q(r53, 0);
        r53.A09(443960845, 0);
        try {
            Function1 function1A03 = C6613NOk.A03(r53, this, 140);
            r53.A09(443960846, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r53, "android.permission.CAMERA", function1A03);
            r53.A07();
            boolean z2 = true;
            if (this.A00 != EnumC4242MHr.A06) {
                z2 = false;
                z = this.A06;
            }
            2JS r36 = 2JS.A04;
            2JR r47 = 2JR.A06;
            20X r4 = 1Rt.A02;
            1Rt r42 = 2H1.A0U(Fv5.A0Q(r4, 100.0f), 1S9.A06(z ? 2J6.A0M() : 2J6.A0H()));
            ArrayList arrayListA0z = 001.A0z();
            r53.A08(443960847);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r53, C6570NMs.A00(r53, this, 104), new Object[0]);
            1Rt r1 = 2H1.A08(Fv6.A0K(r4, z ? 140 : 280), z ? 50.0f : 100.0f);
            Float fA0i = ANR.A0i();
            Fv4.A0v(drawableA00, 2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null), arrayListA0z);
            1Rt r16 = 2Jv.A0A(2QL.A0Q(ANS.A0P(r4, 2J6.A0G()), (1S9) null, (Float) null, fA0i, (Float) null), true);
            String strA0I = 2ZT.A0I(r53, 2132038895);
            MGY mgy = MGY.A2d;
            MGV mgv = z ? MGV.A0e : MGV.A0c;
            1QN r17 = 1QN.A07;
            1RT r19 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z.add(new C3489Ltt(null, null, r16, r17, null, r19, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            C6604NOb c6604NOb = new C6604NOb(18, this, z);
            long jA07 = ANS.A07();
            arrayListA0z.add(new 2IP(2QL.A0Q(r4, (1S9) null, AbstractC1604L6x.A0a(AbstractC5327MmX.A02(r53, r4, c6604NOb, jA07, jA07), arrayListA0z), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            1Rt r18 = 20Y.A0f(2Jv.A02(2QL.A0Q(2H1.A08(2H1.A0V(r4, Fv5.A0u()), 100.0f), (1S9) null, (Float) null, fA0i, (Float) null)), true);
            CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(2ZT.A0I(r53, 2132028339), AbstractC5254Mkg.A00(r53, new NOP(r53, this, this.A02.A01)));
            csz.A0a(charSequenceExpandTemplate);
            arrayListA0z.add(new C3489Ltt(null, null, r18, r17, null, r19, MGY.A2p, MGV.A0A, gqK, charSequenceExpandTemplate, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            String strA0I2 = 2ZT.A0I(r53, 2132028337);
            C6570NMs c6570NMsA00 = C6570NMs.A00(ex6VarA01, this, 103);
            long jA09 = 2J6.A09();
            arrayListA0z.add(new C3352Lrg(2QL.A0Q(Fv6.A0N(r4, jA09), (1S9) null, (Float) null, fA0i, (Float) null), strA0I2, c6570NMsA00, C6558NMg.A02(this, 84), true));
            if (z2) {
                2JR r37 = 2JR.A07;
                1Rt r31 = Fv6.A0S(2H1.A08(r4, 100.0f), jA09);
                ArrayList arrayListA0z2 = 001.A0z();
                String strA0I3 = 2ZT.A0I(r53, 2132028370);
                Integer num = 0Rv.A01;
                Integer num2 = 0Rv.A0C;
                MGT mgt = MGT.A0j;
                MGY mgy2 = MGY.A2j;
                MGY mgy3 = MGY.A2l;
                Integer num3 = 0Rv.A00;
                C6558NMg c6558NMgA02 = C6558NMg.A02(this, 85);
                Integer numA0w = AbstractC1600L6t.A0w();
                arrayListA0z2.add(new C3485Ltp(null, null, null, mgy2, mgy3, null, mgt, null, strA0I3, num, num2, num3, numA0w, numA0w, c6558NMgA02, true, false));
                arrayListA0z.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r42, (1S9) null, (1S9) null, r36, r36, r47, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
