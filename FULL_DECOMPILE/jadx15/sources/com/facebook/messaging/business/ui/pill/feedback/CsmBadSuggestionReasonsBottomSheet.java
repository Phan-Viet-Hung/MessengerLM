package com.facebook.messaging.business.ui.pill.feedback;

import X.02y;
import X.0Rv;
import X.1PS;
import X.1i4;
import X.39B;
import X.4NS;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.Fv4;
import X.GCG;
import X.HKY;
import X.HL4;
import X.Hlz;
import X.Kn5;
import X.MCP;
import com.facebook.mig.bottomsheet.MigActionMenuDialogFragment;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CsmBadSuggestionReasonsBottomSheet extends MigActionMenuDialogFragment {
    public static final Map A03 = 4NS.A0M(new 02y[]{02y.A00(2132021982, "NOT_RELEVANT"), 02y.A00(2132021981, "NOT_ACCURATE"), 02y.A00(2132021984, "TOO_REPETITIVE"), 02y.A00(2132021980, "HARMFUL_OR_OFFENSIVE"), 02y.A00(2132021983, "SOMETHING_ELSE")});
    public Function0 A00;
    public Function1 A01;
    public boolean A02;

    public Hlz A1q(1PS r4) {
        return new HL4(this, Fv4.A0m(this, 2132021977), Fv4.A0m(this, 2132021976));
    }

    public void A1v() {
        Function0 function0;
        if (this.A02 || (function0 = this.A00) == null) {
            return;
        }
        function0.invoke();
    }

    public List A25() {
        List<FeedbackBadOption> listA0l = AbstractC1604L6x.A0l(AbstractC1603L6w.A0h(MCP.BAD_NOT_RELEVANT_CHIP, 2132021982), AbstractC1603L6w.A0h(MCP.BAD_NOT_ACCURATE_CHIP, 2132021981), AbstractC1603L6w.A0h(MCP.BAD_TOO_REPETITIVE_CHIP, 2132021984), AbstractC1603L6w.A0h(MCP.BAD_HARMFUL_OR_OFFENSIVE_CHIP, 2132021980), 2132021983);
        ArrayList arrayListA02 = 39B.A02(listA0l);
        for (FeedbackBadOption feedbackBadOption : listA0l) {
            arrayListA02.add(new GCG((1i4) null, (Kn5) null, new HKY(feedbackBadOption, this, 1), Fv4.A0m(this, feedbackBadOption.A00), (CharSequence) null, 0Rv.A01, false));
        }
        return arrayListA02;
    }
}
