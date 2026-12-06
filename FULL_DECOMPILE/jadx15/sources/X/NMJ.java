package X;

import android.content.Context;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMJ extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMJ(2Gk r2, 7HS r3) {
        super(0);
        this.$t = 14;
        this.A02 = r2;
        this.A00 = r3;
        this.A01 = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        String str;
        int i;
        C4449MPz c4449MPz;
        Function1 function1;
        Object obj;
        switch (this.$t) {
            case 0:
                C2901LkP c2901LkP = (C2901LkP) this.A02;
                Function0 function0 = c2901LkP.A02;
                if (function0 != null) {
                    function0.invoke();
                }
                Context contextA06 = Fv3.A06(this.A01);
                String str2 = ((MOU) this.A00).A01;
                String strA0I = null;
                if (str2 != null && str2.length() != 0) {
                    if (str2.startsWith("meta-ai://")) {
                        String str3 = MJV.A00;
                        if (str3 != null) {
                            int iHashCode = str3.hashCode();
                            if (iHashCode != 3260) {
                                if (iHashCode != 3358) {
                                    if (iHashCode == 3361041 && str3.equals("msgr")) {
                                        str = "fb-messenger://";
                                        strA0I = 3C9.A0I(str2, "meta-ai://", str);
                                    }
                                } else if (str3.equals("ig")) {
                                    str = "instagram://";
                                    strA0I = 3C9.A0I(str2, "meta-ai://", str);
                                }
                            } else if (str3.equals("fb")) {
                                str = "fb://";
                                strA0I = 3C9.A0I(str2, "meta-ai://", str);
                            }
                        }
                    } else {
                        List list = AbstractC4581MVg.A00;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String strA0n = 001.A0n(it);
                                csz.A0o(strA0n);
                                if (str2.startsWith(strA0n)) {
                                    strA0I = str2;
                                }
                            }
                        }
                    }
                }
                if (strA0I != null) {
                    try {
                        if (!FoaLinkLauncher.A00.A00(contextA06, c2901LkP.A00, 0Rv.A0C, 0Rv.A01, strA0I)) {
                            0sS.A0L("MetaAIQuotaUpsellCard", "FoaLinkLauncher failed to route: %s", new Object[]{strA0I});
                        }
                    } catch (Exception e) {
                        0sS.A0K("MetaAIQuotaUpsellCard", "Failed to launch CTA deeplink: %s", new Object[]{strA0I, e});
                    }
                    break;
                } else {
                    0sS.A0L("MetaAIQuotaUpsellCard", "Cannot resolve CTA URL=%s, appSurface=%s", new Object[]{str2, MJV.A00});
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                MLI mli = (MLI) this.A01;
                Object obj2 = this.A00;
                Object obj3 = this.A02;
                csz.A0n(obj2);
                csz.A0o(obj3);
                mli.A02.set(obj2);
                mli.A03.set(obj3);
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Object obj4 = this.A00;
                Object obj5 = this.A02;
                Object obj6 = this.A01;
                18m.A1A(obj4, obj5, obj6);
                MLI mli2 = new MLI();
                mli2.A02 = new AtomicReference(obj4);
                mli2.A03 = new AtomicReference(obj5);
                C6615NOm c6615NOmA04 = C6615NOm.A04(obj6, mli2, 142);
                MKZ mkz = new MKZ();
                mkz.A01 = c6615NOmA04;
                mkz.A00 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mli2.A01 = mkz;
                mli2.A00 = new L8A(mli2, 14);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mli2;
            case 3:
                AoM aoMA00 = AoL.A00(C3543Lum.A07);
                AbstractC4953MeN.A01(aoMA00, "see_more");
                AbstractC5256Mki.A02(aoMA00, this.A01);
                aoMA00.A03();
                Fxr fxr = ((C3543Lum) this.A02).A01;
                if (fxr != null) {
                    fxr.A00(0, 59, "rich_response_table_open_cta");
                }
                4HW.A1R(this.A00);
                return Unit.INSTANCE;
            case 4:
                try {
                    MetaAIRichTextComponentV2 metaAIRichTextComponentV2 = (MetaAIRichTextComponentV2) this.A02;
                    2Gk r5 = (2Gk) this.A01;
                    C4658MYg c4658MYg = (C4658MYg) this.A00;
                    String str4 = metaAIRichTextComponentV2.A05;
                    MGV mgv = metaAIRichTextComponentV2.A04;
                    InterfaceC6707NSb interfaceC6707NSb = metaAIRichTextComponentV2.A01;
                    C6403NEb c6403NEb = metaAIRichTextComponentV2.A02;
                    CharSequence charSequenceA02 = C5285MlC.A04.A02(AbstractC5273Mkz.A01(r5, interfaceC6707NSb, mgv, str4, c6403NEb.A0j, metaAIRichTextComponentV2.A00, c6403NEb.A1H));
                    List list2 = metaAIRichTextComponentV2.A06;
                    if (list2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                        for (Object obj7 : list2) {
                            if ((obj7 instanceof M7V) || (obj7 instanceof C3984M7h) || (obj7 instanceof M7U)) {
                                C5309Mm7 c5309Mm7 = metaAIRichTextComponentV2.A07;
                                csz.A0n(c5309Mm7);
                                N1T n1t = new N1T();
                                n1t.A00 = c5309Mm7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                NT5 nt5 = null;
                                charSequenceA02 = new RichResponseInlineEntityManagerImpl(n1t, AbstractC5273Mkz.A00(r5, c4658MYg, c6403NEb, mgv), nt5, nt5, nt5, nt5, nt5, nt5, nt5, nt5, 8186).ACC(r5.A0D.A0B, charSequenceA02, list2);
                            }
                        }
                    }
                    return new SpannedString(charSequenceA02);
                } catch (Exception unused) {
                    return new SpannedString(((MetaAIRichTextComponentV2) this.A02).A05);
                }
            case 5:
                2Vu r6 = (2Vu) this.A00;
                int iA04 = Fv7.A04(r6);
                C3128Lo4 c3128Lo4 = (C3128Lo4) this.A02;
                SpannedString spannedString = c3128Lo4.A05;
                csz.A0q(spannedString, 0);
                if (iA04 < spannedString.length() - 1 && AbstractC1602L6v.A1Z(this.A01)) {
                    return c3128Lo4.A05.subSequence(0, Fv7.A04(r6));
                }
                Fv4.A1H((2Vu) this.A01, c3128Lo4.A07);
                return c3128Lo4.A05;
            case 6:
                return QJa.A00;
            case 7:
                FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) this.A00;
                if (feedbackFragmentArgs.A03.intValue() != 0) {
                    Object obj8 = this.A02;
                    return new C3536Luf(1Rt.A02, null, null, C6612NOj.A03(obj8, 164), C6612NOj.A03(obj8, 165), null, false);
                }
                List list3 = feedbackFragmentArgs.A04;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = feedbackFragmentArgs.A01;
                Integer num = feedbackFragmentArgs.A02;
                20X r4 = 1Rt.A02;
                NTY nty = (NTY) this.A01;
                MGY mgy = MGY.A1t;
                MEJ mej = MEJ.Default;
                Fragment fragment = (Fragment) this.A02;
                fragment.requireContext();
                return new C3477Lth(20Y.A0G(r4, nty.AYS(mgy, mej.A00())), 1QN.A01, feedbackSuggestionPreviewState, null, num, list3, C6562NMk.A04(fragment, 61), C6562NMk.A04(fragment, 62), null, new NPS(fragment, 19), false, true);
            case 8:
                C3129Lo5 c3129Lo5 = (C3129Lo5) this.A02;
                if (c3129Lo5.A09 && AbstractC1602L6v.A1Z(this.A00) && (i = c3129Lo5.A00) >= 0 && i < c3129Lo5.A04.size()) {
                    ((62i) this.A01).A02(c3129Lo5.A00, 0);
                }
                return Fv3.A0K(C1655L8w.A01(39));
            case 9:
                return new LEG(5, this.A00, this.A01, this.A02);
            case 10:
                C5282Ml9 c5282Ml9 = (C5282Ml9) this.A02;
                Function0 function2 = c5282Ml9.A0B;
                if (function2 != null) {
                    function2.invoke();
                }
                try {
                    4HW.A1R(this.A00);
                    break;
                } catch (Exception e2) {
                    0sS.A0H("QuotaToastUiController", "Subscribed toast CTA handler threw", e2);
                }
                C5282Ml9.A02(c5282Ml9);
                4HW.A1R(this.A01);
                return Unit.INSTANCE;
            case 11:
                C5338Mmi c5338Mmi = (C5338Mmi) this.A02;
                AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
                if ((abstractC4520MSx instanceof C3914M4e) || (abstractC4520MSx instanceof M4Y)) {
                    Fv3.A1X(this.A01);
                }
                if (!csz.areEqual(c5338Mmi.A08, C3910M4a.A00)) {
                    Fv3.A1X(this.A00);
                }
                return Fv3.A0K(C1655L8w.A01(78));
            case 12:
                Handler handler = (Handler) this.A01;
                Runnable runnable = (Runnable) this.A02;
                Runnable runnable2 = (Runnable) this.A00;
                handler.removeCallbacks(runnable);
                handler.removeCallbacks(runnable2);
                return Unit.INSTANCE;
            case 13:
                Handler handler2 = (Handler) this.A01;
                Runnable runnable3 = (Runnable) this.A02;
                Runnable runnable4 = (Runnable) this.A00;
                handler2.removeCallbacks(runnable3);
                handler2.removeCallbacks(runnable4);
                handler2.post(runnable3);
                return Fv3.A0K(new NMJ(12, handler2, runnable3, runnable4));
            case 14:
                return AbstractC5346Mmq.A0E((2Gk) this.A02, (7HS) this.A00, (Integer) this.A01);
            case 15:
                C4766MbJ c4766MbJ = (C4766MbJ) this.A01;
                List list4 = c4766MbJ.A01;
                if (list4 != null && !list4.isEmpty()) {
                    LDN ldn = ((C3224Lpc) this.A02).A00;
                    List list5 = c4766MbJ.A01;
                    if (list5 != null && (c4449MPz = (C4449MPz) list5.get(001.A00(((1PX) this.A00).A00))) != null) {
                        ldn.A04 = c4449MPz;
                        if (!ldn.A07.getAndSet(true)) {
                            LDN.A00(ldn);
                            if (18n.A1X(ldn.A0A)) {
                                ldn.A02.postDelayed(ldn.A05, 200L);
                            }
                        }
                    }
                }
                return Fv3.A0K(NMD.A00(this.A02, 35));
            case 16:
                1PS r2 = ((2Gk) this.A01).A0D;
                C5110MhA c5110MhA = (C5110MhA) this.A00;
                C2983Llj c2983Llj = (C2983Llj) this.A02;
                AbstractC5259Mkl.A03(r2, c5110MhA, c2983Llj.A02, c2983Llj.A01, null, null, null, C1655L8w.A01(30), 0, 0, 8388659);
                return Unit.INSTANCE;
            case 17:
                int iOrdinal = ((MBD) this.A00).ordinal();
                if (iOrdinal == 0) {
                    function1 = ((C3455LtL) this.A02).A05;
                    obj = this.A01;
                } else {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    function1 = ((C3455LtL) this.A02).A03;
                    obj = ((C6230N7i) this.A01).A03;
                }
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 18:
                C3036Lma c3036Lma = (C3036Lma) this.A02;
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(c3036Lma.A04);
                ((2o3) this.A01).A06(spannableStringBuilderA0A, (Integer) null, false);
                if (c3036Lma.A02.A1T) {
                    C6204N6i c6204N6i = (C6204N6i) ((InterfaceC6690NRk) this.A00);
                    6bR.A00(spannableStringBuilderA0A, (5BW) 18k.A0n(c6204N6i.A00), c6204N6i.A01, 15);
                }
                return new SpannedString(spannableStringBuilderA0A);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMJ(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }
}
