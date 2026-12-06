package X;

import android.content.Context;
import android.content.res.Resources;
import android.icu.text.BreakIterator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6560NMi extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6560NMi(2Gk r2, C3415Lsh c3415Lsh, List list, List list2, Function0 function0, Function1 function1) {
        super(0);
        this.$t = 3;
        this.A04 = list;
        this.A05 = r2;
        this.A06 = c3415Lsh;
        this.A03 = function0;
        this.A01 = list2;
        this.A00 = 20;
        this.A02 = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x017c  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    public final Object invoke() throws 0S4, 0Up {
        2Ib r3;
        float fFloatValue;
        int i;
        String strA04;
        String strA01;
        String strA0W;
        AudienceType audienceType;
        InterfaceC6668NQn interfaceC6668NQn;
        AudienceType audienceType2;
        ady adyVar;
        List listAsList;
        AudienceType audienceType3;
        Integer num;
        Integer num2;
        Integer num3;
        Object obj;
        switch (this.$t) {
            case 0:
                return V68.A00((Context) this.A01, (FbUserSession) this.A02, (V68) this.A06, (ViU) this.A03, (ViV) this.A04, (ViW) this.A05, this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                return 2KU.A02((Resources) this.A05, ((InterfaceC6752NTz) this.A01).At6(((LH3) this.A06).A02.A0B, (C5077MgZ) this.A02, (EnumC4248MHx) this.A03, (EnumC4250MHz) this.A04), this.A00);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A06;
                1PS r4 = ((LH3) abstractC1831LGx).A02;
                5T1 r5 = AbstractC4916Mdl.A01(r4, "FDSProfilePhotoWithBadge");
                r5.A26((3DF) this.A05);
                r5.A27(abstractC1831LGx.A0C);
                InterfaceC6722NSq interfaceC6722NSq = (InterfaceC6722NSq) this.A02;
                int i2 = this.A00;
                if (interfaceC6722NSq.DYl(i2) == null) {
                    r3 = interfaceC6722NSq.ASp((C4439MPo) ((1G5) this.A03).element, i2);
                } else {
                    csz.A0n(r4);
                    Number number = null;
                    2ZX r9 = 2ZX.A03;
                    r3 = interfaceC6722NSq.ASp((C4439MPo) ((1G5) this.A03).element, i2);
                    Float fDYl = interfaceC6722NSq.DYl(i2);
                    if (fDYl == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    float fFloatValue2 = fDYl.floatValue();
                    int i3 = abstractC1831LGx.A02;
                    Number number2 = (Number) this.A04;
                    if (number2 != null) {
                        fFloatValue = number2.floatValue();
                        number = number2;
                    } else {
                        fFloatValue = 0.0f;
                    }
                    MK2 mk2 = (MK2) this.A01;
                    if (mk2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    Integer num4 = mk2.A01;
                    csz.A0n(num4);
                    if (num4 == 0Rv.A0C) {
                        r3.A0L();
                        float f = i3 - fFloatValue2;
                        r3.A0s(f);
                        r3.A0r(f);
                    } else {
                        float f2 = fFloatValue2 / 2.0f;
                        float fFloatValue3 = number != null ? number.floatValue() : AbstractC4460MQl.A00(i3, f2, fFloatValue + f2);
                        r3.A1k(r9);
                        r3.A0h((-1.0f) * (fFloatValue2 + fFloatValue3));
                        r3.A0m(fFloatValue3 > 0.0f ? fFloatValue3 : 0.0f);
                        float f3 = i3;
                        if (num4 != 0Rv.A00) {
                            fFloatValue = f3 - (fFloatValue2 + fFloatValue);
                        }
                        r3.A0i(fFloatValue);
                    }
                }
                r5.A26(r3);
                return r5;
            case 3:
                List list = (List) this.A04;
                2Gk r10 = (2Gk) this.A05;
                List list2 = (List) this.A01;
                int i4 = this.A00;
                C3415Lsh c3415Lsh = (C3415Lsh) this.A06;
                Object obj2 = this.A02;
                ArrayList arrayListA02 = 39B.A02(list);
                int i5 = 0;
                for (Object obj3 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    AudiencePickerRow audiencePickerRow = (AudiencePickerRow) obj3;
                    AudienceSelection audienceSelection = audiencePickerRow.A01;
                    Integer num5 = audiencePickerRow.A02;
                    Integer num6 = 0Rv.A0C;
                    if (num5 == num6) {
                        strA04 = 2ZT.A0I(r10, 2132038094);
                        i = 0;
                    } else if (audienceSelection != null) {
                        AudienceType audienceType4 = audienceSelection.A00;
                        i = 0;
                        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = audiencePickerRow.A00;
                        if (msgrQuicksnapAudienceList == null || (strA01 = Rf5.A01(r10.A0D.A0B, msgrQuicksnapAudienceList)) == null) {
                            strA01 = audienceSelection.A02;
                            if (QJX.A19(strA01)) {
                                strA01 = null;
                            }
                        }
                        strA04 = RpZ.A04(r10, audienceType4, strA01);
                    } else {
                        i = 0;
                        strA04 = "";
                    }
                    if (audienceSelection != null) {
                        strA0W = 18n.A0W(":", audienceSelection.A04, 001.A0t(audienceSelection.A00, "audience:"));
                        audienceType = audienceSelection.A00;
                    } else {
                        strA0W = "create_list";
                        audienceType = null;
                    }
                    AudienceType audienceType5 = AudienceType.A04;
                    String strA0b = strA04;
                    if (audienceType == audienceType5) {
                        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                        characterInstance.setText(strA04);
                        List listA09 = 1qe.A09(1qe.A0K(1ft.A01(C1617L7k.A04(AbstractC1600L6t.A14(characterInstance, 48), 76)), 15));
                        if (listA09.size() > 14) {
                            strA0b = 0SF.A0b(QJX.A0Z(strA04.substring(i, 7Bt.A0A(listA09, 13))).toString(), "…");
                        }
                    }
                    RAV rav = (RAV) list2.get(i5);
                    if (num5 == num6) {
                        adyVar = ady.AGX;
                    } else {
                        if (audienceSelection == null || (audienceType2 = audienceSelection.A00) == null) {
                            interfaceC6668NQn = null;
                        } else {
                            int iOrdinal = audienceType2.ordinal();
                            if (iOrdinal == i) {
                                adyVar = ady.AB7;
                            } else if (iOrdinal == 2) {
                                adyVar = ady.A9v;
                            } else if (iOrdinal == 1) {
                                adz adzVar = adz.A03;
                                C5834MwI c5834MwI = new C5834MwI();
                                c5834MwI.A00 = adzVar;
                                obj = c5834MwI;
                                $StoreFenceHelper.DUMMY_VOLATILE = i;
                                interfaceC6668NQn = (InterfaceC6668NQn) obj;
                            } else if (iOrdinal != 3) {
                                if (iOrdinal != 4) {
                                    throw 18k.A1A();
                                }
                                if (rav == null) {
                                    adyVar = ady.AA9;
                                } else {
                                    2IP r2 = RpZ.A01(r10, rav, i4);
                                    C5833MwH c5833MwH = new C5833MwH();
                                    c5833MwH.A00 = r2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = i;
                                    interfaceC6668NQn = c5833MwH;
                                }
                            } else if (rav == null) {
                                adyVar = ady.AIS;
                            } else {
                                2IP r6 = RpZ.A01(r10, rav, i4);
                                C5833MwH c5833MwH2 = new C5833MwH();
                                c5833MwH2.A00 = r6;
                                $StoreFenceHelper.DUMMY_VOLATILE = i;
                                interfaceC6668NQn = c5833MwH2;
                            }
                        }
                        listAsList = Arrays.asList(AudienceType.A02, AudienceType.A03, audienceType5);
                        if (audienceSelection != null) {
                            audienceType3 = audienceSelection.A00;
                        } else {
                            audienceType3 = null;
                        }
                        if (QJb.A1f(listAsList, audienceType3)) {
                            num = 0Rv.A01;
                        } else {
                            num = 0Rv.A00;
                        }
                        num2 = 0Rv.A00;
                        if (num5 == num2) {
                            num3 = num2;
                        } else {
                            num3 = 0Rv.A01;
                        }
                        arrayListA02.add(new C4674MYw(interfaceC6668NQn, num2, num, num3, strA0W, strA0b, strA04, C1664L9f.A03(obj2, audiencePickerRow, 1), null, c3415Lsh.A06));
                        i5 = i6;
                    }
                    C5835MwJ c5835MwJ = new C5835MwJ();
                    c5835MwJ.A00 = adyVar;
                    obj = c5835MwJ;
                    $StoreFenceHelper.DUMMY_VOLATILE = i;
                    interfaceC6668NQn = (InterfaceC6668NQn) obj;
                    listAsList = Arrays.asList(AudienceType.A02, AudienceType.A03, audienceType5);
                    if (audienceSelection != null) {
                        audienceType3 = audienceSelection.A00;
                    } else {
                        audienceType3 = null;
                    }
                    if (QJb.A1f(listAsList, audienceType3)) {
                        num = 0Rv.A01;
                    } else {
                        num = 0Rv.A00;
                    }
                    num2 = 0Rv.A00;
                    if (num5 == num2) {
                        num3 = num2;
                    } else {
                        num3 = 0Rv.A01;
                    }
                    arrayListA02.add(new C4674MYw(interfaceC6668NQn, num2, num, num3, strA0W, strA0b, strA04, C1664L9f.A03(obj2, audiencePickerRow, 1), null, c3415Lsh.A06));
                    i5 = i6;
                }
                String strA0I = 2ZT.A0I(r10, 2132038091);
                Integer num7 = 0Rv.A0C;
                return QJb.A1E(new C4674MYw(null, num7, num7, 0Rv.A01, "see_all", strA0I, strA0I, (Function0) this.A03, null, c3415Lsh.A06), arrayListA02);
            default:
                C3184Loy c3184Loy = (C3184Loy) this.A06;
                M4Q m4q = (M4Q) QJb.A13(c3184Loy.A0I, c3184Loy.A04);
                Iterator it = c3184Loy.A0H.iterator();
                int i7 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i7 = -1;
                    } else if (!((MYH) it.next()).A00.equals(m4q != null ? m4q.A03 : null)) {
                        i7++;
                    }
                }
                if (AbstractC1602L6v.A1Z(this.A03) && i7 > -1) {
                    2Vu r7 = (2Vu) this.A01;
                    if (Fv7.A04(r7) != c3184Loy.A04) {
                        2Vu r8 = (2Vu) this.A02;
                        boolean zA1X = 4HX.A1X(r8);
                        62i r11 = (62i) this.A05;
                        int i8 = this.A00;
                        if (zA1X) {
                            r11.A04(0Rv.A0C, i7, i8);
                        } else {
                            r11.A02(i7, i8);
                            r8.A00();
                        }
                        C1612L7f.A04(r7, c3184Loy, 83);
                        L82.A02((2Vu) this.A04, 94);
                    }
                }
                return C6567NMp.A00(86);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6560NMi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A06 = obj3;
        this.A01 = obj;
        this.A00 = i;
        this.A03 = obj4;
        this.A05 = obj6;
        this.A04 = obj5;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6560NMi(2Vu r2, 2Vu r3, 2Vu r4, 2Vu r5, 62i r6, C3184Loy c3184Loy) {
        super(0);
        this.$t = 4;
        this.A06 = c3184Loy;
        this.A03 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A05 = r6;
        this.A00 = -400;
        this.A04 = r5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6560NMi(InterfaceC6722NSq interfaceC6722NSq, AbstractC1831LGx abstractC1831LGx, MK2 mk2, 3DF r5, 1G5 r6, int i) {
        super(0);
        this.$t = 2;
        this.A06 = abstractC1831LGx;
        this.A05 = r5;
        this.A02 = interfaceC6722NSq;
        this.A00 = i;
        this.A03 = r6;
        this.A04 = null;
        this.A01 = mk2;
    }
}
