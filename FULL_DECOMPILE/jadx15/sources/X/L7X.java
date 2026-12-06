package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMediaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7X extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(C5303Mly c5303Mly) {
        super(0);
        this.$t = 34;
        this.A01 = c5303Mly;
        this.A00 = -1;
    }

    public static L7X A00(Object obj, int i, int i2) {
        return new L7X(obj, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        ArrayList arrayListA02;
        ArrayList arrayListA03;
        Drawable drawableMutate;
        Double dValueOf;
        Double dValueOf2;
        int i;
        M7D m7d;
        int i2;
        int size;
        List list;
        switch (this.$t) {
            case 0:
                ((C2911LkZ) this.A01).A01.setValue(Integer.valueOf(this.A00));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ((C2912Lka) this.A01).A01.setValue(Integer.valueOf(this.A00));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C2912Lka c2912Lka = (C2912Lka) this.A01;
                20X r5 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = c2912Lka.A03.iterator();
                while (it.hasNext()) {
                    it.next();
                    emx emxVar = c2912Lka.A02;
                    L7X l7x = new L7X(c2912Lka);
                    csz.A0n(emxVar);
                    csz.A0o((Object) null);
                    C2655LgR c2655LgR = new C2655LgR();
                    c2655LgR.A00 = emxVar;
                    c2655LgR.A01 = l7x;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2655LgR);
                }
                return Fv7.A0d(r5, arrayListA0z);
            case 3:
                C3339LrT c3339LrT = (C3339LrT) this.A01;
                long j = C3339LrT.A07;
                Fv3.A1Z(c3339LrT.A03, this.A00);
                return Unit.INSTANCE;
            case 4:
                AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) this.A01;
                1PS r4 = ((LH3) abstractC1833LGz).A02;
                return AbstractC1833LGz.A04(abstractC1833LGz.A03 != null ? AbstractC1833LGz.A01(abstractC1833LGz.A0A(C5000Mf9.A00), EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED, abstractC1833LGz, r4) : null, r4, this.A00);
            case 5:
                return new C1720LBm(this.A00, 0);
            case 6:
                return new C1720LBm(this.A00, 1);
            case 7:
                return null;
            case 8:
            case 14:
                ((View) this.A01).setVisibility(this.A00);
                return Unit.INSTANCE;
            case 9:
                int i3 = this.A00;
                if (i3 <= 0) {
                    return null;
                }
                L88.A00((2Vu) this.A01, i3, 2);
                return null;
            case 10:
                List list2 = (List) this.A01;
                int i4 = this.A00;
                arrayListA02 = 39B.A02(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    18l.A1P(it2.next(), Integer.valueOf(i4), arrayListA02);
                }
                return arrayListA02;
            case 11:
                List list3 = ((C3191Lp5) this.A01).A0B.A06;
                int i5 = this.A00;
                List listA1R = QJb.A1R(list3, i5);
                arrayListA03 = 39B.A02(listA1R);
                int iA0B = 0;
                for (Object obj : listA1R) {
                    int i6 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    Lc5 lc5 = (Lc5) obj;
                    int i7 = iA0B + i5;
                    csz.A0q(lc5, 0);
                    boolean z = false;
                    String str = lc5.A09;
                    if (str != null && !QJX.A19(str)) {
                        Uri uriA04 = null;
                        try {
                            uriA04 = 09E.A04(str);
                            break;
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 != null) {
                            z = true;
                        }
                    }
                    String str2 = lc5.A06;
                    Long l = lc5.A04;
                    long jLongValue = l != null ? l.longValue() * 1000 : 0L;
                    String str3 = lc5.A05;
                    String str4 = lc5.A07;
                    int iA01 = 18n.A01(lc5.A03);
                    Integer num = lc5.A01;
                    int iIntValue = num != null ? num.intValue() : 0;
                    MsgrQuicksnapMediaType msgrQuicksnapMediaType = z ? MsgrQuicksnapMediaType.A04 : MsgrQuicksnapMediaType.A03;
                    String str5 = z ? lc5.A09 : null;
                    String str6 = z ? lc5.A08 : null;
                    Integer num2 = lc5.A02;
                    MsgrQuicksnapMedia msgrQuicksnapMedia = new MsgrQuicksnapMedia(msgrQuicksnapMediaType, (Integer) null, z ? num2 != null ? 18m.A0d(num2) : null : null, str3, str4, str4, (String) null, str5, str6, (String) null, iA01, iIntValue, true);
                    EnumC4067MAm enumC4067MAm = i7 % 2 == 0 ? EnumC4067MAm.LEFT : EnumC4067MAm.RIGHT;
                    csz.A0q(str2, 0);
                    Lc3 lc3 = new Lc3();
                    lc3.A04 = str2;
                    lc3.A00 = jLongValue;
                    lc3.A05 = "";
                    lc3.A01 = msgrQuicksnapMedia;
                    lc3.A02 = enumC4067MAm;
                    lc3.A06 = false;
                    lc3.A08 = false;
                    lc3.A07 = false;
                    lc3.A03 = null;
                    iA0B = AbstractC1600L6t.A0B(lc3, arrayListA03, i6);
                }
                return arrayListA03;
            case 12:
                return Integer.valueOf(Fv5.A02((2Gk) this.A01, this.A00));
            case 13:
                C3452LtI c3452LtI = (C3452LtI) this.A01;
                if (!c3452LtI.A04) {
                    return null;
                }
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                int i8 = this.A00;
                gradientDrawableA09.setShape(1);
                gradientDrawableA09.setStroke(c3452LtI.A01, i8);
                return gradientDrawableA09;
            case 15:
                drawableMutate = 8sO.A02(((2Gk) this.A01).A0D, 2132542230).mutate();
                drawableMutate.setTint(this.A00);
                return drawableMutate;
            case 16:
                Fv3.A1R((2Vu) this.A01, this.A00);
                return Unit.INSTANCE;
            case 17:
                List list4 = ((C3079LnH) this.A01).A06;
                int i9 = this.A00;
                arrayListA02 = 39B.A02(list4);
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    String strA0n = 001.A0n(it3);
                    csz.A0q(strA0n, 0);
                    SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0n);
                    C5428Mpj c5428Mpj = new C5428Mpj();
                    c5428Mpj.A00 = i9;
                    AbstractC1603L6w.A13(spannableStringA0I, c5428Mpj);
                    arrayListA02.add(spannableStringA0I);
                }
                return arrayListA02;
            case 18:
                drawableMutate = AbstractC1601L6u.A0C((2Gk) this.A01, 2132476397);
                drawableMutate.setTint(this.A00);
                return drawableMutate;
            case 19:
                int i10 = this.A00;
                if (i10 == 1) {
                    dValueOf = Double.valueOf(135.0d);
                    dValueOf2 = Double.valueOf(215.0d);
                    i = 239;
                } else if (i10 != 2) {
                    dValueOf = Double.valueOf(100.0d);
                    dValueOf2 = Double.valueOf(168.0d);
                    i = 192;
                } else {
                    MZK mzk = (MZK) 195.A02(131344);
                    Context contextA06 = Fv3.A06(this.A01);
                    C2456LcN c2456LcN = new C2456LcN();
                    c2456LcN.A00 = 3.4f;
                    c2456LcN.A01 = 1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int iA00 = mzk.A00(contextA06, c2456LcN);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    float f = iA00;
                    int iA02 = Dhg.A02(f, 1.7777778f);
                    int iA03 = 0AL.A01(contextA06, f);
                    int iA04 = 0AL.A01(contextA06, iA02);
                    dValueOf = Double.valueOf(iA03);
                    dValueOf2 = Double.valueOf(iA04);
                    i = iA04 + 8 + 16;
                }
                return new 0Li(dValueOf, dValueOf2, Integer.valueOf(i));
            case 20:
                int i11 = this.A00;
                if (i11 >= 0) {
                    62i r2 = (62i) this.A01;
                    r2.A07(new NOK(r2, i11, 4));
                }
                return Unit.INSTANCE;
            case 21:
                9A6 r3 = Fv6.A0j();
                int i12 = this.A00;
                C4333MLe c4333MLe = (C4333MLe) this.A01;
                r3.setColor(i12);
                r3.setCornerRadius(c4333MLe.A03);
                return r3;
            case 22:
                C2375Lay c2375LayA03 = C3518LuN.A03(Fv3.A06(this.A01), 5, this.A00);
                if (c2375LayA03 != null) {
                    return Integer.valueOf(c2375LayA03.A00);
                }
                return null;
            case 23:
                C3136LoC c3136LoC = (C3136LoC) this.A01;
                List list5 = c3136LoC.A06;
                int i13 = this.A00;
                arrayListA03 = 39B.A02(list5);
                int iA0B2 = 0;
                int i14 = 0;
                for (Object obj2 : list5) {
                    int i15 = iA0B2 + 1;
                    if (iA0B2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    int iA05 = 001.A00(obj2);
                    int i16 = iA05 - i13;
                    if (i16 < 0) {
                        i16 = 0;
                    }
                    int i17 = i16 + i14;
                    String strName = iA0B2 == 0 ? "search" : ((GD7) c3136LoC.A05.get(iA0B2 - 1)).A05.name();
                    C4326MKx c4326MKx = new C4326MKx();
                    c4326MKx.A02 = strName;
                    c4326MKx.A01 = i14;
                    c4326MKx.A00 = iA05;
                    iA0B2 = AbstractC1600L6t.A0B(c4326MKx, arrayListA03, i15);
                    i14 = i17;
                }
                return arrayListA03;
            case 24:
                ((TextView) this.A01).setMaxLines(this.A00);
                return Unit.INSTANCE;
            case 25:
                Integer num3 = ((C3457LtN) this.A01).A06;
                int iIntValue2 = num3 != null ? num3.intValue() : this.A00;
                9A6 r0 = Fv6.A0j();
                AbstractC1602L6v.A1C(r0, iIntValue2);
                return r0;
            case 26:
                C3589LvW c3589LvW = (C3589LvW) this.A01;
                String str7 = c3589LvW.A03.A0D;
                if (str7 == null) {
                    str7 = "";
                }
                int i18 = this.A00;
                String strA0y = QJX.A0y(0SF.A0V(str7, i18), new char[]{'0'});
                if (strA0y.length() == 0) {
                    strA0y = "0";
                }
                if (strA0y.length() <= c3589LvW.A03.A01) {
                    c3589LvW.A02.A0B.invoke(strA0y);
                }
                c3589LvW.A02.A0C.invoke(String.valueOf(i18));
                return Unit.INSTANCE;
            case 27:
                Fv3.A1Z(((C3589LvW) this.A01).A02.A0A, this.A00);
                return Unit.INSTANCE;
            case 28:
                return new LEJ((1PX) this.A01, this.A00);
            case 29:
                Drawable drawableA0C = AbstractC1601L6u.A0C((2Gk) this.A01, 2132542445);
                AbstractC1602L6v.A1A(drawableA0C, this.A00);
                return drawableA0C;
            case 30:
            case 31:
                return 2ZT.A0F((2Gk) this.A01, this.A00);
            case 32:
                LDD ldd = ((C3226Lpe) this.A01).A00;
                int i19 = this.A00;
                if (ldd.A05.add(Integer.valueOf(i19)) && (m7d = (M7D) QJb.A13(((C4827McJ) ldd.A09.getValue()).A06, i19)) != null) {
                    C5328MmY c5328MmY = ldd.A04;
                    String str8 = m7d.A02;
                    String str9 = m7d.A04;
                    AoM aoMA05 = AoL.A05(c5328MmY.A01, true);
                    aoMA05.A07("102");
                    C5328MmY.A06(c5328MmY, aoMA05, "image_viewer_thumbnail_tap", str8);
                    if (str9 != null) {
                        aoMA05.A09("template_id", str9);
                    }
                    aoMA05.A09("thumbnail_index", String.valueOf(i19));
                    aoMA05.A03();
                }
                return Unit.INSTANCE;
            case 33:
                C2875Ljz c2875Ljz = (C2875Ljz) this.A01;
                List list6 = c2875Ljz.A02;
                int i20 = this.A00;
                ArrayList arrayListA04 = 39B.A02(list6);
                int iA0B3 = 0;
                for (Object obj3 : list6) {
                    int i21 = iA0B3 + 1;
                    if (iA0B3 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    MPK mpk = (MPK) obj3;
                    List list7 = c2875Ljz.A02;
                    int size2 = list7.size();
                    fu1 fu1Var = AbstractC5272Mky.A01;
                    int i22 = i20;
                    if (size2 != 1) {
                        i22 = iA0B3 * i20;
                    }
                    boolean z2 = true;
                    if (list7.size() != 1 && iA0B3 != 0) {
                        z2 = false;
                    }
                    csz.A0n(mpk);
                    MO9 mo9 = new MO9();
                    mo9.A01 = mpk;
                    mo9.A00 = i22;
                    mo9.A02 = z2;
                    iA0B3 = AbstractC1600L6t.A0B(mo9, arrayListA04, i21);
                }
                return arrayListA04;
            case 34:
                return new N13(new 2oY(this.A00), N13.A08, 0Rv.A1G, C5303Mly.A01((C5303Mly) this.A01, "(?<=[\\s*_~'\"(]|^)(`)(\\S(?:.*?\\S)??)(`)(?=[\\s\\w*_~,.;:!?'\")]|$)", 0), false, true, true, true);
            case 35:
                return AbstractC1602L6v.A0u(new C6063N0l(this.A00), 0Rv.A15, AbstractC1601L6u.A16((C5303Mly) this.A01, ""));
            case 36:
                MPG mpg = (MPG) QJb.A13((List) this.A01, this.A00);
                if (mpg != null) {
                    Iterator it4 = mpg.A02.iterator();
                    i2 = 0;
                    while (it4.hasNext()) {
                        InterfaceC6732NTa interfaceC6732NTaA00 = C5307Mm5.A00(it4);
                        if (interfaceC6732NTaA00 instanceof N69) {
                            list = ((N69) interfaceC6732NTaA00).A02;
                        } else {
                            if (interfaceC6732NTaA00 instanceof C6178N5i) {
                                list = ((C6178N5i) interfaceC6732NTaA00).A04;
                            } else {
                                size = 0;
                            }
                            i2 += size;
                        }
                        size = list.size();
                        i2 += size;
                    }
                } else {
                    i2 = 0;
                }
                return Integer.valueOf(i2);
            case 37:
                ArrayList arrayListA18 = QJb.A18(((C3580LvN) this.A01).A04, this.A00);
                arrayListA02 = 001.A0z();
                for (Object obj4 : arrayListA18) {
                    if (obj4 instanceof List) {
                        arrayListA02.add(obj4);
                    }
                }
                return arrayListA02;
            case 38:
                ArrayList arrayListA19 = QJb.A18(((C3581LvO) this.A01).A06, this.A00);
                arrayListA02 = 001.A0z();
                for (Object obj5 : arrayListA19) {
                    if (obj5 instanceof List) {
                        arrayListA02.add(obj5);
                    }
                }
                return arrayListA02;
            case 39:
                C3460LtQ c3460LtQ = (C3460LtQ) this.A01;
                long j2 = C3460LtQ.A0B;
                boolean z3 = c3460LtQ.A0A;
                int i23 = this.A00;
                if (!z3) {
                    i23 &= 16777215;
                }
                return new int[]{i23, i23};
            case 40:
                1Rt r1 = 2H1.A04(2H1.A0B(1Rt.A02, Fv5.A06(this.A00)), 100.0f);
                Float f2 = ((C5339Mmj) this.A01).A0B;
                return 2QL.A07(r1, f2 != null ? f2.floatValue() : 0.5625f);
            case 41:
                int iFzs = ((2Gk) this.A01).Fzs(2J6.A09());
                int i24 = this.A00;
                AUN aun = new AUN();
                aun.A01 = iFzs;
                aun.A00 = i24;
                aun.A02 = 2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aun;
            case 42:
                ((InterfaceC7027Nbw) this.A01).Ez0(this.A00);
                return Unit.INSTANCE;
            case 43:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            default:
                Fv3.A1Z((Function1) this.A01, this.A00);
                return Unit.INSTANCE;
            case 45:
                Fv3.A1Z(((C3094LnW) this.A01).A05, this.A00);
                return Unit.INSTANCE;
            case 46:
                C3112Lno c3112Lno = (C3112Lno) this.A01;
                if (c3112Lno.A01.A09) {
                    Fv3.A1Z(c3112Lno.A04, this.A00);
                }
                return Unit.INSTANCE;
            case 47:
                Fv3.A1Z(((C3455LtL) this.A01).A04, this.A00);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(2Gk r2, int i) {
        super(0);
        this.$t = i;
        this.A01 = r2;
        this.A00 = 2132476026;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(2Gk r2, int i, int i2) {
        super(0);
        this.$t = i2;
        switch (i2) {
            case 12:
            case 15:
            case 18:
            case 22:
            case 29:
            case 41:
                this.A01 = r2;
                this.A00 = i;
                break;
            default:
                this.A00 = i;
                this.A01 = r2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(2Vu r2, int i, int i2) {
        super(0);
        this.$t = i2;
        if (9 - i2 != 0) {
            this.A01 = r2;
            this.A00 = i;
        } else {
            this.A00 = i;
            this.A01 = r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(Object obj, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7X(C2912Lka c2912Lka) {
        super(0);
        this.$t = 1;
        this.A01 = c2912Lka;
        this.A00 = 0;
    }
}
