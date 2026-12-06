package X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lth, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3477Lth extends 1NX {
    public final FeedbackSuggestionPreviewState A00;
    public final Function0 A01;
    public final fum A02;
    public final 1Rt A03;
    public final 1QN A04;
    public final MGY A05;
    public final Integer A06;
    public final List A07;
    public final Function0 A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C3477Lth(1Rt r2, 1QN r3, FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, MGY mgy, Integer num, List list, Function0 function0, Function0 function1, Function1 function2, fum fumVar, boolean z, boolean z2) {
        csz.A0n(list);
        csz.A0f(fumVar);
        this.A07 = list;
        this.A00 = feedbackSuggestionPreviewState;
        this.A02 = fumVar;
        this.A08 = function0;
        this.A01 = function1;
        this.A05 = mgy;
        this.A03 = r2;
        this.A0A = z;
        this.A06 = num;
        this.A0B = true;
        this.A0D = z2;
        this.A04 = r3;
        this.A0C = true;
        this.A09 = function2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r33) throws 0Up {
        Object obj;
        csz.A0q(r33, 0);
        int iA06 = AbstractC5346Mmq.A06(r33, this.A0A ? AbstractC5015MfO.A0A : AbstractC5015MfO.A09, null);
        MGY mgy = this.A05;
        if (mgy == null) {
            mgy = AbstractC5015MfO.A0B;
        }
        int iA07 = AbstractC5346Mmq.A06(r33, mgy, null);
        20X r7 = 1Rt.A02;
        long j = AbstractC5015MfO.A01;
        long j2 = AbstractC5015MfO.A00;
        1Rt r4 = Fv8.A0W(r7, j2, j);
        Float fA0d = 7Bs.A0d();
        1Rt r17 = 2QL.A0Q(r4, (1S9) null, (Float) null, fA0d, (Float) null);
        2QL.A0Q(Fv8.A0W(r7, j2, AbstractC5015MfO.A07), (1S9) null, (Float) null, fA0d, (Float) null);
        r33.A09(18318795, 0);
        try {
            2Vw.A00(r33, C6562NMk.A04(this, 58), new Object[]{Unit.INSTANCE});
            r33.A07();
            1Rt r22 = this.A03.A00(20Y.A0T(r7, C6607NOe.A02(46)));
            ArrayList arrayListA0z = 001.A0z();
            if (this.A0C) {
                Integer num = this.A06;
                Function0 function0 = this.A08;
                boolean z = this.A0D;
                1QN r0 = this.A04;
                csz.A0g(r0);
                C3323LrD c3323LrD = new C3323LrD();
                c3323LrD.A01 = num;
                c3323LrD.A02 = function0;
                c3323LrD.A03 = z;
                c3323LrD.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3323LrD);
            }
            FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
            if (feedbackSuggestionPreviewState != null) {
                Integer num2 = feedbackSuggestionPreviewState.A01;
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    String str = feedbackSuggestionPreviewState.A02;
                    if (str != null) {
                        C2648LgK c2648LgK = new C2648LgK();
                        c2648LgK.A00 = str;
                        obj = c2648LgK;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(obj);
                    }
                } else {
                    if (iIntValue != 1 && iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    FeedbackMedia feedbackMedia = feedbackSuggestionPreviewState.A00;
                    if (feedbackMedia != null) {
                        C2727Lhb c2727Lhb = new C2727Lhb();
                        c2727Lhb.A00 = feedbackMedia;
                        c2727Lhb.A01 = num2;
                        obj = c2727Lhb;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(obj);
                    }
                }
            }
            boolean z2 = this.A0B;
            1Rt r12 = Fv6.A0P(Fv6.A0X(20Y.A02(AbstractC5015MfO.A00(r33, z2 ? Integer.valueOf(iA07) : null, 16.0f, iA06, z2 ? 1 : 0), r7), AbstractC5015MfO.A03), AbstractC5015MfO.A02);
            ArrayList arrayListA0z2 = 001.A0z();
            for (FeedbackBadOption feedbackBadOption : this.A07) {
                arrayListA0z2.add(new C3355Lrj(null, null, r17, 2ZT.A0I(r33, feedbackBadOption.A00), C6568NMq.A01(feedbackBadOption, this, 51)));
            }
            arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
