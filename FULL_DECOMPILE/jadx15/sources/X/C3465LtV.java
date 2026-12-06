package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3465LtV extends 1NX {
    public int A00;
    public 1Rt A01;
    public C3941M5g A02;
    public ImageAspectRatio A03;
    public Integer A04;
    public Integer A05;
    public Function0 A06;
    public Function1 A07;
    public 1X3 A08;
    public 1X5 A09;
    public boolean A0A;
    public boolean A0B;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A03(C5127MhR c5127MhR, C3465LtV c3465LtV, C5110MhA c5110MhA, Integer num, Function0 function0, int i, int i2) throws 0Up {
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (c5127MhR == null || (imagineGeneratedMedia = c5127MhR.A01) == null) {
            return;
        }
        Function1 function1 = c3465LtV.A07;
        function1.invoke(C6113N2n.A00);
        int iIntValue = c3465LtV.A05.intValue();
        if (iIntValue == 0) {
            N2K n2k = new N2K();
            n2k.A00 = imagineGeneratedMedia;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(n2k);
            return;
        }
        if (iIntValue == 1) {
            c3465LtV.A08.invoke(imagineGeneratedMedia, c5110MhA, Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            1X5 r2 = c3465LtV.A09;
            if (num != null) {
                r2.invoke(imagineGeneratedMedia, c5110MhA, num, Integer.valueOf(i), Integer.valueOf(i2), function0);
            }
        }
    }

    public 1Jx render(2Gk r26) {
        List list;
        boolean z;
        csz.A0q(r26, 0);
        C3941M5g c3941M5g = this.A02;
        C4792Mbj c4792Mbj = c3941M5g.A00;
        if (c4792Mbj != null) {
            list = c4792Mbj.A02;
            z = c4792Mbj.A03;
        } else {
            list = QJa.A00;
            z = false;
        }
        r26.A09(43071616, 0);
        try {
            List listA13 = Fv7.A13(r26, new C6570NMs(this, list, 46), new Object[]{list, Boolean.valueOf(z)});
            r26.A09(43071617, 0);
            Boolean boolValueOf = Boolean.valueOf(this.A0B);
            Function1 function1 = this.A07;
            Function1 function2 = (Function1) C6556NMe.A00(r26, this, new Object[]{boolValueOf, function1, list}, 109);
            r26.A07();
            r26.A09(43071618, 0);
            1X3 r13 = (1X3) 2Gp.A00(r26, new C6570NMs(this, list, 47), new Object[]{boolValueOf, function1, list});
            r26.A07();
            r26.A09(43071619, 0);
            Function1 function3 = (Function1) C6556NMe.A00(r26, this, new Object[]{function1, list}, 110);
            r26.A07();
            r26.A09(43071620, 0);
            fum fumVar = (fum) C6556NMe.A00(r26, this, new Object[]{function1, list}, 108);
            r26.A07();
            ImageAspectRatio imageAspectRatio = this.A03;
            Integer num = 0Rv.A00;
            boolean z2 = c3941M5g.A02;
            C6556NMe c6556NMeA02 = C6556NMe.A02(this, 107);
            boolean zA1O = 18m.A1O(this.A04, 0Rv.A01);
            int i = this.A00;
            1Rt r7 = this.A01;
            L7C l7c = new L7C(10);
            NPT nptA01 = NPT.A01(30);
            C6567NMp c6567NMpA08 = C6567NMp.A08(167);
            C6567NMp c6567NMpA09 = C6567NMp.A08(168);
            C6567NMp c6567NMpA010 = C6567NMp.A08(169);
            C6564NMm c6564NMmA05 = C6564NMm.A05(0);
            C6564NMm c6564NMmA06 = C6564NMm.A05(1);
            csz.A0q(listA13, 1);
            AbstractC1602L6v.A19(2, 3, imageAspectRatio, function2, function3);
            csz.A0q(r7, 24);
            C3581LvO c3581LvOA0U = AbstractC1604L6x.A0U(null, imageAspectRatio, listA13, function2, r13);
            c3581LvOA0U.A0G = function3;
            c3581LvOA0U.A0H = fumVar;
            c3581LvOA0U.A0J = l7c;
            c3581LvOA0U.A0I = nptA01;
            c3581LvOA0U.A04 = num;
            c3581LvOA0U.A0M = true;
            c3581LvOA0U.A0L = z2;
            c3581LvOA0U.A0B = c6556NMeA02;
            c3581LvOA0U.A0D = null;
            c3581LvOA0U.A05 = null;
            c3581LvOA0U.A0E = c6567NMpA08;
            c3581LvOA0U.A0N = zA1O;
            c3581LvOA0U.A00 = i;
            c3581LvOA0U.A0A = c6567NMpA09;
            c3581LvOA0U.A0C = null;
            c3581LvOA0U.A07 = c6567NMpA010;
            c3581LvOA0U.A08 = c6564NMmA05;
            c3581LvOA0U.A09 = c6564NMmA06;
            c3581LvOA0U.A01 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3581LvOA0U;
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
