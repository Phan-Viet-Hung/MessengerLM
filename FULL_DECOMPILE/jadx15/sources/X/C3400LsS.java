package X;

import android.view.animation.LinearInterpolator;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3400LsS extends 1NX {
    public 1Rt A00;
    public L9P A01;
    public C5169Mi8 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    public static final void A03(65P r3, L9P l9p, AbstractC4666MYo abstractC4666MYo, C3400LsS c3400LsS) {
        Function1 function1;
        Function1 function2;
        Object obj;
        Object obj2;
        Object obj3;
        ImagineGeneratedMedia imagineGeneratedMedia = c3400LsS.A02.A04;
        if (abstractC4666MYo instanceof M5N) {
            function1 = c3400LsS.A03;
            obj2 = C6109N2j.A00;
        } else if (abstractC4666MYo instanceof M5T) {
            function1 = c3400LsS.A03;
            obj2 = C6112N2m.A00;
        } else {
            if (!(abstractC4666MYo instanceof M5Q)) {
                if (!(abstractC4666MYo instanceof M5K)) {
                    if (abstractC4666MYo instanceof M5S) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function2 = c3400LsS.A03;
                        obj = C6115N2p.A00;
                    } else if (abstractC4666MYo instanceof M5P) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function2 = c3400LsS.A03;
                        obj = C6102N2c.A00;
                    } else {
                        if (abstractC4666MYo instanceof M5L) {
                            return;
                        }
                        if (abstractC4666MYo instanceof M5O) {
                            if (imagineGeneratedMedia == null) {
                                return;
                            }
                            function2 = c3400LsS.A03;
                            obj = C6101N2b.A00;
                        } else if (abstractC4666MYo instanceof M5V) {
                            function2 = c3400LsS.A03;
                            obj = C6123N2x.A00;
                        } else if (abstractC4666MYo instanceof M5U) {
                            function2 = c3400LsS.A03;
                            obj = C6114N2o.A00;
                        } else {
                            if (!(abstractC4666MYo instanceof M5M)) {
                                if (!(abstractC4666MYo instanceof M5R)) {
                                    throw 18k.A1A();
                                }
                                return;
                            }
                            String str = abstractC4666MYo.A03;
                            if (str == null) {
                                return;
                            }
                            function1 = c3400LsS.A03;
                            N2I n2i = new N2I();
                            n2i.A00 = str;
                            obj3 = n2i;
                        }
                    }
                    function2.invoke(obj);
                    return;
                }
                function1 = c3400LsS.A03;
                obj2 = C6110N2k.A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj3);
            }
            function1 = c3400LsS.A03;
            obj2 = C6111N2l.A00;
        }
        function1.invoke(obj2);
        l9p.A07();
        String strA0I = 2ZT.A0I(r3, abstractC4666MYo.A00);
        N2J n2j = new N2J();
        n2j.A00 = strA0I;
        obj3 = n2j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(obj3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    public 1Jx render(2Gk r31) throws 0Up {
        boolean z;
        AbstractC4666MYo m5r;
        csz.A0q(r31, 0);
        C5169Mi8 c5169Mi8 = this.A02;
        boolean z2 = c5169Mi8.A01 instanceof N2F;
        ImagineGeneratedMedia imagineGeneratedMedia = c5169Mi8.A04;
        if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) != MCF.IMAGE) {
            z = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == MCF.FLASH_IMAGE;
        }
        boolean zA00 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A01.A00() : false;
        if (z) {
            if (c5169Mi8.A0D) {
                List list = c5169Mi8.A08;
                if (list != null) {
                    ArrayList arrayListA02 = 39B.A02(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA02.add(new M5M(z2, 001.A0n(it)));
                    }
                }
            } else {
                Arrays.asList(new M5N(z2), new M5T(z2), new M5Q(z2));
            }
        }
        1nX r3 = 39B.A05();
        if (c5169Mi8.A0A) {
            if (z) {
                if (!zA00 && !c5169Mi8.A0D) {
                    r3.add(new M5O(z2));
                }
                if (!c5169Mi8.A0D) {
                    r3.add(new M5N(z2));
                    r3.add(new M5T(z2));
                    r3.add(new M5Q(z2));
                }
            }
        } else if (z) {
            if (!c5169Mi8.A0D) {
                r3.add(new M5N(z2));
                r3.add(new M5T(z2));
                r3.add(new M5Q(z2));
            }
        }
        if (imagineGeneratedMedia != null) {
            for (EditSuggestionResponse editSuggestionResponse : imagineGeneratedMedia.A0J) {
                if (editSuggestionResponse instanceof EditSuggestionResponse.Loading) {
                    m5r = new M5R(true);
                } else if (editSuggestionResponse instanceof EditSuggestionResponse.Success) {
                    m5r = new M5M(z2, ((EditSuggestionResponse.Success) editSuggestionResponse).A00);
                } else if (!(editSuggestionResponse instanceof EditSuggestionResponse.Failure)) {
                    throw 18k.A1A();
                }
                r3.add(m5r);
            }
        }
        1nX r15 = 39B.A07(r3);
        r31.A09(971810581, 0);
        try {
            2mN r2 = Fv3.A0X("buttons-appear-disappear");
            Fv6.A1G(r2, 2ae.A00);
            Fv3.A1F(new LinearInterpolator(), r2, 150);
            2mc.A00(r31, r2);
            20X r6 = Fv3.A0R(r31);
            1Rt r20 = 2H1.A0a(r6, Fv5.A0t(), Fv5.A0m()).A00(this.A00);
            2JS r24 = 2JS.A04;
            2JR r25 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            L81 l81A0K = L81.A0K(r31, this, 58);
            Function1 function1 = this.A03;
            Function1 function2 = this.A05;
            Function1 function3 = this.A04;
            Function1 function4 = this.A06;
            1Rt r1 = 2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            18m.A19(function1, function2, function3);
            csz.A0i(function4);
            C3401LsT c3401LsT = new C3401LsT();
            c3401LsT.A01 = c5169Mi8;
            c3401LsT.A06 = l81A0K;
            c3401LsT.A02 = function1;
            c3401LsT.A04 = function2;
            c3401LsT.A03 = function3;
            c3401LsT.A05 = function4;
            c3401LsT.A00 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3401LsT);
            1Rt r10 = 4bK.A01(r31.A0D, ANS.A0P(2H1.A02(r6), 2J6.A0J()), "buttons-appear-disappear");
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(AP1.A01(r31, r6, C6615NOm.A04(r15, this, 70), AbstractC1600L6t.A0D()));
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
