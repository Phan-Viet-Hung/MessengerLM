package X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Luf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3536Luf extends 1NX {
    public final FeedbackSuggestionPreviewState A00;
    public final Function1 A01;
    public final Function1 A02;
    public final Function1 A03;
    public final 1Rt A04;
    public final Integer A05;
    public final boolean A06;

    public C3536Luf(1Rt r1, FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Integer num, Function1 function1, Function1 function2, Function1 function3, boolean z) {
        csz.A0f(function2);
        this.A00 = feedbackSuggestionPreviewState;
        this.A03 = function1;
        this.A02 = function2;
        this.A01 = function3;
        this.A04 = r1;
        this.A06 = z;
        this.A05 = num;
    }

    public static final C3288Lqe A03(65P r2, 7HS r3, String str, String str2) {
        1Rt r1;
        1Rt r0;
        Integer numA0N = AbstractC5346Mmq.A0N(r2, MGY.A2d, null);
        if (str2 != null) {
            r0 = 1Rt.A02;
            r1 = 20Y.A0S(r0, str2);
        } else {
            r1 = 1Rt.A02;
            r0 = r1;
        }
        return new C3288Lqe(r1.A00(2Jv.A07(r0, str)), r3, numA0N);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    public 1Jx render(2Gk r22) throws 0Up {
        int iIntValue;
        int iIntValue2;
        Object obj;
        csz.A0q(r22, 0);
        int iA06 = AbstractC5346Mmq.A06(r22, this.A06 ? AbstractC5015MfO.A0A : AbstractC5015MfO.A09, null);
        int iA07 = AbstractC5346Mmq.A06(r22, AbstractC5015MfO.A0B, null);
        20X r10 = 1Rt.A02;
        1Rt r16 = 2QL.A0Q(2H1.A0m(r10, 1S9.A06(AbstractC5015MfO.A00), 1S9.A06(AbstractC5015MfO.A01)), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        1Rt r7 = this.A04;
        ArrayList arrayListA0z = 001.A0z();
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        if (feedbackSuggestionPreviewState != null) {
            Integer num = feedbackSuggestionPreviewState.A01;
            int iIntValue3 = num.intValue();
            if (iIntValue3 == 0) {
                String str = feedbackSuggestionPreviewState.A02;
                if (str != null) {
                    C2648LgK c2648LgK = new C2648LgK();
                    c2648LgK.A00 = str;
                    obj = c2648LgK;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(obj);
                }
            } else {
                if (iIntValue3 != 1 && iIntValue3 != 2) {
                    throw 18k.A1A();
                }
                FeedbackMedia feedbackMedia = feedbackSuggestionPreviewState.A00;
                if (feedbackMedia != null) {
                    C2727Lhb c2727Lhb = new C2727Lhb();
                    c2727Lhb.A00 = feedbackMedia;
                    c2727Lhb.A01 = num;
                    obj = c2727Lhb;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(obj);
                }
            }
        }
        1Rt r11 = Fv6.A0P(Fv6.A0X(20Y.A02(AbstractC5015MfO.A00(r22, Integer.valueOf(iA07), 16.0f, iA06, 1), r10), AbstractC5015MfO.A03), AbstractC5015MfO.A02);
        ArrayList arrayListA0z2 = 001.A0z();
        if ((feedbackSuggestionPreviewState != null ? feedbackSuggestionPreviewState.A01 : null) == 0Rv.A01) {
            arrayListA0z2.add(new C3355Lrj(A03(r22, 7HS.A17, 2ZT.A0I(r22, 2132029338), null), null, r16, 2ZT.A0I(r22, 2132029737), C6562NMk.A04(this, 63)));
        } else {
            if ((feedbackSuggestionPreviewState != null ? feedbackSuggestionPreviewState.A01 : null) == 0Rv.A0C) {
                arrayListA0z2.add(new C3355Lrj(A03(r22, 7HS.A17, 2ZT.A0I(r22, 2132029338), null), null, r16, 2ZT.A0I(r22, 2132029737), C6562NMk.A04(this, 63)));
            }
        }
        Integer num2 = this.A05;
        arrayListA0z2.add(new C3355Lrj(A03(r22, 7HS.A1Q, 2ZT.A0I(r22, 2132029341), null), null, r16, 2ZT.A0I(r22, (num2 == null || !((iIntValue2 = num2.intValue()) == 9 || iIntValue2 == 10)) ? 2132029355 : 2132029964), C6562NMk.A04(this, 64)));
        arrayListA0z2.add(new C3355Lrj(A03(r22, 7HS.A1P, 2ZT.A0I(r22, 2132029340), null), A03(r22, 7HS.A0y, 2ZT.A0I(r22, 2132029337), "feedback_right_chevron_button"), r16, 2ZT.A0I(r22, (num2 == null || !((iIntValue = num2.intValue()) == 9 || iIntValue == 10)) ? 2132029182 : 2132029960), C6562NMk.A04(this, 65)));
        arrayListA0z.add(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
