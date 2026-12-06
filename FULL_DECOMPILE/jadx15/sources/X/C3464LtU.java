package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3464LtU extends 1NX {
    public 1Rt A00;
    public L9P A01;
    public C5213Mjp A02;
    public C5150Mhp A03;
    public AbstractC4346MLr A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    private final boolean A03() {
        boolean z;
        Boolean bool;
        boolean z2;
        C3941M5g c3941M5g;
        C4792Mbj c4792Mbj;
        AbstractC4346MLr abstractC4346MLr = this.A04;
        List list = null;
        if ((abstractC4346MLr instanceof C3941M5g) && (c3941M5g = (C3941M5g) abstractC4346MLr) != null && (c4792Mbj = c3941M5g.A00) != null) {
            list = c4792Mbj.A02;
        }
        if (list != null) {
            boolean z3 = list instanceof Collection;
            if (!z3 || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (AbstractC1600L6t.A0g(it).A02 == 0Rv.A00) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z3 || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    ImagineGeneratedMedia imagineGeneratedMedia = AbstractC1600L6t.A0g(it2).A01;
                    if (imagineGeneratedMedia != null && (bool = imagineGeneratedMedia.A05) != null && !bool.booleanValue()) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            if (z || !z2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x0248  */
    public 1Jx render(2Gk r66) {
        boolean z;
        float f;
        7HS r5;
        C4424MOz c4424MOz;
        Integer num;
        Function0 function0;
        C4792Mbj c4792Mbj;
        C3941M5g c3941M5g;
        C4792Mbj c4792Mbj2;
        csz.A0q(r66, 0);
        if (this.A09) {
            z = this.A03.A03;
        }
        C5150Mhp c5150Mhp = this.A03;
        String str = c5150Mhp.A00;
        if (str == null) {
            str = c5150Mhp.A01;
        }
        1xf r4 = new 1xf();
        r4.element = c5150Mhp.A04;
        Object objA0L = r66.A0D.A0L(NR8.class);
        C6024MzY c6024MzY = objA0L instanceof C6024MzY ? (C6024MzY) objA0L : null;
        r66.A09(-696593460, 0);
        try {
            2Vu r15 = C6564NMm.A01(r66, 10);
            r66.A09(-696593459, 0);
            2Vw.A00(r66, new C6553NMb(r4, this, str, 16), new Object[]{str, Boolean.valueOf(r4.element)});
            r66.A07();
            r66.A09(-696593458, 0);
            2Vw.A00(r66, C6556NMe.A02(this, 91), new Object[]{Boolean.valueOf(c5150Mhp.A05)});
            r66.A07();
            r66.A09(-696593457, 0);
            2Vw.A00(r66, new C6570NMs(r15, c6024MzY, 31), new Object[]{Unit.INSTANCE});
            r66.A07();
            AbstractC4346MLr abstractC4346MLr = this.A04;
            boolean z2 = abstractC4346MLr instanceof C3941M5g;
            Integer numA0i = (!z2 || (c3941M5g = (C3941M5g) abstractC4346MLr) == null || (c4792Mbj2 = c3941M5g.A00) == null) ? null : 7Bs.A0i(c4792Mbj2.A02);
            String str2 = (!(abstractC4346MLr instanceof C3941M5g) || (c4792Mbj = ((C3941M5g) abstractC4346MLr).A00) == null) ? null : c4792Mbj.A01;
            r66.A09(-696593456, 0);
            C6565NMn.A01(r66, this, new Object[]{Boolean.valueOf(z2), numA0i, str2}, 36, z2);
            r66.A07();
            r66.A09(-696593455, 0);
            boolean z3 = abstractC4346MLr instanceof C3944M5j;
            String strA15 = AbstractC1602L6v.A15(r66, C6570NMs.A00(r66, this, 33), new Object[]{this.A06, Boolean.valueOf(z3), z3 ? ((C3944M5j) abstractC4346MLr).A02 : null});
            String strA0I = z3 ? null : 2ZT.A0I(r66, 2132029400);
            2JS r59 = 2JS.A04;
            20X r14 = 1Rt.A02;
            1Rt r54 = 2QR.A01(2H1.A02(r14), C6613NOk.A04(this, 26)).A00(this.A00);
            1Rz r11 = Fv3.A0a();
            boolean z4 = c5150Mhp.A03;
            boolean z5 = !z4;
            if (z4) {
                f = z ? 1.0f : 0.6f;
            }
            1Rt r16 = 20Y.A0C(r14, f);
            MGY mgy = z ? MGY.A1J : MGY.A07;
            if (c5150Mhp.A07 || !z) {
                1Rz r10 = Fv3.A0a();
                L9P l9p = this.A01;
                MGW mgw = MGW.A0v;
                T1F t1f = T1F.A05;
                C5466MqL c5466MqL = new C5466MqL(this, 4);
                C6556NMe c6556NMeA02 = C6556NMe.A02(this, 92);
                Integer numA0M = AbstractC5346Mmq.A0M(r66);
                AbstractC4346MLr abstractC4346MLr2 = this.A04;
                if (abstractC4346MLr2 instanceof C3944M5j) {
                    r5 = 7HS.A19;
                } else {
                    if (abstractC4346MLr2 instanceof C3941M5g) {
                        7HS r9 = 7HS.A1o;
                        MGY mgy2 = MGY.A1h;
                        MGY mgy3 = MGY.A1i;
                        C6556NMe c6556NMeA03 = C6556NMe.A02(c6556NMeA02, 90);
                        c4424MOz = new C4424MOz();
                        c4424MOz.A00 = r9;
                        c4424MOz.A01 = mgy2;
                        c4424MOz.A02 = mgy3;
                        c4424MOz.A03 = c6556NMeA03;
                    } else {
                        r5 = 7HS.A1K;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    7HS r8 = c4424MOz.A00;
                    MGY mgy4 = c4424MOz.A01;
                    MGY mgy5 = c4424MOz.A02;
                    MGW mgw2 = MGW.A2C;
                    boolean zA03 = A03();
                    Function0 function1 = c4424MOz.A03;
                    String strA0I2 = 2ZT.A0I(r66, 2132029444);
                    if (this.A03.A02) {
                        num = 0Rv.A00;
                    } else {
                        num = 0Rv.A0u;
                    }
                    MGT mgt = MGT.A0m;
                    MGX mgx = MGX.A2N;
                    C4036M9h c4036M9h = new C4036M9h(r8, mgy4, mgy5, mgt, MGU.A1D, mgw2, MGW.A2B, mgx, mgx, num, numA0M, strA0I2, function1, zA03);
                    1Rt r18 = 2QR.A01(C6607NOe.A00(r16), C6613NOk.A04(this, 27));
                    MGY mgy6 = this.A0A ? MGY.A1u : null;
                    r10.A00(new C3490Ltu(c5466MqL, r18, l9p, t1f, mgy, mgy6, mgy6, mgy6, MGT.A0l, mgw, C6050Mzy.A0G, C6050Mzy.A0H, c4036M9h, null, strA15, "", strA0I, C6570NMs.A00(r4, this, 32), C6556NMe.A02(this, 93), null, 3, z5));
                    if (z3 && (function0 = this.A07) != null && 4HX.A1X(r15)) {
                        csz.A0q(function0, 0);
                        C2634Lg5 c2634Lg5 = new C2634Lg5();
                        c2634Lg5.A00 = function0;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r10.A00(c2634Lg5);
                    }
                    r11.A00(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r10.A00, false));
                }
                MGY mgy7 = MGY.A3Y;
                MGY mgy8 = MGY.A3Z;
                c4424MOz = new C4424MOz();
                c4424MOz.A00 = r5;
                c4424MOz.A01 = mgy7;
                c4424MOz.A02 = mgy8;
                c4424MOz.A03 = c6556NMeA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                7HS r12 = c4424MOz.A00;
                MGY mgy9 = c4424MOz.A01;
                MGY mgy10 = c4424MOz.A02;
                MGW mgw3 = MGW.A2C;
                boolean zA04 = A03();
                Function0 function2 = c4424MOz.A03;
                String strA0I3 = 2ZT.A0I(r66, 2132029444);
                if (this.A03.A02) {
                    num = 0Rv.A00;
                } else {
                    num = 0Rv.A0u;
                }
                MGT mgt2 = MGT.A0m;
                MGX mgx2 = MGX.A2N;
                C4036M9h c4036M9h2 = new C4036M9h(r12, mgy9, mgy10, mgt2, MGU.A1D, mgw3, MGW.A2B, mgx2, mgx2, num, numA0M, strA0I3, function2, zA04);
                1Rt r19 = 2QR.A01(C6607NOe.A00(r16), C6613NOk.A04(this, 27));
                if (this.A0A) {
                }
                r10.A00(new C3490Ltu(c5466MqL, r19, l9p, t1f, mgy, mgy6, mgy6, mgy6, MGT.A0l, mgw, C6050Mzy.A0G, C6050Mzy.A0H, c4036M9h2, null, strA15, "", strA0I, C6570NMs.A00(r4, this, 32), C6556NMe.A02(this, 93), null, 3, z5));
                if (z3) {
                    csz.A0q(function0, 0);
                    C2634Lg5 c2634Lg6 = new C2634Lg5();
                    c2634Lg6.A00 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r10.A00(c2634Lg6);
                }
                r11.A00(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r10.A00, false));
            } else {
                if (str == null) {
                    str = "";
                }
                MT9.A00(r66, r11, str, new C6516NKq(str, this, 13), A03());
            }
            return new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r59, (2JR) null, (5tT) null, (String) null, r11.A00, false);
        } catch (Throwable th) {
            r66.A07();
            throw th;
        }
    }
}
