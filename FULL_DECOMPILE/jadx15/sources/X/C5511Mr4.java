package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5511Mr4 implements ViewModelProvider.Factory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public FeedbackSuggestionPreviewState A02;
    public MJ9 A03;
    public MetaAILoggingParams A04;
    public Integer A05;
    public String A06;
    public boolean A07;

    public ViewModel create(Class cls) {
        boolean z = this.A07;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(interfaceC6707NSb);
        FeedbackRepository feedbackRepository = new FeedbackRepository();
        feedbackRepository.A00 = interfaceC6707NSb;
        feedbackRepository.A01 = metaAIFeedbackNetworkService;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Application application = this.A00;
        MJ9 mj9 = this.A03;
        String str = this.A06;
        Integer num = this.A05;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        N50 n50A00 = AbstractC4531MTi.A00(interfaceC6707NSb, metaAILoggingParams);
        HqC.A1V(mj9, num, metaAILoggingParams);
        C5040Mfr c5040Mfr = new C5040Mfr();
        c5040Mfr.A00 = interfaceC6707NSb;
        c5040Mfr.A02 = mj9;
        c5040Mfr.A05 = str;
        c5040Mfr.A04 = num;
        c5040Mfr.A03 = metaAILoggingParams;
        c5040Mfr.A01 = n50A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A02;
        csz.A0f(application);
        LDQ ldq = new LDQ();
        ldq.A09 = z;
        ldq.A02 = feedbackRepository;
        ldq.A00 = application;
        ldq.A01 = c5040Mfr;
        ldq.A03 = feedbackSuggestionPreviewState;
        ldq.A04 = mj9;
        C4761MbD c4761MbD = new C4761MbD();
        c4761MbD.A00 = feedbackSuggestionPreviewState;
        c4761MbD.A01 = "WriteWithAIFeedbackBottomSheet";
        3Bf r0 = Dhh.A0y(c4761MbD);
        ldq.A05 = r0;
        ldq.A07 = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(C6197N6b.A00);
        ldq.A06 = r1;
        ldq.A08 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldq;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
