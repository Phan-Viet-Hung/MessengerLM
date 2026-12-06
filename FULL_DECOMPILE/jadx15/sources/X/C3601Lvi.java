package X;

import android.graphics.Paint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3601Lvi extends 1NX {
    public static final 1Rt A0C = Fv6.A0X(1Rt.A02, 2J6.A0O());
    public final Function0 A00;
    public final Function0 A01;
    public final boolean A02;
    public final FbUserSession A03;
    public final MigColorScheme A04;
    public final MDN A05;
    public final EnumC4146MDp A06;
    public final Integer A07;
    public final Integer A08;
    public final String A09;
    public final Function1 A0A;
    public final boolean A0B;

    public C3601Lvi(FbUserSession fbUserSession, MigColorScheme migColorScheme, MDN mdn, EnumC4146MDp enumC4146MDp, Integer num, Integer num2, String str, Function0 function0, Function0 function1, Function1 function2, boolean z, boolean z2) {
        18m.A1A(fbUserSession, migColorScheme, mdn);
        this.A03 = fbUserSession;
        this.A04 = migColorScheme;
        this.A05 = mdn;
        this.A06 = enumC4146MDp;
        this.A02 = z;
        this.A09 = str;
        this.A08 = num;
        this.A0B = z2;
        this.A07 = num2;
        this.A00 = function0;
        this.A01 = function1;
        this.A0A = function2;
    }

    public static final LAM A03(2Gk r8, C3601Lvi c3601Lvi) {
        1PS r2 = r8.A0D;
        MigColorScheme migColorScheme = c3601Lvi.A04;
        C2481Lcp c2481Lcp = c3601Lvi.A05.dimensions;
        EnumC4146MDp enumC4146MDp = c3601Lvi.A06;
        Integer num = c3601Lvi.A08;
        boolean zA1T = 001.A1T(num);
        Integer num2 = c3601Lvi.A07;
        boolean zA1Z = ANS.A1Z(migColorScheme, c2481Lcp);
        LAM lam = new LAM();
        lam.A0I = r2;
        lam.A0J = migColorScheme;
        lam.A0K = c2481Lcp;
        lam.A0L = enumC4146MDp;
        lam.A0P = zA1T;
        lam.A0N = num;
        lam.A0M = num2;
        lam.A0B = AbstractC1600L6t.A0E();
        lam.A0C = AbstractC1600L6t.A0E();
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1K(paintA0E);
        lam.A0D = paintA0E;
        Paint paintA0E2 = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1J(paintA0E2);
        boolean z = true;
        paintA0E2.setAntiAlias(zA1Z);
        lam.A0A = paintA0E2;
        lam.A0G = AbstractC1600L6t.A0G();
        lam.A0H = AbstractC1600L6t.A0G();
        lam.A0E = AbstractC1600L6t.A0G();
        lam.A0F = AbstractC1600L6t.A0G();
        lam.A04 = 255;
        float fA00 = 18m.A00(r2.A0B);
        lam.A01 = fA00;
        lam.A00 = fA00 * 1.0f;
        if (!zA1T && num2 == null) {
            z = false;
        }
        lam.A0O = z;
        long j = c2481Lcp.A00;
        1PW r4 = r2.A0E;
        lam.A05 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, j);
        long j2 = c2481Lcp.A02;
        lam.A07 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, j2);
        lam.A09 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, c2481Lcp.A04);
        lam.A03 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, j2);
        lam.A08 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, c2481Lcp.A03);
        lam.A06 = AbstractC1600L6t.A08(r4, zA1Z ? 1 : 0, c2481Lcp.A01);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!c3601Lvi.A02) {
            lam.A01(1.0f);
        }
        return lam;
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        String str = this.A09;
        r22.A09(1789714421, 0);
        try {
            MigColorScheme migColorScheme = this.A04;
            EnumC4146MDp enumC4146MDp = this.A06;
            MDN mdn = this.A05;
            Integer num = this.A08;
            LAM lamA03 = (LAM) C6571NMt.A00(r22, str, this, new Object[]{str, migColorScheme, enumC4146MDp, mdn, false, num, this.A07}, 58);
            r22.A07();
            if (lamA03 == null) {
                lamA03 = A03(r22, this);
            }
            float f = this.A0B ? 0.7f : 1.0f;
            r22.A09(1789714422, 0);
            boolean z = this.A02;
            1PX r12 = Fv7.A0Q(r22, z ? f : 1.0f);
            r22.A09(1789714423, 0);
            2np r11 = L7B.A01(r22, 55);
            r22.A09(1789714424, 0);
            2np r14 = Fv3.A0Q(r22, C6559NMh.A02(this, 70));
            r22.A09(1789714425, 0);
            2Vw.A00(r22, new NMR(lamA03, r11, r12, this, r14, f, 3), new Object[]{Boolean.valueOf(z)});
            20X r9 = Fv3.A0R(r22);
            1Rt r6 = 20Y.A0S(r9, "StatusThoughtContainer");
            if (this.A00 != null) {
                r6 = C6611NOi.A01(r6, this, 34);
            }
            if (this.A01 != null) {
                r6 = 20Y.A0V(r6, C6611NOi.A03(this, 35));
            }
            ArrayList arrayListA0z = 001.A0z();
            Fv4.A0v(lamA03, 20Y.A0I(2QL.A0E(2QL.A06(r9), Fv8.A0o()), -1), arrayListA0z);
            1Rt r10 = 2H1.A0j(r9, (enumC4146MDp != null ? enumC4146MDp.vertical : null) == MBJ.START ? 1S9.A06(mdn.dimensions.A02) : null, (enumC4146MDp != null ? enumC4146MDp.vertical : null) == MBJ.END ? 1S9.A06(mdn.dimensions.A02) : null);
            if (num != null) {
                r10 = AbstractC1601L6u.A0S(r12, r10);
            }
            Function1 function1 = this.A0A;
            1Rz r1 = Fv3.A0a();
            function1.invoke(r1);
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r1.A00, false));
            return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
