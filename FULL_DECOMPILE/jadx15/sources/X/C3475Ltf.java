package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3475Ltf extends 1NX {
    public int A00;
    public 1Rt A01;
    public InterfaceC6707NSb A02;
    public C5213Mjp A03;
    public AbstractC4346MLr A04;
    public ImageAspectRatio A05;
    public MB3 A06;
    public Integer A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A03(65P r17, NSE nse, C3475Ltf c3475Ltf, ImagineGeneratedMedia imagineGeneratedMedia, C5110MhA c5110MhA, Function0 function0, Function1 function1, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewStateA00 = MTS.A00(imagineGeneratedMedia, c3475Ltf.A05.value);
        C6570NMs c6570NMsA00 = C6570NMs.A00(function1, imagineGeneratedMedia, 28);
        if (!z) {
            c6570NMsA00 = null;
        }
        C6570NMs c6570NMsA01 = C6570NMs.A00(function1, imagineGeneratedMedia, 29);
        if (!z2) {
            c6570NMsA01 = null;
        }
        AbstractC5259Mkl.A03(r17.BMg(), c5110MhA, C6570NMs.A00(function1, imagineGeneratedMedia, 27), C6571NMt.A02(function1, feedbackSuggestionPreviewStateA00, imagineGeneratedMedia, 105), z3 ? new Q2n(nse, imagineGeneratedMedia, function1, i4, i5, 1) : null, c6570NMsA00, c6570NMsA01, function0, i2, i3, i);
    }

    public 1Jx render(2Gk r23) {
        1Jx c3465LtV;
        csz.A0q(r23, 0);
        boolean z = false;
        r23.A09(-1205481709, 0);
        try {
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r23, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r23.A07();
            r23.A09(-1205481708, 0);
            AbstractC4346MLr abstractC4346MLr = this.A04;
            2mc.A01(r23, L82.A01(153), new Object[]{abstractC4346MLr});
            r23.A07();
            r23.A09(-1205481707, 0);
            2mc.A01(r23, L82.A01(154), new Object[]{abstractC4346MLr});
            r23.A07();
            r23.A09(-1205481706, 0);
            2mc.A01(r23, L82.A01(155), new Object[]{abstractC4346MLr});
            r23.A07();
            Integer num = this.A07;
            Integer num2 = 0Rv.A01;
            boolean zA1W = 001.A1W(num, num2);
            1Rt r14 = Fv7.A0W(this.A01);
            boolean z2 = abstractC4346MLr instanceof C3939M5e;
            String strA00 = Fv2.A00(145);
            if (z2) {
                if (num == num2) {
                    C3939M5e c3939M5e = (C3939M5e) abstractC4346MLr;
                    Function1 function1 = this.A0A;
                    1Rt r1 = C6613NOk.A00(4bK.A02(r23.A0D, r14, strA00), this, 21);
                    csz.A0q(c3939M5e, 0);
                    csz.A0q(function1, 1);
                    c3465LtV = new C2798Lik();
                    c3465LtV.A01 = c3939M5e;
                    c3465LtV.A02 = function1;
                    c3465LtV.A00 = r1;
                } else {
                    InterfaceC6707NSb interfaceC6707NSb = this.A02;
                    C3939M5e c3939M5e2 = (C3939M5e) abstractC4346MLr;
                    ImageAspectRatio imageAspectRatio = this.A05;
                    Function1 function2 = this.A0A;
                    boolean z3 = this.A0D;
                    MB3 mb3 = this.A06;
                    1Rt r2 = C6613NOk.A00(4bK.A02(r23.A0D, r14, strA00), this, 22);
                    7Bs.A17(1, c3939M5e2, imageAspectRatio, function2);
                    csz.A0i(mb3);
                    c3465LtV = new C3055Lmt();
                    c3465LtV.A01 = interfaceC6707NSb;
                    c3465LtV.A02 = c3939M5e2;
                    c3465LtV.A03 = imageAspectRatio;
                    c3465LtV.A05 = function2;
                    c3465LtV.A06 = z3;
                    c3465LtV.A04 = mb3;
                    c3465LtV.A00 = r2;
                }
            } else if (abstractC4346MLr instanceof C3940M5f) {
                C3940M5f c3940M5f = (C3940M5f) abstractC4346MLr;
                C6613NOk c6613NOkA04 = C6613NOk.A04(this, 23);
                1Rt r0 = 4bK.A02(r23.A0D, r14, "suggestions_search_visibility");
                csz.A0q(c3940M5f, 0);
                c3465LtV = new C2797Lij();
                c3465LtV.A01 = c3940M5f;
                c3465LtV.A02 = c6613NOkA04;
                c3465LtV.A00 = r0;
            } else if (abstractC4346MLr instanceof C3942M5h) {
                C3942M5h c3942M5h = (C3942M5h) abstractC4346MLr;
                List list = c3942M5h.A02;
                C5127MhR c5127MhR = (C5127MhR) QJb.A0y(list);
                ImagineGeneratedMedia imagineGeneratedMedia = c5127MhR != null ? c5127MhR.A01 : null;
                if (this.A0B && imagineGeneratedMedia != null && AbstractC1601L6u.A1Z(imagineGeneratedMedia) && (!imagineGeneratedMedia.A01.A00() || 18m.A1b(this.A08))) {
                    z = true;
                }
                String str = c3942M5h.A01;
                String str2 = c3942M5h.A00;
                ImageAspectRatio imageAspectRatio2 = this.A05;
                1Rt r5 = C6613NOk.A00(r14, this, 24);
                boolean z4 = c3942M5h.A03;
                L7P l7p = new L7P(6, this, z);
                C6647NPs c6647NPs = new C6647NPs(r23, ex6VarA01, this, 1, zA1W);
                C6556NMe c6556NMeA02 = C6556NMe.A02(this, 86);
                L7H l7hA02 = L7H.A02(this, 93);
                C6556NMe c6556NMeA03 = C6556NMe.A02(this, 87);
                18n.A1B(str, str2, imageAspectRatio2, list);
                c3465LtV = new C3138LoE();
                c3465LtV.A03 = str;
                c3465LtV.A02 = str2;
                c3465LtV.A01 = imageAspectRatio2;
                c3465LtV.A04 = list;
                c3465LtV.A07 = l7p;
                c3465LtV.A09 = c6647NPs;
                c3465LtV.A0A = z4;
                c3465LtV.A06 = c6556NMeA02;
                c3465LtV.A08 = l7hA02;
                c3465LtV.A05 = c6556NMeA03;
                c3465LtV.A00 = r5;
            } else {
                if (!(abstractC4346MLr instanceof C3941M5g)) {
                    return AbstractC1600L6t.A0P();
                }
                C3941M5g c3941M5g = (C3941M5g) abstractC4346MLr;
                boolean z5 = this.A0B;
                boolean z6 = this.A0C;
                ImageAspectRatio imageAspectRatio3 = this.A05;
                Integer num3 = 0Rv.A0C;
                C6637NPi c6637NPi = new C6637NPi(r23, ex6VarA01, this, zA1W);
                C6647NPs c6647NPs2 = new C6647NPs(r23, ex6VarA01, this, 0, zA1W);
                Function1 function3 = this.A0A;
                Function0 function0 = this.A09;
                int i = this.A00;
                1Rt r3 = C6613NOk.A00(1Rt.A02, this, 20).A00(4bK.A02(r23.A0D, r14, "results_visibility"));
                csz.A0q(c3941M5g, 0);
                csz.A0g(imageAspectRatio3);
                csz.A0k(function3);
                csz.A0l(function0);
                csz.A0m(num);
                c3465LtV = new C3465LtV();
                c3465LtV.A02 = c3941M5g;
                c3465LtV.A0A = z5;
                c3465LtV.A0B = z6;
                c3465LtV.A03 = imageAspectRatio3;
                c3465LtV.A05 = num3;
                c3465LtV.A08 = c6637NPi;
                c3465LtV.A09 = c6647NPs2;
                c3465LtV.A07 = function3;
                c3465LtV.A06 = function0;
                c3465LtV.A04 = num;
                c3465LtV.A00 = i;
                c3465LtV.A01 = r3;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3465LtV;
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
