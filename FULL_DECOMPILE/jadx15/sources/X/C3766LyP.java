package X;

import android.view.MotionEvent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3766LyP extends 1Nm {

    @Comparable(type = TonePalette.NEUTRAL)
    @Prop(resType = iHq.A09)
    public double A00;

    @Comparable(type = TonePalette.NEUTRAL)
    @Prop(resType = iHq.A09)
    public double A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Nmk A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NTN A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A08;

    public C3766LyP() {
        super("MontageComposeComponent");
        this.A08 = false;
    }

    public static Lf2 A04(1PS r10) {
        C3766LyP c3766LyP = new C3766LyP();
        Lf2 lf2 = new Lf2(c3766LyP, r10, 0);
        lf2.A03 = new String[]{"fbUserSession", "innerTilePadding", "migColorScheme", "model", "tileHeight", "tilePadding", "tileWidth"};
        BitSet bitSetA0y = Fv3.A0y(7);
        lf2.A02 = bitSetA0y;
        lf2.A01 = c3766LyP;
        lf2.A00 = r10;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lf2;
    }

    public static final 2Qk A05(1PS r2, MigColorScheme migColorScheme, Integer num, double d, double d2, int i, int i2) {
        2QF r0;
        2Qm r3 = Fv3.A0h(r2, migColorScheme, 2132869671);
        r3.A28();
        r3.A2F();
        Integer num2 = 0Rv.A0Y;
        r3.A2K(num == num2 ? 2132031497 : 2132031496);
        r3.A01.A0I = 2QN.A02;
        r3.A0W((((float) d) - (i * 2)) - (i2 * 2));
        r3.A2J(1);
        if (num == 0Rv.A00) {
            r3.A2J(3);
            r3.A0L();
            r3.A0S(((float) d2) * 0.5f);
            float f = i + i2;
            r3.A1a(2J8.A04, f);
            r3.A1a(2J8.A03, f);
        } else if (num == 0Rv.A0N) {
            r3.A2J(3);
            r3.A0p(8.0f);
            r3.A23();
        } else {
            if (num == 0Rv.A01) {
                r0 = 2QF.A04;
            } else if (num == num2) {
                r0 = 2QF.A0B;
            }
            r3.A2Q(r0);
        }
        r3.A01.A0E = 1VA.A03;
        return ANR.A0V(r3);
    }

    public static void A06(1PS r4, boolean z) {
        if (r4.A01 != null) {
            r4.A0R(new 2of(new Object[]{Boolean.valueOf(z), false}, 0), C3766LyP.class, "updateState:MontageComposeComponent.updatePressedState");
        }
    }

    public 1Jx A0w(1PS r43) {
        Integer num;
        2IP r1;
        int i;
        C3806Lz3 c3806Lz3 = (C3806Lz3) Fv5.A0J(r43);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A07;
        double d = this.A01;
        double d2 = this.A00;
        int i2 = this.A03;
        int i3 = this.A02;
        boolean z = this.A08;
        boolean z2 = c3806Lz3.A00;
        csz.A0q(fbUserSession, 1);
        csz.A0g(migColorScheme);
        18v r25 = 18v.A00(98841);
        User user = (User) 4HW.A0s(134);
        if (user == null) {
            return Fv8.A0a(1Rt.A02, false);
        }
        2pS r0 = new 2pS(r43, (String) null, 0);
        2JS r23 = 2JS.A04;
        ((2Ik) r0).A03 = r23;
        r0.A1Q(r43.A0B(C3766LyP.class, "MontageComposeComponent", -1336101728));
        r0.A1I(r43.A0A(C3766LyP.class, "MontageComposeComponent"));
        r0.A1Z(2J8.A02, i2);
        float f = i2 * 2;
        r0.A0f(((float) d) + f);
        18w r22 = 18w.A00(213005);
        if (z) {
            int iA09 = 18k.A09(1B2.A06(), 72622639937553773L);
            Integer[] numArrA00 = 0Rv.A00(5);
            int length = numArrA00.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    num = numArrA00[i4];
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i = 2;
                            break;
                        case 3:
                            i = 3;
                            break;
                        case 4:
                            i = 4;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i != iA09) {
                        i4++;
                    }
                } else {
                    num = 0Rv.A00;
                }
            }
        } else {
            num = 0Rv.A00;
        }
        float f2 = (float) d2;
        r0.A0S(f2 + f);
        ((2Ik) r0).A03 = r23;
        PicSquare picSquareA03 = user.A03();
        String strA05 = picSquareA03 != null ? picSquareA03.A01(((int) d2) * 3).url : user.A05();
        20X r21 = 1Rt.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        1Rt r12 = 2H1.A0E(r21, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(d2);
        1Rt r30 = 2H1.A09(r12, jDoubleToRawLongBits2);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r19 = Fv6.A0J(2H1.A0E(r21, jDoubleToRawLongBits), f2);
        C3406LsY c3406LsY = new C3406LsY();
        c3406LsY.A02 = fbUserSession;
        c3406LsY.A06 = strA05;
        c3406LsY.A01 = 12;
        c3406LsY.A04 = migColorScheme;
        c3406LsY.A00 = 1;
        c3406LsY.A05 = num;
        c3406LsY.A03 = r19;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3406LsY);
        r0.A27(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        2IP r2 = new 2IP(4bK.A02(r43, 2H1.A09(2H1.A0E(20Y.A0C(2QL.A0R(2QL.A06(20Y.A0G(r21, -16777216)), r23), z2 ? 0.2f : 0.0f), jDoubleToRawLongBits), jDoubleToRawLongBits2), "press"), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        Fzm fzmA04 = Fzl.A04(r43);
        fzmA04.A29(r2);
        fzmA04.A25(1.0f);
        fzmA04.A00.A00 = migColorScheme.DCs();
        AbstractC1603L6w.A1E(fzmA04, migColorScheme);
        r0.A27(fzmA04.A23());
        if (num == 0Rv.A0C || num == 0Rv.A01 || num == 0Rv.A0Y) {
            ArrayList arrayListA0z2 = 001.A0z();
            r22.get();
            if (!18k.A1Y(1B2.A06(), 72340005318759092L)) {
                arrayListA0z2.add(new GY6(fbUserSession, (1zx) r25.get(), r43.A0A(C3766LyP.class, "MontageComposeComponent"), migColorScheme, num, i2, i3));
            }
            arrayListA0z2.add(A05(r43, migColorScheme, num, d, d2, i2, i3));
            2JR r10 = 2JR.A07;
            1Rt r5 = 2QL.A08(2QL.A06(r21), Fv7.A0w(i2 + i3));
            ArrayList arrayListA0z3 = 001.A0z();
            Iterator it = arrayListA0z2.iterator();
            while (it.hasNext()) {
                Fv7.A1Y(arrayListA0z3, it);
            }
            r1 = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r23, r10, (5tT) null, (String) null, arrayListA0z3, false);
        } else if (num == 0Rv.A0N) {
            2JR r13 = 2JR.A03;
            1Rt r29 = Fv7.A0W(2QL.A06(r21));
            ArrayList arrayListA0z4 = 001.A0z();
            ArrayList arrayListA0z5 = 001.A0z();
            r22.get();
            if (!18k.A1Y(1B2.A06(), 72340005318759092L)) {
                arrayListA0z5.add(new GY6(fbUserSession, (1zx) r25.get(), r43.A0A(C3766LyP.class, "MontageComposeComponent"), migColorScheme, num, i2, i3));
            }
            arrayListA0z5.add(A05(r43, migColorScheme, num, d, d2, i2, i3));
            1Rt r8 = 2QL.A0U(r21, 2ZX.A03);
            ArrayList arrayListA0z6 = 001.A0z();
            Iterator it2 = arrayListA0z5.iterator();
            while (it2.hasNext()) {
                Fv7.A1Y(arrayListA0z6, it2);
            }
            arrayListA0z4.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r23, r13, (5tT) null, (String) null, arrayListA0z6, false));
            r1 = new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r23, r13, (5tT) null, (String) null, arrayListA0z4, false);
        } else {
            r22.get();
            if (!18k.A1Y(1B2.A06(), 72340005318759092L)) {
                r0.A27(new GY6(fbUserSession, (1zx) r25.get(), r43.A0A(C3766LyP.class, "MontageComposeComponent"), migColorScheme, num, i2, i3));
            }
            r0.A27(A05(r43, migColorScheme, num, d, d2, i2, i3));
            r1 = new 2IP(Fv4.A0S(2QL.A0J(2QL.A06(r21), Fv7.A0w((float) (0.66d * d)), 1S9.A06(Fv3.A03((float) (d2 * 0.66d)))), 9221401712017801217L), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        r0.A27(r1);
        return r0.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3806Lz3();
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1351902487) {
            C3766LyP c3766LyP = r5.A00.A01;
            NTN ntn = c3766LyP.A06;
            Nmk nmk = c3766LyP.A05;
            csz.A0f(nmk);
            if (ntn != null) {
                ntn.EV7(nmk.A05);
                return null;
            }
        } else {
            if (i == -1336101728) {
                1PS r3 = r5.A00.A00;
                MotionEvent motionEvent = ((1PO) obj).A00;
                boolean zA1T = 18m.A1T(r3, motionEvent);
                int action = motionEvent.getAction();
                if (action == 0) {
                    A06(r3, true);
                } else if (action == 1 || action == 3) {
                    A06(r3, zA1T);
                }
                return Boolean.valueOf(zA1T);
            }
            if (i == -1048037474) {
                7Bs.A1G(r5, obj);
            }
        }
        return null;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A04, Integer.valueOf(this.A02), Boolean.valueOf(this.A08), this.A06, this.A07, this.A05, Double.valueOf(this.A00), Integer.valueOf(this.A03), Double.valueOf(this.A01), 001.A0L()};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
