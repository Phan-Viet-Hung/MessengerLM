package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.KQb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0074KQb implements InterfaceC0697KoA {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C0074KQb(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0697KoA
    public void EZs() {
        09m r1;
        AdditionalActionsPage additionalActionsPage;
        switch (this.$t) {
            case 0:
                r1 = (09m) this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A00;
                FRXPage fRXPageA03 = FeedbackReportFragment.A03(feedbackReportFragment);
                if (fRXPageA03 == null || (additionalActionsPage = fRXPageA03.A01) == null) {
                    return;
                }
                K5c k5c = feedbackReportFragment.A0F;
                if (k5c == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (feedbackReportFragment.A00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                FeedbackReportFragment.A0A(k5c.A05(additionalActionsPage, feedbackReportFragment.A0R), feedbackReportFragment);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                JzU jzU = (JzU) this.A00;
                if (HqB.A1b(jzU.A03)) {
                    JzU.A00(jzU).A1s(false);
                    return;
                }
                return;
            case 3:
                ((KOW) this.A00).A09.A00();
                return;
            case 4:
                C0049KPc c0049KPc = (C0049KPc) this.A00;
                I0d i0d = c0049KPc.A01;
                I0d.A01(i0d);
                i0d.A03 = new Jrh();
                c0049KPc.A02.A02();
                return;
            default:
                r1 = (09m) this.A00;
                if (!r1.isAdded()) {
                    return;
                }
                break;
        }
        r1.A1O();
    }
}
