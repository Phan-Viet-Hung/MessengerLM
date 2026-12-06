package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1750LDe extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public FeedbackBadResultParams A02;
    public Function0 A03;
    public Function0 A04;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        FeedbackBadResultParams feedbackBadResultParams = this.A02;
        Function0 function0 = this.A04;
        Function0 function1 = this.A03;
        18n.A1B(application, interfaceC6707NSb, feedbackBadResultParams, function0);
        csz.A0h(function1);
        LCf lCf = new LCf(application);
        lCf.A00 = application;
        lCf.A01 = interfaceC6707NSb;
        lCf.A02 = feedbackBadResultParams;
        lCf.A09 = function0;
        lCf.A08 = function1;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(interfaceC6707NSb);
        FeedbackRepository feedbackRepository = new FeedbackRepository();
        feedbackRepository.A00 = interfaceC6707NSb;
        feedbackRepository.A01 = metaAIFeedbackNetworkService;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lCf.A04 = feedbackRepository;
        ImagineSource imagineSource = feedbackBadResultParams.A01;
        C3987M7k c3987M7k = new C3987M7k();
        c3987M7k.A00 = imagineSource;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lCf.A06 = c3987M7k;
        ImagineGeneratedMedia imagineGeneratedMedia = feedbackBadResultParams.A02;
        lCf.A03 = imagineGeneratedMedia;
        lCf.A05 = MTS.A00(imagineGeneratedMedia, feedbackBadResultParams.A00);
        lCf.A07 = N6Q.A00();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lCf;
    }
}
