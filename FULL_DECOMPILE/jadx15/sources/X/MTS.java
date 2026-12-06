package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTS {
    public static final FeedbackSuggestionPreviewState A00(ImagineGeneratedMedia imagineGeneratedMedia, float f) {
        csz.A0n(imagineGeneratedMedia);
        Integer num = imagineGeneratedMedia.A00 == MCF.VIDEO ? 0Rv.A0C : 0Rv.A01;
        String str = imagineGeneratedMedia.A0G;
        String str2 = imagineGeneratedMedia.A08;
        String str3 = imagineGeneratedMedia.A0C;
        String str4 = imagineGeneratedMedia.A0D;
        Integer num2 = f < 1.0f ? 0Rv.A00 : 0Rv.A01;
        csz.A0n(str);
        csz.A0o(str2);
        FeedbackMedia feedbackMedia = new FeedbackMedia();
        feedbackMedia.A02 = str;
        feedbackMedia.A01 = str2;
        feedbackMedia.A03 = str3;
        feedbackMedia.A04 = str4;
        feedbackMedia.A00 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new FeedbackSuggestionPreviewState(feedbackMedia, num, null);
    }
}
