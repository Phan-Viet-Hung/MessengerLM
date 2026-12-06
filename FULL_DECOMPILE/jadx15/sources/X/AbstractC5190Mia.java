package X;

import android.content.Context;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5190Mia {
    public static final C5127MhR A00(ImageAspectRatio imageAspectRatio, ImagineSuggestion imagineSuggestion) {
        02y r27;
        String str;
        csz.A0q(imagineSuggestion, 0);
        Integer num = 0Rv.A01;
        String str2 = imagineSuggestion.A08;
        PromptSummaryData promptSummaryData = null;
        if (str2 == null) {
            return null;
        }
        String str3 = imagineSuggestion.A09;
        String str4 = imagineSuggestion.A0C;
        String str5 = imagineSuggestion.A0B;
        MCF mcf = MCF.IMAGE;
        int iOrdinal = imageAspectRatio.ordinal();
        if (iOrdinal == 1) {
            r27 = ImagineNetworkService.A0E;
        } else if (iOrdinal == 0) {
            r27 = ImagineNetworkService.A0D;
        } else {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            r27 = ImagineNetworkService.A0C;
        }
        MGL mgl = imagineSuggestion.A03 == MC4.MEMU ? MGL.MEMU : MGL.IMAGINE;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        if (suggestionsPromptMetadata != null && (str = suggestionsPromptMetadata.A05) != null) {
            PromptSummaryData promptSummaryData2 = new PromptSummaryData();
            promptSummaryData2.A00 = num;
            promptSummaryData2.A03 = str;
            promptSummaryData2.A01 = null;
            promptSummaryData2.A02 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            promptSummaryData = promptSummaryData2;
        }
        return new C5127MhR(null, new ImagineGeneratedMedia(mcf, mgl, promptSummaryData, null, suggestionsPromptMetadata, null, str2, "", str3, null, str4, str5, null, null, null, null, null, imagineSuggestion.A0A, null, 001.A0z(), r27, imagineSuggestion.A0E, false), num, str3);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public static final String A01(Context context, ImagineCreateParams imagineCreateParams) {
        boolean z;
        csz.A0n(context);
        csz.A0o(imagineCreateParams);
        if (imagineCreateParams.A0Y) {
            z = imagineCreateParams.A06 == ImagineFeature.STICKER_CREATION;
        }
        String str = imagineCreateParams.A0N;
        if (str == null || QJX.A19(str)) {
            return context.getString(z ? 2132029595 : 2132029397);
        }
        return str;
    }

    public static final boolean A02(InterfaceC6707NSb interfaceC6707NSb, ImagineCreateParams imagineCreateParams) {
        boolean zA1Q = 18m.A1Q(interfaceC6707NSb, imagineCreateParams);
        if (imagineCreateParams.A0X && C5340Mmk.A07(interfaceC6707NSb)) {
            return zA1Q;
        }
        return false;
    }
}
