package X;

import android.os.Handler;
import androidx.compose.runtime.MutableState;
import app.hushmessenger.extension.TonePalette;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7Q extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7Q(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(1);
        this.$t = i;
        this.A07 = obj8;
        this.A00 = obj5;
        this.A02 = obj7;
        this.A06 = obj6;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A04 = obj;
        this.A05 = obj4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:113:0x0396  */
    /* JADX WARN: Code duplicated, block: B:121:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:126:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0208  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:80:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:83:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d6  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean z;
        boolean z2;
        boolean z3;
        5Yu r1;
        GalleryMediaItem galleryMediaItemA05;
        C2451LcI c2451LcI;
        Function1 function1;
        String str;
        ArrayList arrayListA0z;
        Function1 function2;
        switch (this.$t) {
            case 0:
                csz.A0q(obj, 0);
                if (!((AtomicBoolean) Fv3.A0w(this.A03)).get() && !((AtomicBoolean) Fv3.A0w(this.A02)).get() && ((AtomicBoolean) Fv3.A0w(this.A04)).getAndSet(false) && (function2 = ((LHW) this.A07).A02) != null) {
                    function2.invoke(obj);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(obj);
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A07;
                c3191Lp5.A0F.invoke();
                Set set = (Set) this.A02;
                set.remove(obj);
                Set set2 = (Set) this.A03;
                set2.add(obj);
                ML6 ml6 = (ML6) this.A00;
                List list = ml6.A01;
                if (list.indexOf(obj) != -1) {
                    Set set3 = ml6.A03;
                    if (set3.contains(obj)) {
                        arrayListA0z = QJa.A00;
                    } else {
                        Set set4 = ml6.A02;
                        if (set4.add(obj)) {
                            arrayListA0z = 001.A0z();
                            while (ml6.A00 < list.size()) {
                                Object obj2 = list.get(ml6.A00);
                                if (!set3.contains(obj2)) {
                                    if (set4.remove(obj2)) {
                                        set3.add(obj2);
                                        arrayListA0z.add(obj2);
                                    }
                                }
                                ml6.A00++;
                            }
                        } else {
                            arrayListA0z = QJa.A00;
                        }
                    }
                } else {
                    arrayListA0z = QJa.A00;
                }
                set2.removeAll(QJb.A1Z(arrayListA0z));
                Set setA1Z = QJb.A1Z(set);
                Set setA1Z2 = QJb.A1Z(set2);
                C6614NOl.A04((2Vu) this.A05, setA1Z2, 62);
                C6614NOl.A04((2Vu) this.A01, ml6, 63);
                Function1 function3 = c3191Lp5.A0J;
                Iterator it = arrayListA0z.iterator();
                while (it.hasNext()) {
                    function3.invoke(it.next());
                }
                boolean zA1R = ANS.A1R(ml6.A00, 7Br.A08(this.A06));
                18l.A1V(zA1R, c3191Lp5.A0G);
                if (!zA1R) {
                    ((fum) this.A04).invoke(Integer.valueOf(ml6.A00), 1F8.A00(setA1Z2, setA1Z));
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2J3 r10 = (2J3) obj;
                csz.A0n(r10);
                C3074LnC c3074LnC = (C3074LnC) this.A07;
                List list2 = c3074LnC.A03;
                List list3 = (List) this.A03;
                Set set5 = (Set) this.A02;
                Object obj3 = this.A04;
                Object obj4 = this.A01;
                Object obj5 = this.A06;
                fum fumVar = (fum) this.A00;
                Object obj6 = this.A05;
                int i = 0;
                for (Object obj7 : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    Lc3 lc3 = (Lc3) obj7;
                    MLP mlp = (MLP) list3.get(i);
                    boolean z4 = c3074LnC.A05;
                    if (z4) {
                        z = mlp.A00 + c3074LnC.A00 >= 3;
                    }
                    if (mlp.A03 && !z) {
                        String str2 = lc3.A04;
                        int i3 = mlp.A00;
                        int i4 = c3074LnC.A00;
                        int i5 = i3 + i4;
                        MLO mloA00 = AbstractC5014MfN.A00(i5, c3074LnC.A01, c3074LnC.A06, z4);
                        Function1 function4 = c3074LnC.A04;
                        float f = mloA00.A00;
                        float f2 = mloA00.A01;
                        float f3 = mloA00.A03;
                        float f4 = mloA00.A04;
                        float f5 = mloA00.A02;
                        if (mlp.A02) {
                            z2 = i4 == 0;
                        }
                        boolean z5 = mlp.A01;
                        if (mlp.A04) {
                            z3 = i4 == 0;
                        }
                        boolean z6 = !set5.isEmpty();
                        NMQ nmq = new NMQ(obj3, obj4, c3074LnC, obj5, str2, 0);
                        NMK nmk = new NMK(str2, fumVar, i5, 4);
                        C6516NKq c6516NKq = new C6516NKq(str2, obj6, 3);
                        C6516NKq c6516NKq2 = new C6516NKq(str2, obj6, 4);
                        C4343MLo c4343MLo = new C4343MLo();
                        c4343MLo.A05 = lc3;
                        c4343MLo.A00 = f;
                        c4343MLo.A01 = f2;
                        c4343MLo.A03 = f3;
                        c4343MLo.A04 = f4;
                        c4343MLo.A02 = f5;
                        c4343MLo.A0C = z2;
                        c4343MLo.A0B = z5;
                        c4343MLo.A0D = z3;
                        c4343MLo.A0A = z6;
                        c4343MLo.A06 = nmq;
                        c4343MLo.A09 = nmk;
                        c4343MLo.A08 = c6516NKq;
                        c4343MLo.A07 = c6516NKq2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r10.A00((1Jx) function4.invoke(c4343MLo), str2, AbstractC1600L6t.A0C(c3074LnC.A03, i));
                    }
                    i = i2;
                }
                break;
            case 3:
                2np r2 = (2np) this.A02;
                boolean zA1a = Fv7.A1a(r2);
                r2.A02();
                2np r3 = (2np) this.A04;
                Object objA0u = Fv3.A0u(r3);
                2np r4 = (2np) this.A06;
                Object objA0u2 = Fv3.A0u(r4);
                Object obj8 = null;
                r3.A03((Object) null);
                r4.A03((Object) null);
                for (Object obj9 : (List) this.A03) {
                    if (csz.areEqual(((C2451LcI) obj9).A02, obj)) {
                        obj8 = obj9;
                        c2451LcI = (C2451LcI) obj8;
                        if (c2451LcI != null) {
                            if (objA0u != null) {
                                ANR.A1M(this.A00, objA0u);
                            } else {
                                if (objA0u2 != null) {
                                    function1 = (Function1) this.A00;
                                    str = c2451LcI.A02;
                                } else if (zA1a) {
                                    if (18m.A1b((Function0) this.A01)) {
                                        ((Function1) this.A00).invoke(c2451LcI.A02);
                                        ((C3170Lok) this.A07).A0C.invoke(c2451LcI, EnumC4073MAt.SWIPE);
                                    } else {
                                        function1 = (Function1) this.A05;
                                        str = ((C3170Lok) this.A07).A05;
                                    }
                                }
                                function1.invoke(str);
                            }
                        }
                        break;
                    }
                }
                c2451LcI = (C2451LcI) obj8;
                if (c2451LcI != null) {
                    if (objA0u != null) {
                        ANR.A1M(this.A00, objA0u);
                    } else {
                        if (objA0u2 != null) {
                            function1 = (Function1) this.A00;
                            str = c2451LcI.A02;
                        } else if (zA1a) {
                            if (18m.A1b((Function0) this.A01)) {
                                ((Function1) this.A00).invoke(c2451LcI.A02);
                                ((C3170Lok) this.A07).A0C.invoke(c2451LcI, EnumC4073MAt.SWIPE);
                            } else {
                                function1 = (Function1) this.A05;
                                str = ((C3170Lok) this.A07).A05;
                            }
                        }
                        function1.invoke(str);
                    }
                }
                break;
            case 4:
                int iA00 = 001.A00(obj);
                Fwl fwl = (Fwl) this.A07;
                AV5 av5 = Fwl.A0P;
                if (fwl.A0L) {
                    2Vu r5 = (2Vu) this.A00;
                    if (!4HX.A1X(r5)) {
                        5Yu r6 = (5Yu) this.A02;
                        if ((r6 != null ? r6.A04() : 0) > fwl.A00) {
                            r5.A00();
                        }
                    }
                }
                if (!fwl.A0K && iA00 >= 0 && (r1 = (5Yu) this.A02) != null && (galleryMediaItemA05 = r1.A05(iA00)) != null) {
                    Fwl.A03((Handler) this.A04, (2np) this.A01, (2np) this.A03, (2np) this.A05, (2Vu) this.A06, new Date(galleryMediaItemA05.A03));
                }
                break;
            default:
                FtX ftX = (FtX) obj;
                csz.A0n(ftX);
                Ftq ftq = (Ftq) this.A02;
                Yod yod = ((E7Z) ftq.getValue()).A02;
                MutableState mutableState = (MutableState) this.A06;
                Ftq ftq2 = (Ftq) this.A00;
                Ftq ftq3 = (Ftq) this.A05;
                Object obj10 = this.A03;
                Object obj11 = this.A07;
                Object obj12 = this.A04;
                Object obj13 = this.A01;
                int i6 = 0;
                for (Object obj14 : yod) {
                    int i7 = i6 + 1;
                    if (i6 >= 0) {
                        E5w e5w = (E5w) obj14;
                        if (i6 > 0) {
                            E7B e7b = (E7B) QJb.A10(((E5w) ((E7Z) ftq.getValue()).A02.get(i6 - 1)).A04);
                            String str3 = e7b != null ? e7b.A09 : null;
                            E7B e7b2 = (E7B) QJb.A0y(e5w.A04);
                            ftX.E7r(0SF.A0b("section_divider:", e5w.A01), "section_divider", XYn.A01(new Fld(str3, e7b2 != null ? e7b2.A09 : null, 2, mutableState), 71801171));
                        }
                        if (e5w.A03.length() > 0 && e5w.A00 != 0Rv.A00) {
                            ftX.E7r(0SF.A0b("section_title:", e5w.A01), "section_title", XYn.A01(new C6629NPa(e5w, i6, 2), -85309508));
                        }
                        boolean zA0o = 002.A0o(i6);
                        Yog yog = ((E7Z) ftq.getValue()).A03;
                        Ffz ffz = new Ffz(11, obj11, obj12, obj10);
                        DiW diW = new DiW(obj10, 57);
                        Fmk fmk = new Fmk(obj10, obj11, 26);
                        L7H l7hA02 = L7H.A02(mutableState, 73);
                        Fla fla = new Fla(6, ftq2, obj10, obj11);
                        Dic dic = new Dic(e5w, obj11, 111);
                        C1612L7f c1612L7fA03 = C1612L7f.A03(obj13, 66);
                        csz.A0g(yog);
                        csz.A0h(mutableState);
                        Dhi.A1A(ftq2, ftq3);
                        Yod yod2 = e5w.A04;
                        int i8 = 0;
                        for (Object obj15 : yod2) {
                            int i9 = i8 + 1;
                            if (i8 >= 0) {
                                E7B e7b3 = (E7B) obj15;
                                E7B e7b4 = (E7B) QJb.A13(yod2, i9);
                                ftX.E7r(0SF.A0o(e5w.A01, ":", e7b3.A09), "idea_row", XYn.A01(new Fmi(mutableState, ftq3, ftq2, e7b3, e5w, e7b4 != null ? e7b4.A09 : null, yog, c1612L7fA03, dic, l7hA02, ffz, diW, fla, fmk, i8, zA0o), -847097480));
                                i8 = i9;
                            }
                        }
                        i6 = i7;
                    }
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                if (((E7Z) ftq.getValue()).A05) {
                    Function3 function5 = EW7.A00;
                    String strA00 = 18j.A00(404);
                    ftX.E7r(strA00, strA00, function5);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
