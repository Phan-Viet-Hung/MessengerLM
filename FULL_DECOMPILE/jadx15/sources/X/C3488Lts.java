package X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3488Lts extends 1NX {
    public float A00;
    public float A01;
    public float A02;
    public FbUserSession A03;
    public 1PX A04;
    public 1PX A05;
    public MigColorScheme A06;
    public C2484Lcs A07;
    public EnumC4146MDp A08;
    public Integer A09;
    public String A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public C3488Lts(FbUserSession fbUserSession, MigColorScheme migColorScheme, C2484Lcs c2484Lcs, EnumC4146MDp enumC4146MDp, Function0 function0, Function0 function1, Function1 function2, float f, float f2, boolean z) {
        18m.A1A(fbUserSession, migColorScheme, c2484Lcs);
        csz.A0l(enumC4146MDp);
        this.A03 = fbUserSession;
        this.A06 = migColorScheme;
        this.A07 = c2484Lcs;
        this.A0I = false;
        this.A0J = z;
        this.A0B = function0;
        this.A0C = null;
        this.A0D = function1;
        this.A08 = enumC4146MDp;
        this.A00 = 0.0f;
        this.A05 = null;
        this.A04 = null;
        this.A0G = true;
        this.A0H = false;
        this.A0A = null;
        this.A09 = null;
        this.A0F = true;
        this.A02 = f;
        this.A01 = f2;
        this.A0E = function2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r33) throws 0Up {
        float fA0B;
        float fA0B2;
        C6559NMh c6559NMhA02;
        2IP r11;
        float f;
        csz.A0q(r33, 0);
        EnumC4146MDp enumC4146MDp = this.A08;
        MBJ mbj = enumC4146MDp.vertical;
        MBJ mbj2 = MBJ.END;
        if (mbj == mbj2) {
            fA0B = 15.0f;
        } else {
            long j = MDN.A02.dimensions.A02;
            1PS r2 = r33.A0D;
            fA0B = 15.0f - (AbstractC1602L6v.A0B(r2, j) / 18m.A00(r2.A0B));
        }
        float f2 = 0.0f;
        if (enumC4146MDp.vertical == mbj2) {
            long j2 = MDN.A02.dimensions.A02;
            1PS r5 = r33.A0D;
            fA0B2 = 15.0f - (AbstractC1602L6v.A0B(r5, j2) / 18m.A00(r5.A0B));
        } else {
            fA0B2 = 0.0f;
        }
        20X r3 = 1Rt.A02;
        1Rt r6 = 2H1.A0w(20Y.A0B(20Y.A0c(20Y.A0D(r3, this.A00), false)), Fv7.A0w(this.A02), 1S9.A06(Fv3.A03(fA0B)), 1S9.A06(Fv3.A03(this.A01)), 1S9.A06(Fv3.A03(fA0B2)));
        1PX r0 = this.A05;
        if (r0 != null) {
            r6 = 5H5.A06(r0, r6);
        }
        1PX r12 = this.A04;
        if (r12 != null) {
            int iOrdinal = enumC4146MDp.horizontal.ordinal();
            if (iOrdinal == 0) {
                f = 0.0f;
            } else if (iOrdinal == 1) {
                f = 50.0f;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                f = 100.0f;
            }
            int iOrdinal2 = enumC4146MDp.vertical.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    f2 = 50.0f;
                } else {
                    if (iOrdinal2 != 2) {
                        throw 18k.A1A();
                    }
                    f2 = 100.0f;
                }
            }
            r6 = Fv4.A0N(r12, 20Y.A0F(r6, f, f2));
        }
        ArrayList arrayListA0z = 001.A0z();
        1Rt r1 = C3601Lvi.A0C;
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A06;
        MDN mdn = MDN.A02;
        EnumC4146MDp enumC4146MDp2 = this.A08;
        boolean z = this.A0H;
        String str = this.A0A;
        Integer num = this.A09;
        boolean z2 = this.A0F;
        Function0 function0 = null;
        if (this.A0G) {
            c6559NMhA02 = C6559NMh.A02(this, 58);
            function0 = this.A0C;
        } else {
            c6559NMhA02 = null;
        }
        arrayListA0z.add(new C3601Lvi(fbUserSession, migColorScheme, mdn, enumC4146MDp2, num, null, str, c6559NMhA02, function0, C6611NOi.A03(this, 20), z, z2));
        if (this.A0I) {
            String strA0I = 2ZT.A0I(r33, 2132036325);
            1Rt r13 = Fv6.A0X(Fv8.A0T(2QL.A06(r3), ANS.A07()), 2J6.A0c(5.0f));
            if (this.A0J) {
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new LHK(ady.A76, EnumC4250MHz.FILLED, MDS.A02, EnumC4104MBy.SECONDARY, null, new C5087Mgl(strA0I, C6611NOi.A03(this, 21)), 0Rv.A00, false));
                r11 = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                1Rt r22 = r13.A00(C6611NOi.A01(r3, this, 22));
                ArrayList arrayListA0z3 = 001.A0z();
                2JS r16 = 2JS.A04;
                2JR r17 = 2JR.A03;
                1Rt r9 = AbstractC1602L6v.A0b(r3);
                GradientDrawable gradientDrawableA0A = Fv7.A0A();
                AbstractC5343Mmn.A0H(gradientDrawableA0A, 1js.A2A, r33.A0D);
                1Rt r14 = 20Y.A02(gradientDrawableA0A, r9);
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(new C1834LHb(ady.A78, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED, 1js.A29, (L78) L78.A00.A0G(strA0I), false));
                arrayListA0z3.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z4, false));
                r11 = new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            }
            arrayListA0z.add(r11);
        }
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
