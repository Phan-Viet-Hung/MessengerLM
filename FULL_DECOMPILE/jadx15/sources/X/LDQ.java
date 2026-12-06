package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDQ extends ViewModel {
    public Application A00;
    public C5040Mfr A01;
    public FeedbackRepository A02;
    public FeedbackSuggestionPreviewState A03;
    public MJ9 A04;
    public Yoq A05;
    public Yoq A06;
    public Fuk A07;
    public Fuk A08;
    public boolean A09;

    private final void A00(MCP mcp, String str, String str2, String str3) {
        1G9.A07(new FZY(mcp, this, str3, str2, str, (5Bx) null, 5), 4KQ.A00);
    }

    public static final void A01(LDQ ldq, String str, String str2, String str3) {
        csz.A0n(str);
        csz.A0o(str2);
        C5040Mfr c5040Mfr = ldq.A01;
        MJ9 mj9 = c5040Mfr.A02;
        c5040Mfr.A01.EDQ(C5040Mfr.A00(c5040Mfr.A04), C5040Mfr.A01(mj9), c5040Mfr.A05);
        ldq.A00(MCP.GOOD_CHIP, str, str2, str3);
        Yoq yoq = ldq.A06;
        while (!yoq.AYl(yoq.getValue(), C6202N6g.A00)) {
        }
        while (!yoq.AYl(yoq.getValue(), C6196N6a.A00)) {
        }
    }

    public final C5341Mml A02() {
        C5161Mi0 c5161Mi0;
        String string = this.A00.getString(2132029977);
        if (this.A03 == null) {
            7HS r15 = 7HS.A0v;
            C6612NOj c6612NOjA03 = C6612NOj.A03(this, 86);
            c5161Mi0 = new C5161Mi0(r15, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6612NOjA03, 2132029976);
        } else {
            c5161Mi0 = null;
        }
        MGV mgv = MGV.A0E;
        long jA06 = 2J6.A06();
        QJa qJa = QJa.A00;
        return new C5341Mml(null, null, null, null, MEJ.Default, null, c5161Mi0, M9I.A00, null, MGY.A2d, null, mgv, string, null, null, qJa, null, null, null, jA06, false, false, false, true, true, false, false, false, true, false);
    }

    public final C5341Mml A03() {
        String string = this.A00.getString(2132029984);
        7HS r15 = 7HS.A0v;
        C6612NOj c6612NOjA03 = C6612NOj.A03(this, 87);
        C5161Mi0 c5161Mi0 = new C5161Mi0(r15, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6612NOjA03, 2132029983);
        MGV mgv = MGV.A0E;
        long jA06 = 2J6.A06();
        QJa qJa = QJa.A00;
        return new C5341Mml(null, null, null, null, MEJ.Default, null, c5161Mi0, M9I.A00, null, MGY.A2d, null, mgv, string, null, null, qJa, null, null, null, jA06, false, false, false, true, true, false, false, false, true, false);
    }

    public final void A04() {
        Yoq yoq = this.A05;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = ((C4761MbD) yoq.getValue()).A00;
        C4761MbD c4761MbD = new C4761MbD();
        c4761MbD.A00 = feedbackSuggestionPreviewState;
        c4761MbD.A01 = "WriteWithAIBadReasonBottomSheet";
        AbstractC1602L6v.A1P(yoq, c4761MbD);
        this.A06.Fpa(C6200N6e.A00);
    }

    public final void A05(MCP mcp, String str, String str2, String str3) {
        csz.A0o(str);
        csz.A0f(str2);
        C5040Mfr c5040Mfr = this.A01;
        InterfaceC6738NTg interfaceC6738NTg = c5040Mfr.A01;
        N50.A01(C5040Mfr.A00(c5040Mfr.A04), C5040Mfr.A01(c5040Mfr.A02), (N50) interfaceC6738NTg, "feedback_submitted", c5040Mfr.A05, "thumbs_down", 4NS.A0N());
        A00(mcp, str, str2, str3);
        Yoq yoq = this.A06;
        while (!yoq.AYl(yoq.getValue(), C6201N6f.A00)) {
        }
        while (!yoq.AYl(yoq.getValue(), C6196N6a.A00)) {
        }
    }

    public final void A06(Integer num, String str, Function0 function0) {
        C5040Mfr c5040Mfr = this.A01;
        c5040Mfr.A01.EBy(C5040Mfr.A00(c5040Mfr.A04), C5040Mfr.A01(c5040Mfr.A02), c5040Mfr.A05);
        if (this.A09) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Yoq yoq = this.A05;
        C4761MbD c4761MbD = (C4761MbD) yoq.getValue();
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = new FeedbackSuggestionPreviewState(null, num, str);
        String str2 = c4761MbD.A01;
        csz.A0o(str2);
        C4761MbD c4761MbD2 = new C4761MbD();
        c4761MbD2.A00 = feedbackSuggestionPreviewState;
        c4761MbD2.A01 = str2;
        AbstractC1602L6v.A1Q(yoq, null, c4761MbD2);
        this.A06.Fpa(C6199N6d.A00);
    }

    public final void A07(String str, String str2) {
        csz.A0n(str);
        csz.A0o(str2);
        C5040Mfr c5040Mfr = this.A01;
        c5040Mfr.A01.ECy(C5040Mfr.A00(c5040Mfr.A04), C5040Mfr.A01(c5040Mfr.A02), c5040Mfr.A05);
        A00(MCP.BAD_CHIP, str, str2, null);
    }

    public final boolean A08(String str) {
        this.A06.Fpa(("WriteWithAIFeedbackBottomSheet".equals(str) || ("WriteWithAIBadReasonBottomSheet".equals(str) && this.A09)) ? C6196N6a.A00 : C6198N6c.A00);
        return true;
    }
}
