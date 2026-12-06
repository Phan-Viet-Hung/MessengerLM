package X;

import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.presets.ImaginePresetsIntentsArgs;
import com.meta.metaai.imagine.presets.repo.ImaginePresetsIntentsRepository;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6613NOk extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6613NOk(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 2QR.A04(r1, new C6613NOk(obj, i));
    }

    public static C5161Mi0 A01(7HS r11, Object obj, int i) {
        C6613NOk c6613NOk = new C6613NOk(obj, i);
        return new C5161Mi0(r11, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6613NOk, 2132029433);
    }

    public static Object A02(Object obj, C6613NOk c6613NOk) {
        csz.A0n(obj);
        return c6613NOk.A00;
    }

    public static Function1 A03(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new C6613NOk(obj, i));
        r1.A07();
        return function1A01;
    }

    public static C6613NOk A04(Object obj, int i) {
        return new C6613NOk(obj, i);
    }

    public static void A05(2Vu r1, Object obj, int i) {
        r1.A04(new C6613NOk(obj, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:235:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:237:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:362:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:390:0x0f55  */
    /* JADX WARN: Code duplicated, block: B:96:0x0328  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException, 0S4, 0Up {
        List list;
        boolean z;
        EnumC4147MDq enumC4147MDq;
        Object obj2;
        boolean z2;
        Object value;
        C5129MhT c5129MhTA00;
        Object value2;
        Object value3;
        C3970M6o c3970M6o;
        Object value4;
        String str;
        boolean zA1V;
        Function1 function1;
        boolean zA1V2;
        AbstractC1742LCp abstractC1742LCp;
        NRQ nrq;
        Object value5;
        AbstractC4684MZl abstractC4684MZl;
        C5127MhR c5127MhR;
        fum fumVar;
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineSuggestion imagineSuggestion;
        ImagineSuggestion imagineSuggestion2;
        C5127MhR c5127MhR2;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        boolean z3;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        Function1 function2;
        Object obj3;
        ImagineSuggestion imagineSuggestion3;
        Object obj4;
        switch (this.$t) {
            case 0:
                C4840McX c4840McX = (C4840McX) obj;
                CanvasCreationViewModel canvasCreationViewModel = ((C3283LqZ) A02(c4840McX, this)).A01;
                canvasCreationViewModel.A02.EC3(canvasCreationViewModel.A00.getString(2132029266));
                CanvasCreationViewModel.A02(c4840McX, canvasCreationViewModel);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                C4840McX c4840McX2 = (C4840McX) obj;
                CanvasCreationViewModel canvasCreationViewModel2 = ((C3283LqZ) A02(c4840McX2, this)).A01;
                ImagineCanvasParams imagineCanvasParams = canvasCreationViewModel2.A05;
                if (imagineCanvasParams.A0Z || !canvasCreationViewModel2.A0O) {
                    canvasCreationViewModel2.A08(001.A1W(imagineCanvasParams.A02, 4So.A02));
                } else {
                    CanvasCreationViewModel.A02(c4840McX2, canvasCreationViewModel2);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CanvasCreationViewModel canvasCreationViewModel3 = ((C3283LqZ) A02(obj, this)).A01;
                C6085N1j c6085N1j = (C6085N1j) canvasCreationViewModel3.A02;
                java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
                mapA00.put("current_screen", "results");
                mapA00.put("button_name", "animate");
                C6085N1j.A02(c6085N1j, "ui_button_tap");
                ((InterfaceC6751NTv) canvasCreationViewModel3.A0C.invoke()).Arz(C6570NMs.A00(obj, canvasCreationViewModel3, 12));
                return Unit.INSTANCE;
            case 3:
                CanvasCreationViewModel canvasCreationViewModel4 = ((C3283LqZ) A02(obj, this)).A01;
                canvasCreationViewModel4.A02.EC3(canvasCreationViewModel4.A00.getString(2132029355));
                NIA.A02(obj, canvasCreationViewModel4, ViewModelKt.getViewModelScope(canvasCreationViewModel4), 39);
                canvasCreationViewModel4.A0B.invoke();
                return Unit.INSTANCE;
            case 4:
                return ((C4447MPw) this.A00).A02;
            case 5:
                return EyS.A07((java.util.Map) this.A00);
            case 6:
                String strA0u = ANR.A0u(obj);
                function1 = ((C3110Lnm) this.A00).A05;
                C6098N1x c6098N1x = new C6098N1x();
                c6098N1x.A00 = strA0u;
                obj4 = c6098N1x;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 7:
                String strA0u2 = ANR.A0u(obj);
                function1 = ((C3110Lnm) this.A00).A05;
                C6097N1w c6097N1w = new C6097N1w();
                c6097N1w.A00 = strA0u2;
                obj4 = c6097N1w;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 8:
                String strA0u3 = ANR.A0u(obj);
                function1 = ((C3110Lnm) this.A00).A05;
                C6099N1y c6099N1y = new C6099N1y();
                c6099N1y.A00 = strA0u3;
                obj4 = c6099N1y;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 9:
                String strA0u4 = ANR.A0u(obj);
                function1 = ((C3110Lnm) this.A00).A05;
                N20 n20 = new N20();
                n20.A00 = strA0u4;
                obj4 = n20;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 10:
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl2);
                if ((abstractC4684MZl2 instanceof C3936M5b) && (imagineSuggestion3 = ((C3936M5b) abstractC4684MZl2).A01) != null) {
                    C3110Lnm c3110Lnm = (C3110Lnm) this.A00;
                    MC4 mc4 = imagineSuggestion3.A03;
                    int i = abstractC4684MZl2.A00;
                    EnumC4205MFx enumC4205MFx = imagineSuggestion3.A00;
                    function1 = c3110Lnm.A05;
                    boolean zA1W = 001.A1W(mc4, MC4.MEMU);
                    csz.A0f(enumC4205MFx);
                    C6094N1t c6094N1t = new C6094N1t();
                    c6094N1t.A01 = zA1W;
                    c6094N1t.A00 = i;
                    obj4 = c6094N1t;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj4);
                }
                return Unit.INSTANCE;
            case 11:
                String strA0u5 = ANR.A0u(obj);
                function1 = ((C3110Lnm) this.A00).A05;
                C6096N1v c6096N1v = new C6096N1v();
                c6096N1v.A00 = strA0u5;
                obj4 = c6096N1v;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 12:
                L82.A02((2Vu) this.A00, 148);
                return Unit.INSTANCE;
            case 13:
                ((C2795Lih) this.A00).A02.A05(N26.A00);
                return Unit.INSTANCE;
            case 14:
                ((C2795Lih) A02(obj, this)).A02.A06(obj.toString(), "create_image");
                return Unit.INSTANCE;
            case 15:
                1Rt r1 = (1Rt) obj;
                csz.A0q(r1, 0);
                return new C3291Lqh(r1, C6214N6s.A00, ((C3157LoX) this.A00).A01.A03);
            case 16:
            case 17:
                return Integer.valueOf(((MLG) this.A00).A00);
            case 18:
                ((C3581LvO) this.A00).A0A.invoke();
                return Unit.INSTANCE;
            case 19:
            case 28:
            case 30:
            case 38:
            case 52:
            case 159:
            default:
                4HW.A1R(this.A00);
                return Unit.INSTANCE;
            case 20:
                C5213Mjp.A00(((C3475Ltf) this.A00).A03, "results_screen_visible");
                return Unit.INSTANCE;
            case 21:
            case 22:
                C5213Mjp.A00(((C3475Ltf) this.A00).A03, "icebreakers_screen_visible");
                return Unit.INSTANCE;
            case 23:
                MOG mog = (MOG) obj;
                function1 = ((C3475Ltf) A02(mog, this)).A0A;
                boolean zA1W2 = 001.A1W(mog.A02.A01, MGL.MEMU);
                int i2 = mog.A00;
                N2N n2n = new N2N();
                n2n.A01 = zA1W2;
                n2n.A00 = i2;
                obj4 = n2n;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 24:
                C5213Mjp.A00(((C3475Ltf) this.A00).A03, "topical_results_screen_visible");
                return Unit.INSTANCE;
            case 25:
                ((C2962LlO) A02(obj, this)).A03.invoke(obj);
                return Unit.INSTANCE;
            case 26:
                C3464LtU c3464LtU = (C3464LtU) this.A00;
                AbstractC4346MLr abstractC4346MLr = c3464LtU.A04;
                if (!((abstractC4346MLr instanceof C3944M5j) && (((C3944M5j) abstractC4346MLr).A02 instanceof C3937M5c)) && c3464LtU.A03.A05) {
                    c3464LtU.A01.A07();
                } else {
                    c3464LtU.A01.A06();
                }
                return Unit.INSTANCE;
            case 27:
                C5213Mjp c5213Mjp = ((C3464LtU) this.A00).A02;
                if (c5213Mjp != null) {
                    C5213Mjp.A00(c5213Mjp, "bottom_sheet_footer_text_input_visible");
                }
                return Unit.INSTANCE;
            case 29:
                NRK nrk = (NRK) obj;
                ((C3090LnS) A02(nrk, this)).A00.A09(nrk);
                return Unit.INSTANCE;
            case 31:
                ((C3431Lsx) this.A00).A05.invoke(M5V.A00, (Object) null);
                return Unit.INSTANCE;
            case 32:
                ((C3431Lsx) this.A00).A05.invoke(M5U.A00, (Object) null);
                return Unit.INSTANCE;
            case 33:
                ((C3431Lsx) this.A00).A05.invoke(new M5S(true), (Object) null);
                return Unit.INSTANCE;
            case 34:
                ((C3431Lsx) this.A00).A05.invoke(new M5P(true), (Object) null);
                return Unit.INSTANCE;
            case 35:
                1Rt r2 = (1Rt) obj;
                return new C3285Lqb((Fqo) A02(r2, this), r2, C6219N6x.A00);
            case 36:
                csz.A0n(obj);
                List listA00 = N6Q.A00();
                C2881Lk5 c2881Lk5 = (C2881Lk5) this.A00;
                return new C3477Lth(1Rt.A02, 1QN.A01, c2881Lk5.A00, null, null, listA00, c2881Lk5.A01, null, null, c2881Lk5.A02, c2881Lk5.A03, true);
            case 37:
                ((L9P) this.A00).A07();
                return Unit.INSTANCE;
            case 39:
                C5127MhR c5127MhR3 = (C5127MhR) obj;
                C3465LtV c3465LtV = (C3465LtV) A02(c5127MhR3, this);
                ImagineGeneratedMedia imagineGeneratedMedia4 = c5127MhR3.A01;
                if (imagineGeneratedMedia4 != null) {
                    function1 = c3465LtV.A07;
                    N2G n2g = new N2G();
                    n2g.A00 = imagineGeneratedMedia4;
                    obj4 = n2g;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj4);
                }
                return Unit.INSTANCE;
            case 40:
                AbstractC4684MZl abstractC4684MZl3 = (AbstractC4684MZl) obj;
                csz.A0q(abstractC4684MZl3, 0);
                C5127MhR c5127MhR4 = abstractC4684MZl3 instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl3).A01 : null;
                C3465LtV c3465LtV2 = (C3465LtV) this.A00;
                int i3 = abstractC4684MZl3.A00;
                if (c5127MhR4 != null && (imagineGeneratedMedia3 = c5127MhR4.A01) != null) {
                    if (!c3465LtV2.A0B && c3465LtV2.A0A && AbstractC1601L6u.A1Z(imagineGeneratedMedia3)) {
                        function2 = c3465LtV2.A07;
                        N2G n2g2 = new N2G();
                        n2g2.A00 = imagineGeneratedMedia3;
                        obj3 = n2g2;
                    } else {
                        function2 = c3465LtV2.A07;
                        N2U n2u = new N2U();
                        n2u.A01 = imagineGeneratedMedia3;
                        n2u.A02 = false;
                        n2u.A00 = i3;
                        n2u.A03 = false;
                        obj3 = n2u;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function2.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 41:
                AbstractC4684MZl abstractC4684MZl4 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl4);
                C5127MhR c5127MhR5 = abstractC4684MZl4 instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl4).A01 : null;
                C3465LtV c3465LtV3 = (C3465LtV) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia5 = c5127MhR5 != null ? c5127MhR5.A01 : null;
                int i4 = abstractC4684MZl4.A00;
                if (imagineGeneratedMedia5 != null) {
                    function1 = c3465LtV3.A07;
                    N2O n2o = new N2O();
                    n2o.A01 = imagineGeneratedMedia5;
                    n2o.A00 = i4;
                    obj4 = n2o;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj4);
                }
                return Unit.INSTANCE;
            case 42:
                AbstractC4684MZl abstractC4684MZl5 = (AbstractC4684MZl) obj;
                csz.A0q(abstractC4684MZl5, 0);
                C5127MhR c5127MhR6 = abstractC4684MZl5 instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl5).A01 : null;
                LD1 ld1 = ((C2707LhH) this.A00).A01;
                if (c5127MhR6 != null && (imagineGeneratedMedia2 = c5127MhR6.A01) != null) {
                    int i5 = abstractC4684MZl5.A00;
                    String strA00 = LD1.A00(ld1, imagineGeneratedMedia2.A09);
                    ImagineCreateParams imagineCreateParams = ld1.A07;
                    if (imagineCreateParams.A0Z || !AbstractC1601L6u.A1Z(imagineGeneratedMedia2)) {
                        if (AbstractC5190Mia.A02(ld1.A01, imagineCreateParams)) {
                            z3 = imagineGeneratedMedia2.A01 == MGL.MEMU;
                        }
                        C5178MiL c5178MiL = ld1.A02;
                        boolean z4 = imagineGeneratedMedia2.A0M;
                        String str2 = imagineGeneratedMedia2.A0C;
                        c5178MiL.A0E(z3, strA00, i5, str2, z4);
                        c5178MiL.A0C(strA00, imagineGeneratedMedia2.A0A, str2, imagineGeneratedMedia2.A0D, imagineGeneratedMedia2.A08, z3, false);
                    }
                    ld1.A0C.invoke(imagineGeneratedMedia2);
                }
                return Unit.INSTANCE;
            case 43:
                AbstractC4684MZl abstractC4684MZl6 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl6);
                ImagineGeneratedMedia imagineGeneratedMedia6 = null;
                if ((abstractC4684MZl6 instanceof C3935M5a) && (c5127MhR2 = ((C3935M5a) abstractC4684MZl6).A01) != null) {
                    imagineGeneratedMedia6 = c5127MhR2.A01;
                }
                LD1 ld2 = ((C2707LhH) this.A00).A01;
                if (imagineGeneratedMedia6 != null) {
                    int i6 = abstractC4684MZl6.A00;
                    C5213Mjp.A00(ld2.A03, "result_tile_visible");
                    C5310MmB c5310MmB = ld2.A04;
                    String str3 = imagineGeneratedMedia6.A0C;
                    c5310MmB.A07(str3);
                    ld2.A02.A0A(LD1.A00(ld2, imagineGeneratedMedia6.A09), null, imagineGeneratedMedia6.A0B, str3, imagineGeneratedMedia6.A0A, i6, 001.A1W(imagineGeneratedMedia6.A01, MGL.MEMU));
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                AbstractC4684MZl abstractC4684MZl7 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl7);
                if ((abstractC4684MZl7 instanceof C3936M5b) && (imagineSuggestion2 = ((C3936M5b) abstractC4684MZl7).A01) != null) {
                    Function1 function3 = ((C3055Lmt) this.A00).A05;
                    int i7 = abstractC4684MZl7.A00;
                    N2R n2r = new N2R();
                    n2r.A01 = imagineSuggestion2;
                    n2r.A00 = i7;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function3.invoke(n2r);
                }
                return Unit.INSTANCE;
            case 45:
                AbstractC4684MZl abstractC4684MZl8 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl8);
                if ((abstractC4684MZl8 instanceof C3936M5b) && (imagineSuggestion = ((C3936M5b) abstractC4684MZl8).A01) != null) {
                    C3055Lmt c3055Lmt = (C3055Lmt) this.A00;
                    MC4 mc5 = imagineSuggestion.A03;
                    int i8 = abstractC4684MZl8.A00;
                    boolean z5 = imagineSuggestion.A0E;
                    EnumC4205MFx enumC4205MFx2 = imagineSuggestion.A00;
                    String strValueOf = String.valueOf(imagineSuggestion.A0A);
                    Function1 function4 = c3055Lmt.A05;
                    boolean zA1W3 = 001.A1W(mc5, MC4.MEMU);
                    csz.A0g(enumC4205MFx2);
                    csz.A0h(mc5);
                    N2X n2x = new N2X();
                    n2x.A04 = zA1W3;
                    n2x.A00 = i8;
                    n2x.A05 = z5;
                    n2x.A01 = enumC4205MFx2;
                    n2x.A02 = mc5;
                    n2x.A03 = strValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function4.invoke(n2x);
                }
                return Unit.INSTANCE;
            case 46:
                C3507LuB c3507LuB = (C3507LuB) this.A00;
                1Rt r0 = C3507LuB.A03;
                c3507LuB.A02.A06(N2C.A00);
                return Unit.INSTANCE;
            case 47:
                csz.A0q(obj, 0);
                C3507LuB c3507LuB2 = (C3507LuB) this.A00;
                1Rt r3 = C3507LuB.A03;
                InspirationViewModel.A04(c3507LuB2.A02, obj.toString(), true, false);
                return Unit.INSTANCE;
            case 48:
                String str4 = (String) obj;
                csz.A0q(str4, 0);
                C3507LuB c3507LuB3 = (C3507LuB) this.A00;
                1Rt r4 = C3507LuB.A03;
                InspirationViewModel inspirationViewModel = c3507LuB3.A02;
                inspirationViewModel.A03.EEn(str4);
                InspirationViewModel.A03(inspirationViewModel, inspirationViewModel.A06, null, false);
                return Unit.INSTANCE;
            case 49:
                String strA0u6 = ANR.A0u(obj);
                C3507LuB c3507LuB4 = (C3507LuB) this.A00;
                1Rt r5 = C3507LuB.A03;
                c3507LuB4.A02.A03.EEm(strA0u6);
                return Unit.INSTANCE;
            case 50:
                String strA0u7 = ANR.A0u(obj);
                C3507LuB c3507LuB5 = (C3507LuB) this.A00;
                1Rt r6 = C3507LuB.A03;
                InspirationViewModel inspirationViewModel2 = c3507LuB5.A02;
                inspirationViewModel2.A03.EEn(strA0u7);
                M5D m5d = new M5D();
                m5d.A00 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                inspirationViewModel2.A05(null, m5d);
                return Unit.INSTANCE;
            case 51:
                String strA0u8 = ANR.A0u(obj);
                C3507LuB c3507LuB6 = (C3507LuB) this.A00;
                1Rt r7 = C3507LuB.A03;
                c3507LuB6.A02.A03.EEm(strA0u8);
                return Unit.INSTANCE;
            case 53:
                return Integer.valueOf((001.A00(obj) + 1) % 7Br.A08(this.A00));
            case 54:
                2np r8 = (2np) this.A00;
                AbstractC1603L6w.A1K(r8);
                r8.A00();
                return Unit.INSTANCE;
            case 55:
                C2884Lk8 c2884Lk8 = (C2884Lk8) this.A00;
                Function1 function5 = c2884Lk8.A03;
                ImagineSuggestion imagineSuggestion4 = c2884Lk8.A02;
                int i9 = c2884Lk8.A00;
                csz.A0n(imagineSuggestion4);
                N2R n2r2 = new N2R();
                n2r2.A01 = imagineSuggestion4;
                n2r2.A00 = i9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function5.invoke(n2r2);
                return Unit.INSTANCE;
            case 56:
                abstractC4684MZl = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl);
                c5127MhR = abstractC4684MZl instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl).A01 : null;
                fumVar = ((C3138LoE) this.A00).A07;
                if (c5127MhR != null && (imagineGeneratedMedia = c5127MhR.A01) != null) {
                    Dhg.A1N(imagineGeneratedMedia, fumVar, abstractC4684MZl.A00);
                }
                return Unit.INSTANCE;
            case 57:
                abstractC4684MZl = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl);
                c5127MhR = abstractC4684MZl instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl).A01 : null;
                fumVar = ((C3138LoE) this.A00).A08;
                if (c5127MhR != null) {
                    Dhg.A1N(imagineGeneratedMedia, fumVar, abstractC4684MZl.A00);
                }
                return Unit.INSTANCE;
            case 58:
                Fragment fragment = (Fragment) this.A00;
                C5318MmN c5318MmN = (C5318MmN) C3968M6m.A01(fragment).A0D.getValue();
                C5318MmN.A02(c5318MmN);
                c5318MmN.A08.put("current_screen", "prompt");
                C5318MmN.A04(c5318MmN, "nav_button_tap");
                C3968M6m c3968M6mA01 = C3968M6m.A01(fragment);
                InputMethodManager inputMethodManagerA05 = HqF.A05(c3968M6mA01);
                View view = ((Fragment) c3968M6mA01).mView;
                inputMethodManagerA05.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
                return Unit.INSTANCE;
            case 59:
                InterfaceC6716NSk interfaceC6716NSk = (InterfaceC6716NSk) obj;
                csz.A0q(interfaceC6716NSk, 0);
                Fragment fragment2 = (Fragment) this.A00;
                C5318MmN c5318MmN2 = (C5318MmN) C3968M6m.A01(fragment2).A0D.getValue();
                C5318MmN.A02(c5318MmN2);
                c5318MmN2.A08.put("current_screen", "landing_page");
                C5318MmN.A04(c5318MmN2, "nav_button_tap");
                if (AbstractC1604L6x.A0V(fragment2).A0K && AbstractC1604L6x.A0V(fragment2).A0N) {
                    C3968M6m.A01(fragment2).A0P(null);
                } else {
                    interfaceC6716NSk.ErJ();
                }
                return Unit.INSTANCE;
            case 60:
                List list2 = (List) obj;
                csz.A0q(list2, 0);
                Object objA0y = QJb.A0y(list2);
                if (objA0y != null) {
                    C1744LCw c1744LCwA0q = AbstractC1601L6u.A0q((M8J) this.A00);
                    Yoq yoq = c1744LCwA0q.A0N;
                    do {
                        value5 = yoq.getValue();
                    } while (!yoq.AYl(value5, C5317MmK.A01(N2E.A00, null, (C5317MmK) value5, null, null, null, null, null, null, null, 0.0f, 4055035, false, false, false, false, false, false, false)));
                    1G9.A07(new NIC(objA0y, c1744LCwA0q, (5Bx) null, 57), ViewModelKt.getViewModelScope(c1744LCwA0q));
                }
                return Unit.INSTANCE;
            case 61:
                C5314MmH c5314MmH = (C5314MmH) obj;
                C5314MmH.A03(c5314MmH, A02(c5314MmH, this));
                return Unit.INSTANCE;
            case 62:
                C5314MmH c5314MmH2 = (C5314MmH) obj;
                C5314MmH.A04(c5314MmH2, A02(c5314MmH2, this));
                return Unit.INSTANCE;
            case 63:
                C5314MmH c5314MmH3 = (C5314MmH) obj;
                C5314MmH.A01(c5314MmH3, A02(c5314MmH3, this));
                return Unit.INSTANCE;
            case 64:
                C5314MmH c5314MmH4 = (C5314MmH) obj;
                C5314MmH.A02(c5314MmH4, A02(c5314MmH4, this));
                return Unit.INSTANCE;
            case 65:
                AbstractC1601L6u.A1V(this.A00);
                return Unit.INSTANCE;
            case 66:
                C5314MmH c5314MmH5 = (C5314MmH) obj;
                C5314MmH.A03(c5314MmH5, A02(c5314MmH5, this));
                return Unit.INSTANCE;
            case 67:
                C5314MmH c5314MmH6 = (C5314MmH) obj;
                C5314MmH.A04(c5314MmH6, A02(c5314MmH6, this));
                return Unit.INSTANCE;
            case 68:
                C5314MmH c5314MmH7 = (C5314MmH) obj;
                C5314MmH.A01(c5314MmH7, A02(c5314MmH7, this));
                return Unit.INSTANCE;
            case 69:
                C5314MmH c5314MmH8 = (C5314MmH) obj;
                C5314MmH.A02(c5314MmH8, A02(c5314MmH8, this));
                return Unit.INSTANCE;
            case 70:
                String strA0u9 = ANR.A0u(obj);
                C2964LlQ c2964LlQ = (C2964LlQ) this.A00;
                Function1 function6 = c2964LlQ.A03;
                N34 n34 = new N34();
                n34.A00 = strA0u9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function6.invoke(n34);
                String strA0b = 0SF.A0b(strA0u9, " ");
                c2964LlQ.A01.A05();
                c2964LlQ.A01.A0A(strA0b);
                L9P l9p = c2964LlQ.A01;
                int length = strA0b.length();
                L9P.A03(l9p, length, length);
                return Unit.INSTANCE;
            case 71:
                ((C2711LhL) this.A00).A01.A08(N3M.A00);
                return Unit.INSTANCE;
            case 72:
                ((C3351Lrf) this.A00).A03.invoke(M5V.A00, (Object) null);
                return Unit.INSTANCE;
            case 73:
                ((C3351Lrf) this.A00).A03.invoke(M5U.A00, (Object) null);
                return Unit.INSTANCE;
            case 74:
                ((C3351Lrf) this.A00).A03.invoke(new M5S(true), (Object) null);
                return Unit.INSTANCE;
            case 75:
                ((C3351Lrf) this.A00).A03.invoke(new M5P(true), (Object) null);
                return Unit.INSTANCE;
            case 76:
                1Rt r9 = (1Rt) obj;
                return new C3285Lqb((Fqo) A02(r9, this), r9, C6219N6x.A00);
            case 77:
                1Rt r10 = (1Rt) obj;
                csz.A0q(r10, 0);
                ImagineGeneratedMedia imagineGeneratedMedia7 = ((C3351Lrf) this.A00).A01.A04;
                return imagineGeneratedMedia7 != null ? new C3285Lqb(8f3.A04(imagineGeneratedMedia7.A0G, (java.util.Map) null), r10, C6219N6x.A00) : new C3291Lqh(r10, C6219N6x.A00, false);
            case 78:
                65P r11 = (65P) obj;
                2JS r20 = Fv3.A0r(r11, 0);
                2JR r19 = 2JR.A03;
                Gb1 gb1 = (Gb1) this.A00;
                20X r13 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                long j = Gb1.A0F;
                List list3 = gb1.A03;
                int i10 = 0;
                for (Object obj5 : list3) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4429MPe c4429MPe = (C4429MPe) obj5;
                    1Rt r23 = 2H1.A0h(r13, 1S9.A06(i10 == 0 ? Gb1.A0F : 1S9.A03(Gb1.A0E)), 1S9.A06(i10 == 18k.A0C(list3) ? Gb1.A0F : 1S9.A03(Gb1.A0E)));
                    ArrayList arrayListA0z2 = 001.A0z();
                    String str5 = c4429MPe.A04;
                    if (gb1.A00 == c4429MPe.A01) {
                        z2 = true;
                        if (!csz.areEqual(gb1.A01, c4429MPe.A03)) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    long jA07 = AbstractC5346Mmq.A07(r11, MGT.A0i);
                    NMI nmi = new NMI(i10, 22, c4429MPe, gb1);
                    NNC nnc = new NNC(i10, 7, c4429MPe, gb1);
                    MGW mgw = MGW.A26;
                    MGX mgx = MGX.A2C;
                    MGX mgx2 = MGX.A2F;
                    MGX mgx3 = MGX.A2G;
                    csz.A0o(str5);
                    C3166Log c3166Log = new C3166Log();
                    c3166Log.A0A = str5;
                    c3166Log.A00 = jA07;
                    c3166Log.A0D = z2;
                    c3166Log.A0B = nmi;
                    c3166Log.A0C = nnc;
                    c3166Log.A02 = null;
                    c3166Log.A03 = mgw;
                    c3166Log.A04 = null;
                    c3166Log.A06 = null;
                    c3166Log.A07 = null;
                    c3166Log.A05 = mgx;
                    c3166Log.A08 = mgx2;
                    c3166Log.A09 = mgx3;
                    c3166Log.A01 = r13;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3166Log);
                    arrayListA0z.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    i10 = i11;
                }
                return Fv5.A0e(r13, r20, r19, arrayListA0z);
            case 79:
                ((C3401LsT) this.A00).A06.invoke(M5V.A00, (Object) null);
                return Unit.INSTANCE;
            case 80:
                ((C3401LsT) this.A00).A06.invoke(M5U.A00, (Object) null);
                return Unit.INSTANCE;
            case 81:
                ((C3401LsT) this.A00).A06.invoke(new M5S(true), (Object) null);
                return Unit.INSTANCE;
            case 82:
                ((C3401LsT) this.A00).A06.invoke(new M5P(true), (Object) null);
                return Unit.INSTANCE;
            case 83:
                1Rt r12 = (1Rt) obj;
                return new C3285Lqb((Fqo) A02(r12, this), r12, C6219N6x.A00);
            case 84:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(M6H.A00);
                return Unit.INSTANCE;
            case 85:
                AbstractC4951MeL abstractC4951MeL = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL, ((M89) A02(abstractC4951MeL, this)).A06);
                return Unit.INSTANCE;
            case 86:
                List list4 = (List) obj;
                AbstractC1742LCp abstractC1742LCpA0r = AbstractC1601L6u.A0r((M89) A02(list4, this));
                int size = list4.size();
                if (abstractC1742LCpA0r instanceof M6U) {
                    ((M6U) abstractC1742LCpA0r).A00 = size;
                } else {
                    ((M6T) abstractC1742LCpA0r).A00 = size;
                }
                return Unit.INSTANCE;
            case 87:
                AbstractC4951MeL abstractC4951MeL2 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL2, ((M89) A02(abstractC4951MeL2, this)).A06);
                return Unit.INSTANCE;
            case 88:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(M6Q.A00);
                return Unit.INSTANCE;
            case 89:
                M89 m89 = (M89) this.A00;
                AbstractC1601L6u.A0r(m89).A0G(AbstractC1603L6w.A0f(m89.A05).A0K ? M6H.A00 : M6Q.A00);
                return Unit.INSTANCE;
            case 90:
                AbstractC4951MeL abstractC4951MeL3 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL3, ((C4005M8c) A02(abstractC4951MeL3, this)).A0B);
                return Unit.INSTANCE;
            case 91:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(M6Q.A00);
                return Unit.INSTANCE;
            case 92:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(M6H.A00);
                return Unit.INSTANCE;
            case 93:
            case 94:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(M6Q.A00);
                return Unit.INSTANCE;
            case 95:
                csz.A0n(obj);
                if (obj instanceof M6B) {
                    C4018M8p c4018M8p = (C4018M8p) this.A00;
                    c4018M8p.A04 = true;
                    c4018M8p.A0L();
                    c4018M8p.A02.invoke();
                }
                return Unit.INSTANCE;
            case 96:
                C4018M8p c4018M8p2 = (C4018M8p) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = ((MmD) c4018M8p2).A01;
                7HQ r14 = c4018M8p2.A00;
                Mm8 mm8 = c4018M8p2.A01;
                EnumC4242MHr enumC4242MHr = EnumC4242MHr.A04;
                C6613NOk c6613NOkA04 = A04(c4018M8p2, 95);
                boolean zA1Z = ANS.A1Z(r14, mm8);
                C3402LsU c3402LsU = new C3402LsU();
                c3402LsU.A01 = interfaceC6707NSb;
                c3402LsU.A02 = r14;
                c3402LsU.A03 = mm8;
                c3402LsU.A00 = enumC4242MHr;
                c3402LsU.A06 = zA1Z;
                c3402LsU.A05 = zA1Z;
                c3402LsU.A04 = c6613NOkA04;
                obj2 = c3402LsU;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 97:
                AbstractC4951MeL abstractC4951MeL4 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL4, ((C4019M8q) A02(abstractC4951MeL4, this)).A07);
                return Unit.INSTANCE;
            case 98:
                C4019M8q c4019M8q = (C4019M8q) this.A00;
                return new C3593Lva(((MmD) c4019M8q).A01, c4019M8q.A01, 0Rv.A00, A04(c4019M8q, 97), null, c4019M8q.A0E, false);
            case 99:
                List list5 = (List) obj;
                ((M6T) ((C4019M8q) A02(list5, this)).A07.getValue()).A00 = list5.size();
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                AbstractC4951MeL abstractC4951MeL5 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL5, ((C4019M8q) A02(abstractC4951MeL5, this)).A07);
                return Unit.INSTANCE;
            case 101:
                C4019M8q c4019M8q2 = (C4019M8q) this.A00;
                InterfaceC6707NSb interfaceC6707NSb2 = ((MmD) c4019M8q2).A01;
                String str6 = c4019M8q2.A05;
                AbstractC1742LCp abstractC1742LCpA0l = AbstractC1600L6t.A0l(c4019M8q2.A07);
                Mm8 mm8A0k = AbstractC1600L6t.A0k(c4019M8q2.A06);
                18n.A1B(interfaceC6707NSb2, str6, abstractC1742LCpA0l, mm8A0k);
                C2885Lk9 c2885Lk9 = new C2885Lk9();
                c2885Lk9.A00 = interfaceC6707NSb2;
                c2885Lk9.A03 = str6;
                c2885Lk9.A02 = abstractC1742LCpA0l;
                c2885Lk9.A01 = mm8A0k;
                obj2 = c2885Lk9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 102:
                C4019M8q c4019M8q3 = (C4019M8q) this.A00;
                AbstractC1742LCp abstractC1742LCpA0l2 = AbstractC1600L6t.A0l(c4019M8q3.A07);
                csz.A0n(((MmD) c4019M8q3).A01);
                C3916M4g c3916M4g = C3916M4g.A00;
                csz.A0n(abstractC1742LCpA0l2);
                C2636Lg7 c2636Lg7 = new C2636Lg7();
                c2636Lg7.A00 = abstractC1742LCpA0l2;
                obj2 = c2636Lg7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 103:
                AbstractC1742LCp abstractC1742LCpA0l3 = AbstractC1600L6t.A0l(((C4019M8q) this.A00).A07);
                csz.A0n(abstractC1742LCpA0l3);
                Lg8 lg8 = new Lg8();
                lg8.A00 = abstractC1742LCpA0l3;
                obj2 = lg8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 104:
                AbstractC4951MeL abstractC4951MeL6 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL6, ((C4019M8q) A02(abstractC4951MeL6, this)).A07);
                return Unit.INSTANCE;
            case 105:
                AbstractC4951MeL abstractC4951MeL7 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL7, ((C4021M8s) A02(abstractC4951MeL7, this)).A0C);
                return Unit.INSTANCE;
            case 106:
                C4021M8s c4021M8s = (C4021M8s) this.A00;
                return new C3593Lva(((MmD) c4021M8s).A01, c4021M8s.A05, 0Rv.A00, A04(c4021M8s, 105), ((M6U) c4021M8s.A0C.getValue()).A0U, c4021M8s.A0E, true);
            case 107:
                List list6 = (List) obj;
                ((M6U) ((C4021M8s) A02(list6, this)).A0C.getValue()).A00 = list6.size();
                return Unit.INSTANCE;
            case 108:
                AbstractC4951MeL abstractC4951MeL8 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL8, ((C4021M8s) A02(abstractC4951MeL8, this)).A0C);
                return Unit.INSTANCE;
            case 109:
                C4021M8s c4021M8s2 = (C4021M8s) this.A00;
                InterfaceC6707NSb interfaceC6707NSb3 = ((MmD) c4021M8s2).A01;
                String str7 = c4021M8s2.A0A;
                AbstractC1742LCp abstractC1742LCpA0l4 = AbstractC1600L6t.A0l(c4021M8s2.A0C);
                Mm8 mm8A0k2 = AbstractC1600L6t.A0k(c4021M8s2.A0B);
                Integer num = 0Rv.A00;
                18n.A1B(interfaceC6707NSb3, str7, abstractC1742LCpA0l4, mm8A0k2);
                C2965LlR c2965LlR = new C2965LlR();
                c2965LlR.A00 = interfaceC6707NSb3;
                c2965LlR.A04 = str7;
                c2965LlR.A02 = abstractC1742LCpA0l4;
                c2965LlR.A01 = mm8A0k2;
                c2965LlR.A03 = num;
                obj2 = c2965LlR;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 110:
                AbstractC4951MeL abstractC4951MeL9 = (AbstractC4951MeL) obj;
                C4021M8s c4021M8s3 = (C4021M8s) A02(abstractC4951MeL9, this);
                ImagineMEmuParams imagineMEmuParams = c4021M8s3.A08;
                EnumC4242MHr enumC4242MHr2 = imagineMEmuParams.A00;
                if (enumC4242MHr2 == EnumC4242MHr.A06 && (abstractC4951MeL9 instanceof M6B)) {
                    new C4021M8s(((MmD) c4021M8s3).A00, ((MmD) c4021M8s3).A01, new ImagineMEmuParams(enumC4242MHr2, imagineMEmuParams.A01, imagineMEmuParams.A02, imagineMEmuParams.A03, 0Rv.A0C, imagineMEmuParams.A04, imagineMEmuParams.A07, imagineMEmuParams.A09, imagineMEmuParams.A06, imagineMEmuParams.A0A, imagineMEmuParams.A0B, imagineMEmuParams.A08, imagineMEmuParams.A0C, imagineMEmuParams.A0D, imagineMEmuParams.A0G, imagineMEmuParams.A0K, imagineMEmuParams.A0P, imagineMEmuParams.A0F, imagineMEmuParams.A0H, imagineMEmuParams.A0O, imagineMEmuParams.A0N, imagineMEmuParams.A0J, imagineMEmuParams.A0L, imagineMEmuParams.A0M, imagineMEmuParams.A0I, imagineMEmuParams.A0E), c4021M8s3.A0D).A0J();
                } else {
                    AbstractC1742LCp.A00(abstractC4951MeL9, c4021M8s3.A0C);
                }
                return Unit.INSTANCE;
            case 111:
                C4021M8s c4021M8s4 = (C4021M8s) this.A00;
                InterfaceC6707NSb interfaceC6707NSb4 = ((MmD) c4021M8s4).A01;
                7HQ r15 = c4021M8s4.A05;
                Mm8 mm8A0k3 = AbstractC1600L6t.A0k(c4021M8s4.A0B);
                EnumC4242MHr enumC4242MHr3 = c4021M8s4.A08.A00;
                C6613NOk c6613NOkA05 = A04(c4021M8s4, 110);
                csz.A0o(r15);
                csz.A0f(mm8A0k3);
                C3402LsU c3402LsU2 = new C3402LsU();
                c3402LsU2.A01 = interfaceC6707NSb4;
                c3402LsU2.A02 = r15;
                c3402LsU2.A03 = mm8A0k3;
                c3402LsU2.A00 = enumC4242MHr3;
                c3402LsU2.A06 = false;
                c3402LsU2.A05 = false;
                c3402LsU2.A04 = c6613NOkA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3402LsU2;
            case 112:
                C4021M8s c4021M8s5 = (C4021M8s) A02(obj, this);
                0V3 r16 = c4021M8s5.A0C;
                anl anlVar = ((M6U) r16.getValue()).A05;
                if (anlVar == null || (list = anlVar.A03) == null) {
                    list = EnumC4147MDq.A00;
                }
                if (list.size() == 1) {
                    z = list.contains(EnumC4147MDq.A04);
                }
                InterfaceC6707NSb interfaceC6707NSb5 = ((MmD) c4021M8s5).A01;
                7HQ r17 = c4021M8s5.A05;
                C5120MhK c5120MhK = ((M6U) r16.getValue()).A06.A00.A00;
                Bitmap bitmap = c5120MhK != null ? c5120MhK.A00 : null;
                JVz jVz = (JVz) QJb.A0y(((M6U) r16.getValue()).A06.A01.A01);
                String str8 = jVz != null ? jVz.A01 : null;
                NIY niyA13 = AbstractC1600L6t.A13(r16.getValue(), 82);
                NIY niyA14 = AbstractC1600L6t.A13(r16.getValue(), 83);
                anl anlVar2 = ((M6U) r16.getValue()).A05;
                if (anlVar2 == null || (enumC4147MDq = anlVar2.A02) == null) {
                    enumC4147MDq = EnumC4147MDq.A04;
                }
                Integer num2 = c4021M8s5.A08.A04;
                20X r18 = 1Rt.A02;
                csz.A0n(interfaceC6707NSb5);
                csz.A0o(r17);
                C3139LoF c3139LoF = new C3139LoF();
                c3139LoF.A02 = interfaceC6707NSb5;
                c3139LoF.A03 = r17;
                c3139LoF.A00 = bitmap;
                c3139LoF.A06 = str8;
                c3139LoF.A07 = list;
                c3139LoF.A04 = enumC4147MDq;
                c3139LoF.A0A = z;
                c3139LoF.A09 = niyA14;
                c3139LoF.A08 = niyA13;
                c3139LoF.A01 = r18;
                c3139LoF.A05 = num2;
                obj2 = c3139LoF;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 113:
                C4021M8s c4021M8s6 = (C4021M8s) this.A00;
                M6U m6u = (M6U) c4021M8s6.A0C.getValue();
                Mm8 mm8A0k4 = AbstractC1600L6t.A0k(c4021M8s6.A0B);
                csz.A0n(m6u);
                csz.A0o(mm8A0k4);
                C2713LhN c2713LhN = new C2713LhN();
                c2713LhN.A01 = m6u;
                c2713LhN.A00 = mm8A0k4;
                obj2 = c2713LhN;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj2;
            case 114:
                AbstractC4951MeL abstractC4951MeL10 = (AbstractC4951MeL) obj;
                AbstractC1742LCp.A00(abstractC4951MeL10, ((C4021M8s) A02(abstractC4951MeL10, this)).A0C);
                return Unit.INSTANCE;
            case 115:
                ((C3593Lva) this.A00).A02.invoke(M6H.A00);
                return Unit.INSTANCE;
            case 116:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder, (5aO) A02(spannableStringBuilder, this), 2132028317);
                return Unit.INSTANCE;
            case 117:
                SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder2, (5aO) A02(spannableStringBuilder2, this), 2132028319);
                return Unit.INSTANCE;
            case 118:
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder3, (5aO) A02(spannableStringBuilder3, this), 2132028384);
                return Unit.INSTANCE;
            case 119:
                SpannableStringBuilder spannableStringBuilder4 = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder4, (2Gk) A02(spannableStringBuilder4, this), 2132028317);
                return Unit.INSTANCE;
            case 120:
                zA1V = 001.A1V(obj);
                function1 = ((C3593Lva) this.A00).A02;
                AbstractC4951MeL.A01(zA1V ? C6129N3d.A00 : C6130N3e.A00, function1);
                M6B m6b = new M6B();
                m6b.A00 = zA1V;
                obj4 = m6b;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 121:
                SpannableStringBuilder spannableStringBuilder5 = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder5, (2Gk) A02(spannableStringBuilder5, this), 2132028355);
                return Unit.INSTANCE;
            case 122:
                SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) obj;
                AbstractC1600L6t.A1N(spannableStringBuilder6, (2Gk) A02(spannableStringBuilder6, this), 2132028355);
                return Unit.INSTANCE;
            case 123:
                return this.A00;
            case 124:
                A05((2Vu) A02(obj, this), obj, 123);
                return Unit.INSTANCE;
            case 125:
                1Rt r21 = (1Rt) obj;
                csz.A0q(r21, 0);
                return new C3291Lqh(r21, C6214N6s.A00, this.A00 instanceof N3U);
            case 126:
                AbstractC4951MeL abstractC4951MeL11 = (AbstractC4951MeL) obj;
                ((C2885Lk9) A02(abstractC4951MeL11, this)).A02.A0G(abstractC4951MeL11);
                return Unit.INSTANCE;
            case 127:
                zA1V2 = 001.A1V(obj);
                abstractC1742LCp = ((C2885Lk9) this.A00).A02;
                if (zA1V2) {
                    nrq = C6129N3d.A00;
                } else {
                    nrq = C6130N3e.A00;
                }
                AbstractC4951MeL.A00(nrq, abstractC1742LCp);
                return Unit.INSTANCE;
            case 128:
                csz.A0q(obj, 0);
                if (!obj.equals(M64.A00)) {
                    C3590LvX c3590LvX = (C3590LvX) this.A00;
                    c3590LvX.A04.invoke(M6N.A00);
                    0I6 r22 = 3dx.A00().AT6("memu_onboarding", 164832702);
                    if (r22 != null) {
                        r22.ABO("camera_init", false);
                        r22.report();
                    }
                    AbstractC4951MeL.A01(C6132N3g.A00, c3590LvX.A04);
                }
                return Unit.INSTANCE;
            case 129:
                JSONObject jSONObject = (JSONObject) obj;
                Function1 function7 = ((C3590LvX) A02(jSONObject, this)).A04;
                M6E m6e = new M6E();
                m6e.A00 = jSONObject;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function7.invoke(m6e);
                return Unit.INSTANCE;
            case 130:
                AbstractC4951MeL abstractC4951MeL12 = (AbstractC4951MeL) obj;
                ((Lg8) A02(abstractC4951MeL12, this)).A00.A0G(abstractC4951MeL12);
                return Unit.INSTANCE;
            case 131:
                L82.A02((2Vu) this.A00, 168);
                return Unit.INSTANCE;
            case 132:
                L82.A02((2Vu) this.A00, 169);
                return Unit.INSTANCE;
            case 133:
                AbstractC4951MeL abstractC4951MeL13 = (AbstractC4951MeL) obj;
                ((C2965LlR) A02(abstractC4951MeL13, this)).A02.A0G(abstractC4951MeL13);
                return Unit.INSTANCE;
            case 134:
                zA1V2 = 001.A1V(obj);
                abstractC1742LCp = ((C2965LlR) this.A00).A02;
                if (zA1V2) {
                    nrq = C6129N3d.A00;
                } else {
                    nrq = C6130N3e.A00;
                }
                AbstractC4951MeL.A00(nrq, abstractC1742LCp);
                return Unit.INSTANCE;
            case 135:
                return this.A00;
            case 136:
                20X r24 = Fv3.A0S(obj, 0);
                1Rt r27 = 2H1.A02(r24);
                C5151Mhq c5151Mhq = (C5151Mhq) this.A00;
                ArrayList arrayListA0z3 = 001.A0z();
                String str9 = c5151Mhq.A02;
                if (str9 == null) {
                    str9 = "";
                }
                arrayListA0z3.add(new C3489Ltt(null, null, 2H1.A0L(2H1.A02(r24), Fv5.A0t()), 1QN.A01, null, 1RT.A03, MGY.A2d, MGV.A0b, GqK.A00, str9, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            case 137:
                boolean zA1V3 = 001.A1V(obj);
                M6U m6u2 = ((C2713LhN) this.A00).A01;
                if (zA1V3) {
                    m6u2.A0H();
                } else {
                    M6U.A06(m6u2, null);
                }
                return Unit.INSTANCE;
            case 138:
                ((C3057Lmv) this.A00).A04.invoke();
                return Unit.INSTANCE;
            case 139:
                C5115MhF c5115MhF = (C5115MhF) obj;
                ANT.A1A(c5115MhF);
                Fv8.A0B(c5115MhF).A0O(((C3057Lmv) this.A00).A05);
                return Unit.INSTANCE;
            case 140:
                zA1V = 001.A1V(obj);
                NRQ nrq2 = zA1V ? C6129N3d.A00 : C6130N3e.A00;
                C3402LsU c3402LsU3 = (C3402LsU) this.A00;
                AbstractC4951MeL.A01(nrq2, c3402LsU3.A04);
                function1 = c3402LsU3.A04;
                M6B m6b2 = new M6B();
                m6b2.A00 = zA1V;
                obj4 = m6b2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(obj4);
                return Unit.INSTANCE;
            case 141:
                ((C4696Ma3) this.A00).A03.invoke(M6H.A00);
                return Unit.INSTANCE;
            case 142:
                C4696Ma3 c4696Ma3 = (C4696Ma3) this.A00;
                c4696Ma3.A03.invoke(c4696Ma3.A01.A0K ? M6H.A00 : M6Q.A00);
                return Unit.INSTANCE;
            case 143:
                ((C4696Ma3) this.A00).A03.invoke(M6Q.A00);
                return Unit.INSTANCE;
            case 144:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                InterfaceC6707NSb interfaceC6707NSbA0F = abstractC1735LCe.A0F();
                String str10 = ImaginePresetsIntentsRepository.A02;
                long j2 = ((N0H) abstractC1735LCe.A0D()).A00.A00;
                5tF r25 = AbstractC1601L6u.A0N(interfaceC6707NSbA0F);
                ImaginePresetsIntentsRepository imaginePresetsIntentsRepository = new ImaginePresetsIntentsRepository();
                imaginePresetsIntentsRepository.A00 = j2;
                imaginePresetsIntentsRepository.A01 = r25;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                ImaginePresetsIntentsArgs imaginePresetsIntentsArgs = ((N0H) abstractC1735LCe.A0D()).A00;
                csz.A0q(imaginePresetsIntentsArgs, 1);
                C5039Mfq c5039Mfq = new C5039Mfq();
                c5039Mfq.A02 = imaginePresetsIntentsArgs;
                String strA0f = 18l.A0f();
                c5039Mfq.A04 = strA0f;
                ImagineSource imagineSource = imaginePresetsIntentsArgs.A02;
                String str11 = imaginePresetsIntentsArgs.A03;
                if (str11 == null) {
                    str11 = "";
                }
                4So r110 = imaginePresetsIntentsArgs.A01;
                boolean z6 = imaginePresetsIntentsArgs.A05;
                String str12 = imaginePresetsIntentsArgs.A04;
                MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, r110, null, strA0f, str11, null, null, null, null, null, null, null, null, null);
                ImageAspectRatio imageAspectRatio = ImageAspectRatio.SQUARE;
                ImagineCanvasParams imagineCanvasParams2 = new ImagineCanvasParams(r110, imageAspectRatio, imageAspectRatio, null, imagineSource, null, metaAILoggingParams, null, null, strA0f, str11, null, str12, null, null, null, null, null, null, null, null, null, null, "4", null, QJa.A00, 1.0f, 6, false, z6, false, true, false, false, false, false, false, false, false, false, false, false, false, true);
                c5039Mfq.A01 = AbstractC5255Mkh.A00(interfaceC6707NSbA0F, imagineCanvasParams2, AbstractC4531MTi.A00(interfaceC6707NSbA0F, imagineCanvasParams2.A08));
                c5039Mfq.A05 = 0Uz.A01(C6564NMm.A05(42));
                int i12 = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                LDO ldo = new LDO();
                ldo.A01 = imaginePresetsIntentsRepository;
                ldo.A02 = c5039Mfq;
                ArrayList arrayListA10 = 001.A10(12);
                do {
                    arrayListA10.add(null);
                    i12++;
                } while (i12 < 12);
                Yod yodA02 = EyS.A02(arrayListA10);
                huj hujVar = huj.A01;
                C5242MkQ c5242MkQ = new C5242MkQ();
                c5242MkQ.A02 = yodA02;
                c5242MkQ.A00 = "";
                c5242MkQ.A01 = hujVar;
                c5242MkQ.A03 = false;
                3Bf r26 = Dhh.A0y(c5242MkQ);
                ldo.A09 = r26;
                1hc r28 = 1wV.A00();
                ldo.A07 = r28;
                ldo.A0A = Dhg.A10((5Jf) null, r26);
                ldo.A08 = 1wd.A02(r28);
                ldo.A05 = 4HW.A18();
                c5039Mfq.A01.ED9();
                LDO.A01(ldo, false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ldo;
            case 145:
                C3362Lrq c3362Lrq = (C3362Lrq) this.A00;
                long j3 = C3362Lrq.A05;
                Dhg.A1N(c3362Lrq.A02.A02, c3362Lrq.A04, c3362Lrq.A00);
                return Unit.INSTANCE;
            case 146:
                LDO ldo2 = ((C2637Lg9) this.A00).A00;
                if (!ldo2.A0B) {
                    ldo2.A0B = true;
                    C6085N1j c6085N1j2 = (C6085N1j) ldo2.A02.A01;
                    AbstractC1600L6t.A1Z(C6085N1j.A00(c6085N1j2));
                    C6085N1j.A02(c6085N1j2, "screen_impression");
                }
                return Unit.INSTANCE;
            case 147:
            case 148:
                return L9P.A00(((C3484Lto) this.A00).A00);
            case 149:
                return Fv3.A0t(QJX.A19(((C3176Loq) this.A00).A03.A04()));
            case 150:
                return L9P.A00(((C3176Loq) this.A00).A03);
            case 151:
                return ((C3176Loq) this.A00).A03.A04();
            case 152:
                C3149LoP c3149LoP = (C3149LoP) this.A00;
                c3149LoP.A04.invoke(c3149LoP.A02);
                return Unit.INSTANCE;
            case 153:
                1xS r29 = (1xS) obj;
                csz.A0n(r29);
                return 18n.A0Y("_", AbstractC1601L6u.A13(((MNY) r29.A01).A00), r29.A00 == ((C3171Lol) this.A00).A02.size() - 1);
            case 154:
                1xS r30 = (1xS) obj;
                csz.A0q(r30, 0);
                return new Object[]{(2Vu) this.A00, ((MNY) r30.A01).A01};
            case 155:
                ((C3166Log) this.A00).A0B.invoke();
                return Unit.INSTANCE;
            case 156:
                C3166Log c3166Log2 = (C3166Log) this.A00;
                Function1 function8 = c3166Log2.A0C;
                if (function8 != null) {
                    function8.invoke(c3166Log2.A0A);
                }
                return Unit.INSTANCE;
            case 157:
                C5145Mhk c5145Mhk = (C5145Mhk) obj;
                return new C5145Mhk((ImagineGeneratedMedia) A02(c5145Mhk, this), c5145Mhk.A01, c5145Mhk.A02, c5145Mhk.A03, c5145Mhk.A04, c5145Mhk.A05, c5145Mhk.A06);
            case 158:
                ((C3286Lqc) this.A00).A01.invoke();
                return Unit.INSTANCE;
            case 160:
                C5145Mhk c5145Mhk2 = (C5145Mhk) obj;
                return new C5145Mhk((ImagineGeneratedMedia) A02(c5145Mhk2, this), c5145Mhk2.A01, c5145Mhk2.A02, c5145Mhk2.A03, c5145Mhk2.A04, c5145Mhk2.A05, c5145Mhk2.A06);
            case 161:
                C4423MOy c4423MOy = (C4423MOy) obj;
                csz.A0q(c4423MOy, 0);
                C3584LvR c3584LvR = (C3584LvR) this.A00;
                long j4 = C3584LvR.A02;
                MZ0 mz0 = c3584LvR.A01.A09;
                if (c4423MOy.A03) {
                    Yoq yoq2 = mz0.A0C;
                    if (!(AbstractC1600L6t.A0n(yoq2).A03 instanceof C3929M4u)) {
                        do {
                            value4 = yoq2.getValue();
                            str = c4423MOy.A00;
                        } while (!yoq2.AYl(value4, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value4, null, null, null, null, null, str, null, null, null, null, null, null, 0, 0, -2097153, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        C5318MmN c5318MmN3 = mz0.A01;
                        if (c5318MmN3 != null) {
                            String str13 = csz.areEqual(str, mz0.A06) ? "self" : "other";
                            java.util.Map mapA01 = C5318MmN.A00(c5318MmN3);
                            mapA01.put("button_name", "add_me");
                            mapA01.put("profile_relationship", str13);
                            C5318MmN.A04(c5318MmN3, "memu_profile_selected");
                        }
                        if (!csz.areEqual(str, mz0.A07)) {
                            MZ0.A00(mz0);
                        }
                    }
                } else {
                    C5081Mge c5081Mge = mz0.A03;
                    if (c5081Mge != null) {
                        c5081Mge.A01(new C5108Mh8("This person hasn't created their AI profile yet.", null));
                    }
                }
                return Unit.INSTANCE;
            case 162:
                C4423MOy c4423MOy2 = (C4423MOy) obj;
                csz.A0n(c4423MOy2);
                boolean z7 = c4423MOy2.A03;
                C3584LvR c3584LvR2 = (C3584LvR) this.A00;
                long j5 = C3584LvR.A02;
                if (z7) {
                    c3584LvR2.A01.A07(c4423MOy2);
                } else {
                    C1743LCt c1743LCt = c3584LvR2.A01;
                    C5318MmN c5318MmN4 = c1743LCt.A04;
                    if (c5318MmN4 != null) {
                        C5318MmN.A01(c5318MmN4);
                        C5318MmN.A04(c5318MmN4, "memu_onboarding_launch");
                    }
                    Yoq yoq3 = c1743LCt.A0K;
                    do {
                        value3 = yoq3.getValue();
                        c3970M6o = new C3970M6o();
                        c3970M6o.A00 = "";
                    } while (!AbstractC1600L6t.A1a(value3, c3970M6o, yoq3));
                }
                return Unit.INSTANCE;
            case 163:
                C3584LvR c3584LvR3 = (C3584LvR) this.A00;
                long j6 = C3584LvR.A02;
                c3584LvR3.A01.A09(N3M.A00);
                return Unit.INSTANCE;
            case 164:
            case 165:
            case 168:
                M8M.A04((M8M) this.A00);
                return Unit.INSTANCE;
            case 166:
                C3969M6n.A01((Fragment) this.A00).A0R();
                return Unit.INSTANCE;
            case 167:
                C3969M6n.A01((Fragment) this.A00).A0Q();
                return Unit.INSTANCE;
            case 169:
                C4423MOy c4423MOy3 = (C4423MOy) obj;
                C1743LCt c1743LCtA0s = AbstractC1601L6u.A0s((M8M) this.A00);
                csz.A0p(c4423MOy3);
                C5318MmN c5318MmN5 = c1743LCtA0s.A04;
                if (c5318MmN5 != null) {
                    C5318MmN.A01(c5318MmN5);
                    C5318MmN.A04(c5318MmN5, "invitable_profile_selected");
                }
                Yoq yoq4 = c1743LCtA0s.A0B.A03;
                do {
                    value = yoq4.getValue();
                    c5129MhTA00 = (C5129MhT) value;
                    List list7 = c5129MhTA00.A01;
                    if ((list7 instanceof Collection) && list7.isEmpty()) {
                        c5129MhTA00 = C5129MhT.A00(c5129MhTA00.A00, QJb.A1E(c4423MOy3, list7), c5129MhTA00.A03, c5129MhTA00.A02);
                    } else {
                        Iterator it = list7.iterator();
                        do {
                            if (!it.hasNext()) {
                                c5129MhTA00 = C5129MhT.A00(c5129MhTA00.A00, QJb.A1E(c4423MOy3, list7), c5129MhTA00.A03, c5129MhTA00.A02);
                            }
                        } while (!csz.areEqual(((C4423MOy) it.next()).A00, c4423MOy3.A00));
                    }
                } while (!yoq4.AYl(value, c5129MhTA00));
                Yoq yoq5 = c1743LCtA0s.A0L;
                do {
                    value2 = yoq5.getValue();
                } while (!yoq5.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, null, null, c4423MOy3.A00, null, null, null, null, null, null, 0, 0, -2097153, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                c1743LCtA0s.A07(c4423MOy3);
                return Unit.INSTANCE;
        }
    }
}
