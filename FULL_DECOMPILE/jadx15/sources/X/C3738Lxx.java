package X;

import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lxx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3738Lxx extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4351MLy A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4716MaT A03;

    public C3738Lxx() {
        super("FDSPeoplePickerPatternPersonTileComponent");
    }

    public static final C1826LGs A04(1PS r3, CharSequence charSequence) {
        C1826LGs c1826LGs = new C1826LGs(r3);
        if (charSequence == null) {
            ((AbstractC5347Mmr) c1826LGs).A00 = true;
        }
        c1826LGs.A06 = charSequence;
        c1826LGs.A03 = MEL.BODY4_LINK;
        c1826LGs.A0H(60.0f);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A03(MDF.A02);
        c5174MiEA00.A04 = TextUtils.TruncateAt.END;
        c5174MiEA00.A01 = 2;
        c1826LGs.A04 = c5174MiEA00.A01();
        c1826LGs.A0X(2J8.A04, 20.0f);
        return c1826LGs;
    }

    public 1Jx A0x(1PS r37, int i, int i2) {
        1Jx r0;
        iDZ idzA0J = Fv5.A0J(r37);
        C4716MaT c4716MaT = this.A03;
        CallerContext callerContext = this.A01;
        int i3 = this.A00;
        1Nv r12 = idzA0J.A00;
        Fv6.A1Z(c4716MaT, callerContext, r12);
        if (r12.A00 <= 0 && (r0 = A04(r37, "\n").A0D(CallerContext.A08)) != null) {
            r0.measure(r37, 0, 0, r12);
        }
        EnumC4154MDx enumC4154MDx = c4716MaT.A01 == 0Rv.A00 ? EnumC4154MDx.A02 : EnumC4154MDx.A03;
        String strA0V = 0SF.A0V("selected_person_", i3);
        20X r1 = 1Rt.A02;
        long jA0c = 2J6.A0c(10.0f);
        1Rt r26 = 20Y.A0S(2H1.A0R(r1, 1S9.A06(jA0c)), "fds_people_picker_pattern_person_tile_component");
        ArrayList arrayListA0z = 001.A0z();
        LI1 li1 = new LI1(r37);
        li1.A04 = 09E.A04(c4716MaT.A04);
        li1.A0I(2132023767);
        csz.A0n(enumC4154MDx);
        li1.A09 = enumC4154MDx;
        ((AbstractC1831LGx) li1).A02 = EnumC4133MDc.SIZE_60.sizeDip;
        li1.A0L(2J8.A03, 10.0f);
        li1.A0L(2J8.A04, 20.0f);
        LH3.A09(callerContext, li1, arrayListA0z);
        CharSequence charSequence = c4716MaT.A00;
        C1826LGs c1826LGsA04 = A04(r37, charSequence);
        int i4 = r12.A00;
        if (i4 > 0) {
            LH3.A08(c1826LGsA04).A15(i4);
        }
        LH3.A09(CallerContext.A08, c1826LGsA04, arrayListA0z);
        String str = c4716MaT.A03;
        if (str == null) {
            str = "";
        }
        1Rt r16 = AbstractC1602L6v.A0c(2Jv.A07(Fv3.A0U(20Y.A0T(2QL.A0B(Fv6.A0T(2QL.A06(r1), 2J6.A0U()), 1S9.A05(20.0f)), new 4bJ(r37.A0C(C3738Lxx.class, "FDSPeoplePickerPatternPersonTileComponent", new Object[]{c4716MaT}, -1351902487), true))), 8sO.A05(r37, charSequence, 2132023768)), jA0c);
        ArrayList arrayListA0z2 = 001.A0z();
        C1840LHs c1840LHs = new C1840LHs(r37);
        c1840LHs.A0V(ady.A76);
        c1840LHs.A0W(EnumC4250MHz.FILLED);
        ((AbstractC1819LGl) c1840LHs).A03 = EnumC4248MHx.SIZE_8;
        ((AbstractC1819LGl) c1840LHs).A01 = 20;
        c1840LHs.A0Y(1js.A1e);
        c1840LHs.A0X(1js.A2N);
        LH3.A09(callerContext, c1840LHs, arrayListA0z2);
        2IP r15 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        AjZ.A00(r15, str);
        arrayListA0z.add(r15);
        2IP r2 = new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        AjZ.A00(r2, strA0V);
        return r2;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new iDZ();
    }

    public Object A11(5nA r6, Object obj) {
        int i = r6.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                7Bs.A1G(r6, obj);
            }
            return null;
        }
        C3738Lxx c3738Lxx = r6.A00.A01;
        Object obj2 = r6.A03[0];
        C4351MLy c4351MLy = c3738Lxx.A02;
        boolean zA1Z = ANS.A1Z(c4351MLy, obj2);
        MYO myo = new MYO();
        myo.A00 = obj2;
        myo.A03 = zA1Z;
        myo.A01 = "hscroll_item_deselected";
        c4351MLy.A00(myo);
        return null;
    }

    public void A14(1PS r3, 2vS r4) {
        1Nv r0 = new 1Nv();
        r0.A01 = -1;
        r0.A00 = -1;
        ((iDZ) r4).A00 = r0;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), this.A03, this.A02};
    }
}
