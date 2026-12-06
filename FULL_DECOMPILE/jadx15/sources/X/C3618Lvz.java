package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lvz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3618Lvz extends 1NX {
    public static final CallerContext A0L = CallerContext.A0A("AiBotPickerListItemComponent");
    public final int A00;
    public final int A01;
    public final long A02;
    public final Uri A03;
    public final 5ve A04;
    public final 7HZ A05;
    public final MH9 A06;
    public final FbUserSession A07;
    public final MQP A08;
    public final MigColorScheme A09;
    public final Integer A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public C3618Lvz(Uri uri, 5ve r4, 7HZ r5, MH9 mh9, FbUserSession fbUserSession, MQP mqp, MigColorScheme migColorScheme, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, long j, boolean z, boolean z2, boolean z3) {
        4HX.A1Q(fbUserSession, migColorScheme, str);
        csz.A0q(mqp, 16);
        this.A07 = fbUserSession;
        this.A09 = migColorScheme;
        this.A00 = i;
        this.A02 = j;
        this.A03 = uri;
        this.A0H = str;
        this.A0B = str2;
        this.A0C = str3;
        this.A0K = z;
        this.A0A = num;
        this.A0D = str4;
        this.A01 = i2;
        this.A06 = mh9;
        this.A05 = r5;
        this.A0G = str5;
        this.A08 = mqp;
        this.A0F = str6;
        this.A04 = r4;
        this.A0E = str7;
        this.A0J = z2;
        this.A0I = z3;
    }

    public static final float A03(boolean z) {
        return (z ? 70.0f : 60.0f) + (2QH.A05.A00() * 2) + (2QH.A09.A00() * 2);
    }

    private final 2Qk A04(65P r3, 2QF r4, String str) {
        if (str == null) {
            return null;
        }
        2Qm r1 = AbstractC1604L6x.A0N(r3);
        r1.A2S(this.A09);
        r1.A2T(str);
        r1.A2B();
        r1.A2Q(r4);
        r1.A2J(1);
        r1.A24();
        Fv5.A1N(r1, 2QH.A09);
        r1.A0B();
        return r1.A01;
    }

    public 1Jx render(2Gk r41) {
        boolean z;
        2JV r8;
        csz.A0q(r41, 0);
        18w r7 = 18w.A00(100295);
        20X r4 = 1Rt.A02;
        1Rt r10 = 20Y.A0S(2H1.A02(r4), "ai_studio_list_item");
        2QH r0 = 2QH.A03;
        long jA05 = Fv6.A05(r0);
        long jA06 = Fv6.A05(r0);
        2QH r19 = 2QH.A07;
        1Rt r28 = 2QR.A07(C6616NOn.A00(20Y.A0c(2H1.A0w(r10, 1S9.A06(jA05), 1S9.A06(Fv6.A05(r19)), 1S9.A06(jA06), 1S9.A06(Fv6.A05(r19))), false), r7, this, 33), C6610NOh.A03(this, 135), 0.0f, 0.0f);
        ArrayList arrayListA0z = 001.A0z();
        2Qt r9 = 2Qt.A01;
        2Qr r6 = new 2Qr(2Qp.A0i);
        r6.A08(r9);
        2Qp r11 = Fv3.A0J(r6, 8f6.A05);
        1PS r14 = r41.A0D;
        8f2 r12 = 8f0.A05(r14);
        r12.A24(this.A03);
        r12.A0R(0.0f);
        r12.A0O(1.0f);
        r12.A26(r11);
        r12.A28(A0L);
        r12.A0S(40.0f);
        r12.A0E();
        r12.A0m(ANR.A01(r19));
        Fv7.A1I(r12, arrayListA0z);
        FbUserSession fbUserSession = this.A07;
        1Rt r5 = 2H1.A0y(r4, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(Fv6.A05(r19)), (1S9) null, 1S9.A06(Fv6.A05(r19)), 1S9.A06(Fv6.A05(2QH.A05)), 1S9.A06(Fv6.A05(r19)));
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r30 = 2QL.A0Q(2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null), (1S9) null, (Float) null, fValueOf, (Float) null);
        1Rz r13 = Fv3.A0a();
        if (this.A0K) {
            1Rt r17 = 2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            2Qm r15 = AbstractC1604L6x.A0N(r41);
            r15.A2S(this.A09);
            r15.A2T(this.A0H);
            r15.A29();
            z = true;
            r15.A2J(1);
            r15.A24();
            r15.A27();
            Fv5.A1N(r15, 2QH.A09);
            arrayListA0z2.add(ANR.A0V(r15));
            arrayListA0z2.add(new C1834LHb(ady.A3Z, EnumC4248MHx.SIZE_12, EnumC4250MHz.FILLED, 1js.A2h, (L78) AbstractC1610L7d.A0C(L78.A00, 1S9.A07(r19), 1S9.A06(Fv6.A05(r19)), null, null), false));
            r8 = new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } else {
            2Qm r16 = AbstractC1604L6x.A0N(r41);
            r16.A2S(this.A09);
            r16.A2T(this.A0H);
            r16.A29();
            z = true;
            r16.A2J(1);
            r16.A24();
            r16.A27();
            Fv5.A1N(r16, 2QH.A09);
            r8 = ANR.A0V(r16);
        }
        r13.A00(r8);
        String str = this.A0C;
        2QF r18 = 2QF.A0D;
        r13.A00(A04(r41, r18, str));
        1Rt r110 = 2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        1Rz r20 = Fv3.A0a();
        1Cs.A02(98868);
        r20.A00(A04(r41, r18, ((18k.A1Y(18k.A0X(fbUserSession, 0), 72339696085503687L) && this.A04 == 5ve.A03) || (this.A04 == 5ve.A03 && 18k.A1Y(1B2.A06(), 72340035382874953L))) ? 2ZT.A0I(r41, 2132018418) : null));
        r20.A00(A04(r41, r18, this.A0F));
        String str2 = this.A0B;
        r20.A00(A04(r41, r18, str2 != null ? 2ZT.A0J(r41, str2, 2132018419) : null));
        Context context = r14.A0B;
        Integer num = this.A0A;
        arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2JV(r110, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(A04(r41, r18, num != null ? 2ZT.A0J(r41, 0Ll.A00(18l.A0A(context), num, 1000, false, z, false), 2132039900) : null), r20), false), r13), false));
        return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
