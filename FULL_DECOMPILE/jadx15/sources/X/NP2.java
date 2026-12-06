package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP2 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP2(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(2);
        this.$t = i;
        this.A04 = obj3;
        this.A02 = obj5;
        this.A03 = obj;
        this.A00 = obj2;
        this.A01 = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x024f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0254  */
    /* JADX WARN: Code duplicated, block: B:78:0x0286  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String strA03;
        EnumC4080MBa enumC4080MBa;
        02y r0;
        int i;
        Object obj3;
        switch (this.$t) {
            case 0:
                MYH myh = (MYH) obj2;
                boolean zA1Q = 18m.A1Q(obj, myh);
                int i2 = 0;
                if (myh instanceof M4Q) {
                    C3184Loy c3184Loy = (C3184Loy) this.A04;
                    Iterator it = c3184Loy.A0I.iterator();
                    while (it.hasNext() && !((MYH) it.next()).A00.equals(myh.A00)) {
                    }
                    Function1 function1 = c3184Loy.A0D;
                    C4731Maj c4731Maj = c3184Loy.A07;
                    MGY mgy = MGY.A2p;
                    20X r1 = 1Rt.A02;
                    csz.A0q(function1, zA1Q ? 1 : 0);
                    csz.A0j(c4731Maj);
                    C3019LmJ c3019LmJ = new C3019LmJ();
                    c3019LmJ.A03 = (M4Q) myh;
                    c3019LmJ.A05 = function1;
                    c3019LmJ.A00 = 2132018719;
                    c3019LmJ.A04 = mgy;
                    c3019LmJ.A01 = r1;
                    c3019LmJ.A02 = c4731Maj;
                    obj3 = c3019LmJ;
                } else if (myh instanceof M4L) {
                    C3184Loy c3184Loy2 = (C3184Loy) this.A04;
                    Iterator it2 = c3184Loy2.A0I.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                        } else if (!((M4Q) it2.next()).A03.equals(((M4L) myh).A01)) {
                            i2++;
                        }
                    }
                    Function1 function2 = (Function1) this.A02;
                    L82 l82A01 = L82.A01(97);
                    C4731Maj c4731Maj2 = c3184Loy2.A07;
                    csz.A0q(function2, zA1Q ? 1 : 0);
                    csz.A0h(c4731Maj2);
                    C3054Lms c3054Lms = new C3054Lms();
                    c3054Lms.A03 = (M4L) myh;
                    c3054Lms.A04 = function2;
                    c3054Lms.A05 = l82A01;
                    c3054Lms.A00 = i2;
                    c3054Lms.A02 = c4731Maj2;
                    c3054Lms.A06 = zA1Q;
                    c3054Lms.A01 = 10;
                    obj3 = c3054Lms;
                } else {
                    if (myh instanceof M4P) {
                        C3184Loy c3184Loy3 = (C3184Loy) this.A04;
                        Iterator it3 = c3184Loy3.A0I.iterator();
                        while (it3.hasNext()) {
                            if (((M4Q) it3.next()).A03.equals(((M4P) myh).A08)) {
                                return new C3463LtT((Drawable) this.A03, (1Rt) this.A00, (1Rt) ((java.util.Map) this.A01).get(myh.A00), null, c3184Loy3.A07, (M4P) myh, null, (Function1) this.A02, null, i2, false, false);
                            }
                            i2++;
                        }
                        i2 = -1;
                        return new C3463LtT((Drawable) this.A03, (1Rt) this.A00, (1Rt) ((java.util.Map) this.A01).get(myh.A00), null, c3184Loy3.A07, (M4P) myh, null, (Function1) this.A02, null, i2, false, false);
                    }
                    if (!(myh instanceof M4M)) {
                        return Fv8.A0a(2H1.A09(Fv3.A0T(), 2J6.A09()), false);
                    }
                    M4M m4m = (M4M) myh;
                    Function1 function3 = (Function1) this.A02;
                    csz.A0q(m4m, 0);
                    csz.A0q(function3, zA1Q ? 1 : 0);
                    C2700LhA c2700LhA = new C2700LhA();
                    c2700LhA.A00 = m4m;
                    c2700LhA.A01 = function3;
                    obj3 = c2700LhA;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case TonePalette.NEUTRAL /* 1 */:
                MPx mPx = (MPx) obj;
                int iA00 = 001.A00(obj2);
                csz.A0q(mPx, 0);
                C3283LqZ c3283LqZ = (C3283LqZ) this.A04;
                CanvasCreationViewModel canvasCreationViewModel = c3283LqZ.A01;
                2Vu r8 = (2Vu) this.A01;
                C4447MPw c4447MPw = (C4447MPw) this.A02;
                if (c4447MPw == null) {
                    throw 001.A0P();
                }
                C5160Mhz c5160Mhz = new C5160Mhz(null, 0Rv.A00, mPx.A00, mPx.A04, mPx.A05, mPx.A01, mPx.A03, mPx.A02, mPx.A06, null);
                String string = this.A00.toString();
                2Vu r13 = (2Vu) this.A03;
                String str = c5160Mhz.A06;
                java.util.Map map = (java.util.Map) r13.getValue();
                EnumC4208MGa enumC4208MGa = c4447MPw.A02;
                Collection collection = (Collection) map.get(enumC4208MGa);
                ArrayList arrayListA11 = collection != null ? 001.A11(collection) : 001.A0z();
                if ((arrayListA11 instanceof Collection) && arrayListA11.isEmpty()) {
                    i = c4447MPw.A00;
                    if (i <= -1) {
                        String strA15 = 4HW.A15(c4447MPw.A06);
                        C6088N1m c6088N1m = new C6088N1m();
                        c6088N1m.A00 = i;
                        c6088N1m.A01 = strA15;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        canvasCreationViewModel.A06(c6088N1m);
                        r0 = 02y.A00(str, EnumC4080MBa.MAX_SELECTED_ERROR);
                    } else if (i > arrayListA11.size()) {
                        arrayListA11.add(c5160Mhz);
                        if (QJX.A1K(str, "{subject}", false)) {
                            strA03 = 3C9.A0I(str, "{subject}", string);
                        } else {
                            strA03 = AbstractC1600L6t.A11(string, str);
                        }
                        enumC4080MBa = EnumC4080MBa.ADDED;
                        r0 = 02y.A00(strA03, enumC4080MBa);
                    } else if (i == 1) {
                        String strA16 = 4HW.A15(c4447MPw.A06);
                        C6088N1m c6088N1m2 = new C6088N1m();
                        c6088N1m2.A00 = i;
                        c6088N1m2.A01 = strA16;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        canvasCreationViewModel.A06(c6088N1m2);
                        r0 = 02y.A00(str, EnumC4080MBa.MAX_SELECTED_ERROR);
                    } else {
                        String strA17 = 4HW.A15(c4447MPw.A06);
                        C6088N1m c6088N1m3 = new C6088N1m();
                        c6088N1m3.A00 = i;
                        c6088N1m3.A01 = strA17;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        canvasCreationViewModel.A06(c6088N1m3);
                        r0 = 02y.A00(str, EnumC4080MBa.MAX_SELECTED_ERROR);
                    }
                } else {
                    Iterator it4 = arrayListA11.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            i = c4447MPw.A00;
                            if (i <= -1) {
                                String strA18 = 4HW.A15(c4447MPw.A06);
                                C6088N1m c6088N1m4 = new C6088N1m();
                                c6088N1m4.A00 = i;
                                c6088N1m4.A01 = strA18;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                canvasCreationViewModel.A06(c6088N1m4);
                                r0 = 02y.A00(str, EnumC4080MBa.MAX_SELECTED_ERROR);
                            } else if (i > arrayListA11.size()) {
                                arrayListA11.add(c5160Mhz);
                                if (QJX.A1K(str, "{subject}", false)) {
                                    strA03 = 3C9.A0I(str, "{subject}", string);
                                } else {
                                    strA03 = AbstractC1600L6t.A11(string, str);
                                }
                                enumC4080MBa = EnumC4080MBa.ADDED;
                            } else if (i == 1 || arrayListA11.size() != 1) {
                                String strA19 = 4HW.A15(c4447MPw.A06);
                                C6088N1m c6088N1m5 = new C6088N1m();
                                c6088N1m5.A00 = i;
                                c6088N1m5.A01 = strA19;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                canvasCreationViewModel.A06(c6088N1m5);
                                r0 = 02y.A00(str, EnumC4080MBa.MAX_SELECTED_ERROR);
                            } else {
                                C5160Mhz c5160Mhz2 = (C5160Mhz) arrayListA11.remove(0);
                                arrayListA11.add(c5160Mhz);
                                String strA04 = C3283LqZ.A03(c5160Mhz2.A06, string);
                                r0 = 02y.A00(QJX.A1K(str, "{subject}", false) ? 3C9.A0I(str, "{subject}", strA04) : AbstractC1600L6t.A11(strA04, str), EnumC4080MBa.ADDED);
                            }
                        } else if (csz.areEqual(((C5160Mhz) it4.next()).A08, c5160Mhz.A08)) {
                            arrayListA11.remove(c5160Mhz);
                            strA03 = C3283LqZ.A03(str, string);
                            enumC4080MBa = EnumC4080MBa.REMOVED;
                        }
                        r0 = 02y.A00(strA03, enumC4080MBa);
                    }
                }
                Object obj4 = r0.first;
                if (r0.second != EnumC4080MBa.MAX_SELECTED_ERROR) {
                    LinkedHashMap linkedHashMapA0A = 4NS.A0A((java.util.Map) r13.getValue());
                    linkedHashMapA0A.put(enumC4208MGa, EyS.A02(arrayListA11));
                    C6613NOk.A05(r13, linkedHashMapA0A, 5);
                    CanvasCreationViewModel canvasCreationViewModel2 = c3283LqZ.A01;
                    ANM anmA07 = EyS.A07(linkedHashMapA0A);
                    csz.A0q(anmA07, 0);
                    canvasCreationViewModel2.A0G = anmA07;
                    CharSequence charSequence = (CharSequence) obj4;
                    csz.A0q(charSequence, 0);
                    L82.A02(r8, 143);
                    c3283LqZ.A01.A07(charSequence);
                }
                String str2 = c4447MPw.A06;
                String str3 = mPx.A06;
                if (str3 == null) {
                    str3 = mPx.A00;
                }
                CanvasCreationViewModel canvasCreationViewModel3 = c3283LqZ.A01;
                csz.A0o(str3);
                C6085N1j c6085N1j = (C6085N1j) canvasCreationViewModel3.A02;
                java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
                mapA00.put("suggestion_section", str2);
                AbstractC1601L6u.A1W("suggestion_type", "tile", str3, mapA00);
                AbstractC1603L6w.A1R(str3, mapA00, iA00);
                C6085N1j.A04(c6085N1j, "suggestion_tile_tap", false);
                return Unit.INSTANCE;
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                1Rt r11 = (1Rt) obj2;
                return C3614Lvv.A04((2Gk) this.A02, (2Vu) this.A01, (2Vu) this.A00, r11, (C3614Lvv) this.A04, charSequence2, (Hq6) this.A03, 18m.A1S(charSequence2, r11));
        }
    }
}
