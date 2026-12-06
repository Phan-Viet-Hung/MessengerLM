package X;

import android.text.SpannableString;
import android.view.View;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PopoverParams;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3158LoY extends 1NX {
    public int A00;
    public InterfaceC6707NSb A01;
    public C5213Mjp A02;
    public C1746LCy A03;
    public ImageAspectRatio A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r31) {
        SpannableString spannableStringA0I;
        csz.A0q(r31, 0);
        r31.A09(-1672256865, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r31);
            r31.A09(-1672256864, 0);
            C1746LCy c1746LCy = this.A03;
            AbstractC4346MLr abstractC4346MLr = (AbstractC4346MLr) 4a9.A01(r31, c1746LCy.A0d);
            r31.A07();
            r31.A09(-1672256863, 0);
            C5150Mhp c5150Mhp = (C5150Mhp) 4a9.A01(r31, c1746LCy.A0f);
            r31.A07();
            r31.A09(-1672256862, 0);
            C6556NMe c6556NMeA02 = C6556NMe.A02(r31, 89);
            Object[] objArr = 1OA.A00;
            2Vu r13 = Fv5.A0I(r31, c6556NMeA02, objArr);
            Object objA0L = r31.A0D.A0L(NR8.class);
            C6024MzY c6024MzY = objA0L instanceof C6024MzY ? (C6024MzY) objA0L : null;
            r31.A09(-1672256861, 0);
            PopoverParams popoverParams = c1746LCy.A0F;
            boolean z = popoverParams != null ? popoverParams.A01 : false;
            View view = c6024MzY != null ? c6024MzY.B1j().mView : null;
            if (popoverParams == null || (spannableStringA0I = popoverParams.A00) == null) {
                spannableStringA0I = AbstractC1600L6t.A0I("");
            }
            MTA.A00(spannableStringA0I, view, r31, r13, AbstractC1600L6t.A14(r13.getValue(), 93), z);
            r31.A07();
            r31.A09(-1672256860, 0);
            2Vu r11 = C6564NMm.A03(r31, objArr, 9);
            r31.A09(-1672256859, 0);
            2Vu r10 = ANR.A0U(r31, C6556NMe.A02(r31, 88), objArr);
            r31.A09(-1672256858, 0);
            2Vw.A00(r31, new Fvu(125, r10, r31, r11), new Object[]{Unit.INSTANCE});
            long j = Fv8.A1W(r31, r11) ? 9221401712017801216L : ((1S9) r10.getValue()).A00;
            20X r18 = 1Rt.A02;
            1Rt r20 = Fv6.A0S(2QL.A0Q(r18, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), j);
            2JS r24 = 2JS.A04;
            2JR r25 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            InterfaceC6707NSb interfaceC6707NSb = this.A01;
            boolean z2 = this.A08;
            Function0 function0 = this.A07;
            boolean z3 = this.A0B;
            ImageAspectRatio imageAspectRatio = this.A04;
            NIS nis = new NIS(c1746LCy, 11);
            C5213Mjp c5213Mjp = this.A02;
            NIR nir = new NIR(l9pA00, 1);
            Integer num = this.A05;
            int i = this.A00;
            boolean z4 = this.A0C;
            MB3 mb3 = c1746LCy.A0H;
            1Rt r16 = 2H1.A0L(Fv7.A0W(r18), Fv5.A0t());
            4HX.A0z(0, 1, interfaceC6707NSb, abstractC4346MLr, function0);
            csz.A0i(num);
            csz.A0j(imageAspectRatio);
            AbstractC1602L6v.A1N(c5213Mjp, 12, mb3);
            C3475Ltf c3475Ltf = new C3475Ltf();
            c3475Ltf.A02 = interfaceC6707NSb;
            c3475Ltf.A04 = abstractC4346MLr;
            c3475Ltf.A0B = z2;
            c3475Ltf.A08 = function0;
            c3475Ltf.A0C = z3;
            c3475Ltf.A07 = num;
            c3475Ltf.A05 = imageAspectRatio;
            c3475Ltf.A00 = i;
            c3475Ltf.A0A = nis;
            c3475Ltf.A01 = r16;
            c3475Ltf.A09 = nir;
            c3475Ltf.A03 = c5213Mjp;
            c3475Ltf.A0D = z4;
            c3475Ltf.A06 = mb3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            ArrayList arrayList = arrayListA0z;
            arrayList.add(c3475Ltf);
            if (!z4) {
                NIS nis2 = new NIS(c1746LCy, 12);
                String str = this.A06;
                boolean z5 = this.A0A;
                1Rt r12 = 2QL.A0Q(AbstractC1604L6x.A0H(r18), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                long jA0G = 2J6.A0G();
                1Rt r14 = Fv6.A0M(Fv6.A0O(r12, jA0G), jA0G);
                boolean z6 = this.A09;
                csz.A0q(c5150Mhp, 1);
                csz.A0f(l9pA00);
                C3464LtU c3464LtU = new C3464LtU();
                c3464LtU.A04 = abstractC4346MLr;
                c3464LtU.A03 = c5150Mhp;
                c3464LtU.A01 = l9pA00;
                c3464LtU.A0B = z5;
                c3464LtU.A05 = num;
                c3464LtU.A06 = str;
                c3464LtU.A00 = r14;
                c3464LtU.A08 = nis2;
                c3464LtU.A09 = true;
                c3464LtU.A0A = z6;
                c3464LtU.A07 = null;
                c3464LtU.A02 = c5213Mjp;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayList = arrayListA0z;
                arrayList.add(c3464LtU);
            }
            return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
