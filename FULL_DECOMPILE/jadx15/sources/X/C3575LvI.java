package X;

import android.view.animation.LinearInterpolator;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3575LvI extends 1NX {
    public float A00;
    public 1Rt A01;
    public L9P A02;
    public C3944M5j A03;
    public Function1 A04;
    public fum A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final List A03(boolean z, boolean z2) {
        1nX r1 = 39B.A05();
        r1.add(new M5N(z2));
        r1.add(new M5T(z2));
        r1.add(new M5Q(z2));
        if (z) {
            r1.add(new M5K(null, null, null, 2132029371, true, z2, false, false));
        }
        return 39B.A07(r1);
    }

    public static final void A04(65P r4, L9P l9p, AbstractC4666MYo abstractC4666MYo, C3575LvI c3575LvI, C5110MhA c5110MhA) {
        Function1 function1;
        Function1 function2;
        Object obj;
        Object obj2;
        Object obj3;
        ImagineGeneratedMedia imagineGeneratedMedia = c3575LvI.A03.A04;
        if (abstractC4666MYo instanceof M5N) {
            function1 = c3575LvI.A04;
            obj2 = C6109N2j.A00;
        } else if (abstractC4666MYo instanceof M5T) {
            function1 = c3575LvI.A04;
            obj2 = C6112N2m.A00;
        } else {
            if (!(abstractC4666MYo instanceof M5Q)) {
                if (!(abstractC4666MYo instanceof M5K)) {
                    if (abstractC4666MYo instanceof M5S) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function2 = c3575LvI.A04;
                        obj = C6115N2p.A00;
                    } else if (abstractC4666MYo instanceof M5P) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function2 = c3575LvI.A04;
                        obj = C6102N2c.A00;
                    } else if (abstractC4666MYo instanceof M5L) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function1 = c3575LvI.A04;
                        function1.invoke(C6113N2n.A00);
                        if (c3575LvI.A0D && c5110MhA != null) {
                            c3575LvI.A05.invoke(imagineGeneratedMedia, c5110MhA);
                            return;
                        } else {
                            N2K n2k = new N2K();
                            n2k.A00 = imagineGeneratedMedia;
                            obj3 = n2k;
                        }
                    } else if (abstractC4666MYo instanceof M5O) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function2 = c3575LvI.A04;
                        obj = C6101N2b.A00;
                    } else if (abstractC4666MYo instanceof M5V) {
                        function2 = c3575LvI.A04;
                        obj = C6123N2x.A00;
                    } else if (abstractC4666MYo instanceof M5U) {
                        function2 = c3575LvI.A04;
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
                        function1 = c3575LvI.A04;
                        N2I n2i = new N2I();
                        n2i.A00 = str;
                        obj3 = n2i;
                    }
                    function2.invoke(obj);
                    return;
                }
                function1 = c3575LvI.A04;
                obj2 = C6110N2k.A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj3);
            }
            function1 = c3575LvI.A04;
            obj2 = C6111N2l.A00;
        }
        function1.invoke(obj2);
        l9p.A07();
        String strA0I = 2ZT.A0I(r4, abstractC4666MYo.A00);
        N2J n2j = new N2J();
        n2j.A00 = strA0I;
        obj3 = n2j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(obj3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    public 1Jx render(2Gk r34) throws 0Up {
        boolean z;
        QJa qJaA03;
        AbstractC4666MYo m5r;
        csz.A0q(r34, 0);
        C3944M5j c3944M5j = this.A03;
        boolean z2 = c3944M5j.A01 instanceof N2F;
        ImagineGeneratedMedia imagineGeneratedMedia = c3944M5j.A04;
        if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) != MCF.IMAGE) {
            z = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == MCF.FLASH_IMAGE;
        }
        boolean zA00 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A01.A00() : false;
        if (!z) {
            qJaA03 = QJa.A00;
        } else if (this.A09) {
            List list = c3944M5j.A06;
            if (list != null) {
                qJaA03 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qJaA03.add(new M5M(z2, 001.A0n(it)));
                }
            } else {
                qJaA03 = QJa.A00;
            }
        } else {
            qJaA03 = A03(this.A06, z2);
        }
        1nX r3 = 39B.A05();
        if (this.A07 && z && !zA00 && !this.A09) {
            r3.add(new M5O(z2));
        }
        if (this.A0C && z && !this.A09) {
            r3.addAll(A03(this.A06, z2));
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
        1nX r17 = 39B.A07(r3);
        r34.A09(402650942, 0);
        try {
            2mN r2 = Fv3.A0X("buttons-appear-disappear");
            Fv6.A1G(r2, 2ae.A00);
            Fv3.A1F(new LinearInterpolator(), r2, 150);
            2mc.A00(r34, r2);
            20X r5 = Fv3.A0R(r34);
            1Rt r23 = 2H1.A0a(r5, Fv5.A0t(), AbstractC5346Mmq.A0K(r34, MGX.A15)).A00(this.A01);
            2JS r27 = 2JS.A04;
            2JR r28 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            boolean z3 = this.A08;
            boolean z4 = this.A0B;
            boolean z5 = this.A09;
            float f = this.A00;
            long jA07 = AbstractC5346Mmq.A07(r34, MGT.A0I);
            L81 l81A0K = L81.A0K(r34, this, 53);
            Function1 function1 = this.A04;
            1Rt r13 = 2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            csz.A0k(function1);
            C3431Lsx c3431Lsx = new C3431Lsx();
            c3431Lsx.A03 = c3944M5j;
            c3431Lsx.A06 = z3;
            c3431Lsx.A08 = z4;
            c3431Lsx.A07 = z5;
            c3431Lsx.A00 = f;
            c3431Lsx.A01 = jA07;
            c3431Lsx.A05 = l81A0K;
            c3431Lsx.A04 = function1;
            c3431Lsx.A02 = r13;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3431Lsx);
            1Rt r14 = 4bK.A01(r34.A0D, ANS.A0P(2H1.A02(r5), 2J6.A0J()), "buttons-appear-disappear");
            ArrayList arrayListA0z2 = 001.A0z();
            if (c3944M5j.A02 instanceof C3938M5d) {
                L81 l81A0K2 = L81.A0K(r34, this, 54);
                boolean z6 = this.A0A;
                csz.A0n(qJaA03);
                C3319Lr9 c3319Lr9 = new C3319Lr9();
                c3319Lr9.A00 = qJaA03;
                c3319Lr9.A01 = l81A0K2;
                c3319Lr9.A03 = z5;
                c3319Lr9.A02 = z6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3319Lr9);
            } else {
                arrayListA0z2.add(AP1.A01(r34, r5, C6615NOm.A04(r17, this, 64), AbstractC1600L6t.A0D()));
            }
            arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
