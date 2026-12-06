package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.companion.silverstone.gallery.aieditor.common.GenAIWearableMediaInfo;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.imagine.unifiedintent.UnifiedIntentParams;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Message;
import com.meta.metaai.messaging.contextualtask.model.Task;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import java.util.ArrayList;
import libraries.access.src.main.base.common.FXDeviceItem;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5408Mns implements Parcelable.Creator {
    public final int $t;

    public C5408Mns(int i) {
        this.$t = i;
    }

    public static C5408Mns A00(int i) {
        return new C5408Mns(i);
    }

    /* JADX WARN: Code duplicated, block: B:281:0x09df A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        SwitcherCategorizedNotifMap switcherCategorizedNotifMap;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        ArrayList arrayListA10;
        Integer num5;
        Integer num6;
        switch (this.$t) {
            case 0:
                csz.A0n(parcel);
                parcel.readInt();
                switcherCategorizedNotifMap = EditSuggestionResponse.Loading.A00;
                synchronized (0BR.A00) {
                }
                return switcherCategorizedNotifMap;
            case TonePalette.NEUTRAL /* 1 */:
                String strA0p = ANR.A0p(parcel);
                csz.A0n(strA0p);
                switcherCategorizedNotifMap = new EditSuggestionResponse.Success();
                switcherCategorizedNotifMap.A00 = strA0p;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String strA0p2 = ANR.A0p(parcel);
                switcherCategorizedNotifMap = new ImagineError.Cancelled();
                switcherCategorizedNotifMap.A00 = strA0p2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 3:
                csz.A0n(parcel);
                Throwable th = (Throwable) parcel.readSerializable();
                switcherCategorizedNotifMap = new ImagineError.GraphQLFailure();
                switcherCategorizedNotifMap.A00 = th;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 4:
                String strA0p3 = ANR.A0p(parcel);
                boolean zA1O = 18n.A1O(parcel);
                switcherCategorizedNotifMap = new ImagineError.IgnoreMEmu();
                switcherCategorizedNotifMap.A00 = strA0p3;
                switcherCategorizedNotifMap.A01 = zA1O;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 5:
                String strA0p4 = ANR.A0p(parcel);
                switcherCategorizedNotifMap = new ImagineError.InvalidResponse();
                switcherCategorizedNotifMap.A00 = strA0p4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 6:
                switcherCategorizedNotifMap = new ImagineError.NoMEmuProfile(ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 7:
                switcherCategorizedNotifMap = new ImagineError.QuotaExhausted(ANR.A0p(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 8:
                switcherCategorizedNotifMap = new ImagineError.Unknown(ANR.A0p(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 9:
                String strA0p5 = ANR.A0p(parcel);
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                MCF mcfValueOf = MCF.valueOf(parcel.readString());
                02y serializable = parcel.readSerializable();
                MGL mglValueOf = MGL.valueOf(parcel.readString());
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                PromptSummaryData promptSummaryData = (PromptSummaryData) 18m.A0C(parcel, ImagineGeneratedMedia.class);
                SuggestionsPromptMetadata suggestionsPromptMetadata = parcel.readInt() == 0 ? null : (SuggestionsPromptMetadata) SuggestionsPromptMetadata.CREATOR.createFromParcel(parcel);
                boolean z = parcel.readInt() != 0;
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                Boolean boolValueOf = parcel.readInt() != 0 ? Boolean.valueOf(18n.A1O(parcel)) : null;
                int i = parcel.readInt();
                ArrayList arrayListA11 = 001.A10(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayListA11.add(18m.A0C(parcel, ImagineGeneratedMedia.class));
                }
                switcherCategorizedNotifMap = new ImagineGeneratedMedia(mcfValueOf, mglValueOf, promptSummaryData, (MediaEditE2eeParams) 18m.A0C(parcel, ImagineGeneratedMedia.class), suggestionsPromptMetadata, boolValueOf, strA0p5, string, string2, string3, string4, string5, string6, string7, string8, string9, parcel.readString(), parcel.readString(), parcel.readString(), arrayListA11, serializable, z, AbstractC1602L6v.A1X(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 10:
                String strA0p6 = ANR.A0p(parcel);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                MC4 mc4ValueOf = MC4.valueOf(parcel.readString());
                MCF mcfValueOf2 = parcel.readInt() == 0 ? null : MCF.valueOf(parcel.readString());
                boolean zA1O2 = 18n.A1O(parcel);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                CreatorAttribution creatorAttribution = parcel.readInt() == 0 ? null : (CreatorAttribution) CreatorAttribution.CREATOR.createFromParcel(parcel);
                SuggestionsPromptMetadata suggestionsPromptMetadata2 = parcel.readInt() != 0 ? (SuggestionsPromptMetadata) SuggestionsPromptMetadata.CREATOR.createFromParcel(parcel) : null;
                boolean zA1W = AbstractC1602L6v.A1W(parcel);
                String string14 = parcel.readString();
                EnumC4205MFx enumC4205MFxValueOf = EnumC4205MFx.valueOf(parcel.readString());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                18m.A1B(strA0p6, string10, mc4ValueOf);
                Dhi.A1A(string14, enumC4205MFxValueOf);
                switcherCategorizedNotifMap = new ImagineSuggestion();
                switcherCategorizedNotifMap.A09 = strA0p6;
                switcherCategorizedNotifMap.A05 = string10;
                switcherCategorizedNotifMap.A08 = string11;
                switcherCategorizedNotifMap.A03 = mc4ValueOf;
                switcherCategorizedNotifMap.A01 = mcfValueOf2;
                switcherCategorizedNotifMap.A0E = zA1O2;
                switcherCategorizedNotifMap.A0B = string12;
                switcherCategorizedNotifMap.A0C = string13;
                switcherCategorizedNotifMap.A02 = creatorAttribution;
                switcherCategorizedNotifMap.A04 = suggestionsPromptMetadata2;
                switcherCategorizedNotifMap.A0D = zA1W;
                switcherCategorizedNotifMap.A07 = string14;
                switcherCategorizedNotifMap.A00 = enumC4205MFxValueOf;
                switcherCategorizedNotifMap.A0A = string15;
                switcherCategorizedNotifMap.A06 = string16;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 11:
                String strA0p7 = ANR.A0p(parcel);
                String string17 = parcel.readString();
                int iA09 = 0;
                boolean zA0n = 002.A0n(parcel.readInt());
                int i3 = parcel.readInt();
                ArrayList arrayListA12 = 001.A10(i3);
                int iA010 = 0;
                while (iA010 != i3) {
                    iA010 = AbstractC1602L6v.A09(parcel, ImagineSuggestion.CREATOR, arrayListA12, iA010);
                }
                int i4 = parcel.readInt();
                ArrayList arrayListA13 = 001.A10(i4);
                while (iA09 != i4) {
                    iA09 = AbstractC1602L6v.A09(parcel, ImagineSuggestion.CREATOR, arrayListA13, iA09);
                }
                switcherCategorizedNotifMap = new SpotlightItem();
                switcherCategorizedNotifMap.A01 = strA0p7;
                switcherCategorizedNotifMap.A00 = string17;
                switcherCategorizedNotifMap.A04 = zA0n;
                switcherCategorizedNotifMap.A02 = arrayListA12;
                switcherCategorizedNotifMap.A03 = arrayListA13;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 12:
                String strA0p8 = ANR.A0p(parcel);
                Long lA0k = AbstractC1603L6w.A0k(parcel);
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                boolean zA1O3 = 18n.A1O(parcel);
                String string21 = parcel.readString();
                switcherCategorizedNotifMap = new SuggestionsPromptMetadata();
                switcherCategorizedNotifMap.A04 = strA0p8;
                switcherCategorizedNotifMap.A00 = lA0k;
                switcherCategorizedNotifMap.A02 = string18;
                switcherCategorizedNotifMap.A05 = string19;
                switcherCategorizedNotifMap.A01 = string20;
                switcherCategorizedNotifMap.A06 = zA1O3;
                switcherCategorizedNotifMap.A03 = string21;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 13:
                csz.A0n(parcel);
                ImagineSource imagineSource = (ImagineSource) 18m.A0C(parcel, UnifiedIntentParams.class);
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                EditCanvasMediaParams editCanvasMediaParams = (EditCanvasMediaParams) 18m.A0C(parcel, UnifiedIntentParams.class);
                boolean zA1O4 = 18n.A1O(parcel);
                String string24 = parcel.readString();
                String string25 = parcel.readString();
                String string26 = parcel.readString();
                MC5 mc5ValueOf = parcel.readInt() == 0 ? null : MC5.valueOf(parcel.readString());
                MEJ mejValueOf = MEJ.valueOf(parcel.readString());
                Integer numA0m = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                String string27 = parcel.readString();
                String string28 = parcel.readString();
                String string29 = parcel.readString();
                18n.A1B(imagineSource, string22, string23, editCanvasMediaParams);
                csz.A0m(mejValueOf);
                switcherCategorizedNotifMap = new UnifiedIntentParams();
                switcherCategorizedNotifMap.A02 = imagineSource;
                switcherCategorizedNotifMap.A0C = string22;
                switcherCategorizedNotifMap.A05 = string23;
                switcherCategorizedNotifMap.A01 = editCanvasMediaParams;
                switcherCategorizedNotifMap.A0D = zA1O4;
                switcherCategorizedNotifMap.A0A = string24;
                switcherCategorizedNotifMap.A09 = string25;
                switcherCategorizedNotifMap.A08 = string26;
                switcherCategorizedNotifMap.A03 = mc5ValueOf;
                switcherCategorizedNotifMap.A00 = mejValueOf;
                switcherCategorizedNotifMap.A04 = numA0m;
                switcherCategorizedNotifMap.A0B = string27;
                switcherCategorizedNotifMap.A07 = string28;
                switcherCategorizedNotifMap.A06 = string29;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 14:
                String strA0p9 = ANR.A0p(parcel);
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                if (string32.equals("Complete")) {
                    num6 = 0Rv.A00;
                } else if (string32.equals("Failed")) {
                    num6 = 0Rv.A01;
                } else if (string32.equals("FailedIntegrity")) {
                    num6 = 0Rv.A0C;
                } else if (string32.equals("Pending")) {
                    num6 = 0Rv.A0N;
                } else if (string32.equals("Running")) {
                    num6 = 0Rv.A0Y;
                } else if (string32.equals("AwaitingEnqueue")) {
                    num6 = 0Rv.A0j;
                } else if (string32.equals("FailedRateLimit")) {
                    num6 = 0Rv.A0u;
                } else {
                    if (!string32.equals("Unknown")) {
                        throw 001.A0O(string32);
                    }
                    num6 = 0Rv.A15;
                }
                switcherCategorizedNotifMap = new ImagineVideoGeneration(parcel.readInt() == 0 ? null : (ImagineVideoPromptPiece) ImagineVideoPromptPiece.CREATOR.createFromParcel(parcel), num6, strA0p9, string30, string31, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong());
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 15:
                csz.A0n(parcel);
                ImagineSource imagineSource2 = (ImagineSource) 18m.A0C(parcel, ImagineVideoParams.class);
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                String string35 = parcel.readString();
                String string36 = parcel.readString();
                ImagineVideoParams.StartingAsset startingAsset = (ImagineVideoParams.StartingAsset) 18m.A0C(parcel, ImagineVideoParams.class);
                String string37 = parcel.readString();
                String string38 = parcel.readString();
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                String string43 = parcel.readString();
                String string44 = parcel.readString();
                boolean zA1O5 = 18n.A1O(parcel);
                MEJ mejValueOf2 = MEJ.valueOf(parcel.readString());
                boolean zA1O6 = 18n.A1O(parcel);
                String string45 = parcel.readString();
                Integer numA0m2 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m3 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                boolean zA1O7 = 18n.A1O(parcel);
                boolean zA1O8 = 18n.A1O(parcel);
                boolean zA1O9 = 18n.A1O(parcel);
                boolean zA1O10 = 18n.A1O(parcel);
                int i5 = parcel.readInt();
                ArrayList arrayListA14 = 001.A10(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayListA14.add(18m.A0C(parcel, ImagineVideoParams.class));
                }
                switcherCategorizedNotifMap = new ImagineVideoParams((GenAIWearableMediaInfo) 18m.A0C(parcel, ImagineVideoParams.class), mejValueOf2, imagineSource2, startingAsset, numA0m2, numA0m3, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, string44, string45, parcel.readString(), arrayListA14, zA1O5, zA1O6, zA1O7, zA1O8, zA1O9, zA1O10, 18n.A1O(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 16:
                csz.A0n(parcel);
                Uri uri = (Uri) 18m.A0C(parcel, ImagineVideoParams.StartingAsset.UserImage.class);
                csz.A0n(uri);
                switcherCategorizedNotifMap = new ImagineVideoParams.StartingAsset.UserImage();
                switcherCategorizedNotifMap.A00 = uri;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 17:
                csz.A0n(parcel);
                Uri uri2 = (Uri) 18m.A0C(parcel, ImagineVideoParams.StartingAsset.UserVideo.class);
                csz.A0n(uri2);
                switcherCategorizedNotifMap = new ImagineVideoParams.StartingAsset.UserVideo();
                switcherCategorizedNotifMap.A00 = uri2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 18:
                String strA0p10 = ANR.A0p(parcel);
                csz.A0n(strA0p10);
                switcherCategorizedNotifMap = new ImagineVideoParams.StartingAsset.VideoGenEnt();
                switcherCategorizedNotifMap.A00 = strA0p10;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 19:
                String strA0p11 = ANR.A0p(parcel);
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                String string48 = parcel.readString();
                String string49 = parcel.readString();
                String string50 = parcel.readString();
                boolean z2 = parcel.readInt() != 0;
                boolean zA1X = AbstractC1602L6v.A1X(parcel);
                18n.A1B(strA0p11, string46, string47, string48);
                switcherCategorizedNotifMap = new ImagineVideoPromptPiece();
                switcherCategorizedNotifMap.A02 = strA0p11;
                switcherCategorizedNotifMap.A01 = string46;
                switcherCategorizedNotifMap.A04 = string47;
                switcherCategorizedNotifMap.A00 = string48;
                switcherCategorizedNotifMap.A03 = string49;
                switcherCategorizedNotifMap.A05 = string50;
                switcherCategorizedNotifMap.A07 = z2;
                switcherCategorizedNotifMap.A06 = zA1X;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 20:
                String strA0p12 = ANR.A0p(parcel);
                if (strA0p12.equals("V2V")) {
                    num5 = 0Rv.A00;
                } else if (strA0p12.equals("I2V_NO_AUDIO")) {
                    num5 = 0Rv.A01;
                } else if (strA0p12.equals("I2V_WITH_AUDIO")) {
                    num5 = 0Rv.A0C;
                } else if (strA0p12.equals("REMOVE_AUDIO")) {
                    num5 = 0Rv.A0N;
                } else if (strA0p12.equals("ADD_AUDIO")) {
                    num5 = 0Rv.A0Y;
                } else if (strA0p12.equals("REPLACE_AUDIO")) {
                    num5 = 0Rv.A0j;
                } else if (strA0p12.equals("EXTEND_VIDEO")) {
                    num5 = 0Rv.A0u;
                } else if (strA0p12.equals("I2V_WITH_VOICE_OVER")) {
                    num5 = 0Rv.A15;
                } else if (strA0p12.equals("I2V_WITH_LIP_SYNC")) {
                    num5 = 0Rv.A1G;
                } else if (strA0p12.equals("ADD_VOICE_OVER")) {
                    num5 = 0Rv.A1P;
                } else if (strA0p12.equals("ADD_LIP_SYNC")) {
                    num5 = 0Rv.A02;
                } else if (strA0p12.equals("ADD_TEXT_OVERLAY")) {
                    num5 = 0Rv.A03;
                } else {
                    if (!strA0p12.equals("HIGHLIGHT")) {
                        throw 001.A0O(strA0p12);
                    }
                    num5 = 0Rv.A04;
                }
                String string51 = parcel.readString();
                String string52 = parcel.readString();
                String string53 = parcel.readString();
                boolean z3 = parcel.readInt() != 0;
                String string54 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string55 = parcel.readString();
                String string56 = parcel.readString();
                String string57 = parcel.readString();
                boolean zA1X2 = AbstractC1602L6v.A1X(parcel);
                String string58 = parcel.readString();
                String string59 = parcel.readString();
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                String string60 = parcel.readString();
                Integer numA0m4 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m5 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                String string61 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                String string62 = parcel.readString();
                String string63 = parcel.readString();
                boolean zA1X3 = AbstractC1602L6v.A1X(parcel);
                GenAIWearableMediaInfo genAIWearableMediaInfo = (GenAIWearableMediaInfo) 18m.A0C(parcel, ImagineVideoResponse.OptimisticGenerate.class);
                String string64 = parcel.readString();
                csz.A0o(string51);
                csz.A0g(string53);
                ANS.A1H(arrayListCreateStringArrayList, string55, string56);
                csz.A0e(string58);
                switcherCategorizedNotifMap = new ImagineVideoResponse.OptimisticGenerate();
                switcherCategorizedNotifMap.A05 = num5;
                switcherCategorizedNotifMap.A0A = string51;
                switcherCategorizedNotifMap.A07 = string52;
                switcherCategorizedNotifMap.A0B = string53;
                switcherCategorizedNotifMap.A0N = z3;
                switcherCategorizedNotifMap.A0E = string54;
                switcherCategorizedNotifMap.A0K = arrayListCreateStringArrayList;
                switcherCategorizedNotifMap.A0F = string55;
                switcherCategorizedNotifMap.A06 = string56;
                switcherCategorizedNotifMap.A0H = string57;
                switcherCategorizedNotifMap.A0M = zA1X2;
                switcherCategorizedNotifMap.A0C = string58;
                switcherCategorizedNotifMap.A0D = string59;
                switcherCategorizedNotifMap.A01 = i7;
                switcherCategorizedNotifMap.A00 = i8;
                switcherCategorizedNotifMap.A0G = string60;
                switcherCategorizedNotifMap.A04 = numA0m4;
                switcherCategorizedNotifMap.A03 = numA0m5;
                switcherCategorizedNotifMap.A0I = string61;
                switcherCategorizedNotifMap.A0L = arrayListCreateStringArrayList2;
                switcherCategorizedNotifMap.A08 = string62;
                switcherCategorizedNotifMap.A0J = string63;
                switcherCategorizedNotifMap.A0O = zA1X3;
                switcherCategorizedNotifMap.A02 = genAIWearableMediaInfo;
                switcherCategorizedNotifMap.A09 = string64;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 21:
                String strA0p13 = ANR.A0p(parcel);
                String string65 = parcel.readString();
                csz.A0n(strA0p13);
                csz.A0o(string65);
                switcherCategorizedNotifMap = new ImagineVideoResponse.SelectPromptPieceResult();
                switcherCategorizedNotifMap.A01 = strA0p13;
                switcherCategorizedNotifMap.A00 = string65;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 22:
                csz.A0n(parcel);
                ImagineVideoParams.StartingAsset startingAsset2 = (ImagineVideoParams.StartingAsset) 18m.A0C(parcel, ImagineVideoResponse.StartingAsset.class);
                csz.A0n(startingAsset2);
                switcherCategorizedNotifMap = new ImagineVideoResponse.StartingAsset();
                switcherCategorizedNotifMap.A00 = startingAsset2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 23:
                csz.A0n(parcel);
                ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) ImagineVideoGeneration.CREATOR.createFromParcel(parcel);
                csz.A0n(imagineVideoGeneration);
                switcherCategorizedNotifMap = new ImagineVideoResponse.Success();
                switcherCategorizedNotifMap.A00 = imagineVideoGeneration;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 24:
                csz.A0n(parcel);
                Task task = (Task) 18m.A0C(parcel, ContextualTaskParams.class);
                long j = parcel.readLong();
                int iA011 = 0;
                boolean zA0n2 = 002.A0n(parcel.readInt());
                long j2 = parcel.readLong();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                ArrayList arrayListA15 = 001.A10(i10);
                while (iA011 != i10) {
                    iA011 = AbstractC1602L6v.A09(parcel, Message.CREATOR, arrayListA15, iA011);
                }
                String string66 = parcel.readString();
                csz.A0n(task);
                switcherCategorizedNotifMap = new ContextualTaskParams();
                switcherCategorizedNotifMap.A03 = task;
                switcherCategorizedNotifMap.A01 = j;
                switcherCategorizedNotifMap.A07 = zA0n2;
                switcherCategorizedNotifMap.A02 = j2;
                switcherCategorizedNotifMap.A00 = i9;
                switcherCategorizedNotifMap.A06 = arrayListA15;
                switcherCategorizedNotifMap.A05 = string66;
                switcherCategorizedNotifMap.A04 = 0Rv.A0j;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 25:
                String strA0p14 = ANR.A0p(parcel);
                String string67 = parcel.readString();
                long j3 = parcel.readLong();
                csz.A0n(strA0p14);
                csz.A0o(string67);
                switcherCategorizedNotifMap = new Message();
                switcherCategorizedNotifMap.A02 = strA0p14;
                switcherCategorizedNotifMap.A01 = string67;
                switcherCategorizedNotifMap.A00 = j3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 26:
                csz.A0n(parcel);
                parcel.readInt();
                switcherCategorizedNotifMap = Task.AnalyzeMessages.A00;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 27:
                String strA0p15 = ANR.A0p(parcel);
                csz.A0n(strA0p15);
                switcherCategorizedNotifMap = new Task.MetaAI();
                switcherCategorizedNotifMap.A00 = "Meta AI";
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap.A00 = strA0p15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 28:
                String strA0p16 = ANR.A0p(parcel);
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                int i11 = parcel.readInt();
                ArrayList arrayListA16 = 001.A10(i11);
                int iA012 = 0;
                while (iA012 != i11) {
                    iA012 = AbstractC1602L6v.A09(parcel, MetaAiPsiMessageModel.CREATOR, arrayListA16, iA012);
                }
                csz.A0n(strA0p16);
                csz.A0o(arrayListCreateStringArrayList3);
                switcherCategorizedNotifMap = new MetaAIPsiConversationModel();
                switcherCategorizedNotifMap.A00 = strA0p16;
                switcherCategorizedNotifMap.A01 = arrayListCreateStringArrayList3;
                switcherCategorizedNotifMap.A02 = arrayListA16;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 29:
                csz.A0n(parcel);
                ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
                String string68 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayListA10 = null;
                } else {
                    int i12 = parcel.readInt();
                    arrayListA10 = 001.A10(i12);
                    int iA013 = 0;
                    while (iA013 != i12) {
                        iA013 = AbstractC1602L6v.A09(parcel, MetaAIPsiConversationModel.CREATOR, arrayListA10, iA013);
                    }
                }
                switcherCategorizedNotifMap = new MetaAIPsiQueryModel(string68, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, arrayListA10);
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 30:
                String strA0p17 = ANR.A0p(parcel);
                String string69 = parcel.readString();
                String string70 = parcel.readString();
                String string71 = parcel.readString();
                18n.A1B(strA0p17, string69, string70, string71);
                switcherCategorizedNotifMap = new MetaAiPsiMessageModel();
                switcherCategorizedNotifMap.A01 = strA0p17;
                switcherCategorizedNotifMap.A02 = string69;
                switcherCategorizedNotifMap.A00 = string70;
                switcherCategorizedNotifMap.A03 = string71;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 31:
                String strA0p18 = ANR.A0p(parcel);
                String string72 = parcel.readString();
                String string73 = parcel.readString();
                String string74 = parcel.readString();
                if (parcel.readInt() == 0) {
                    num4 = null;
                } else {
                    String string75 = parcel.readString();
                    if (string75.equals("PORTRAIT")) {
                        num4 = 0Rv.A00;
                    } else {
                        if (!string75.equals("SQUARE")) {
                            throw 001.A0O(string75);
                        }
                        num4 = 0Rv.A01;
                    }
                }
                csz.A0n(strA0p18);
                csz.A0o(string72);
                switcherCategorizedNotifMap = new FeedbackMedia();
                switcherCategorizedNotifMap.A02 = strA0p18;
                switcherCategorizedNotifMap.A01 = string72;
                switcherCategorizedNotifMap.A03 = string73;
                switcherCategorizedNotifMap.A04 = string74;
                switcherCategorizedNotifMap.A00 = num4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 32:
                String strA0p19 = ANR.A0p(parcel);
                if (strA0p19.equals("TEXT")) {
                    num3 = 0Rv.A00;
                } else if (strA0p19.equals("IMAGE")) {
                    num3 = 0Rv.A01;
                } else {
                    if (!strA0p19.equals("VIDEO")) {
                        throw 001.A0O(strA0p19);
                    }
                    num3 = 0Rv.A0C;
                }
                switcherCategorizedNotifMap = new FeedbackSuggestionPreviewState(parcel.readInt() == 0 ? null : (FeedbackMedia) FeedbackMedia.CREATOR.createFromParcel(parcel), num3, parcel.readString());
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 33:
                switcherCategorizedNotifMap = AbstractC1603L6w.A0h(MCP.valueOf(parcel.readString()), AbstractC1600L6t.A07(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 34:
                csz.A0n(parcel);
                Bundle bundle = parcel.readBundle(C4988Mex.A00.getClass().getClassLoader());
                if (bundle == null) {
                    throw 001.A0Q("No Bundle found for FoaUserSession contained in the given Parcel.");
                }
                FbUserSession fbUserSessionA00 = JuX.A00(bundle);
                if (fbUserSessionA00 == null) {
                    throw 001.A0Q("No FoaUserSession found in the Bundle of given Parcel.");
                }
                String string76 = parcel.readString();
                if (string76.equals("REASON")) {
                    num2 = 0Rv.A00;
                } else {
                    if (!string76.equals("FEEDBACK")) {
                        throw 001.A0O(string76);
                    }
                    num2 = 0Rv.A01;
                }
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) 18m.A0C(parcel, FeedbackFragmentArgs.class);
                int i13 = parcel.readInt();
                ArrayList arrayListA17 = 001.A10(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayListA17.add(18m.A0C(parcel, FeedbackFragmentArgs.class));
                }
                switcherCategorizedNotifMap = new FeedbackFragmentArgs(fbUserSessionA00, feedbackSuggestionPreviewState, num2, parcel.readInt() == 0 ? null : 4HW.A0m(parcel), arrayListA17);
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 35:
                switcherCategorizedNotifMap = new MetaAILoggingParams(EnumC4229MHe.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString()), parcel.readInt() != 0 ? 4HW.A0m(parcel) : null, ANR.A0p(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 36:
                csz.A0n(parcel);
                MetaAINuxUiConfig metaAINuxUiConfig = (MetaAINuxUiConfig) MetaAINuxUiConfig.CREATOR.createFromParcel(parcel);
                boolean z4 = parcel.readInt() != 0;
                boolean zA1X4 = AbstractC1602L6v.A1X(parcel);
                EnumC4132MDb enumC4132MDbValueOf = EnumC4132MDb.valueOf(parcel.readString());
                String string77 = parcel.readString();
                String string78 = parcel.readString();
                MetaAILoggingParams metaAILoggingParams = (MetaAILoggingParams) 18m.A0C(parcel, MetaAINuxArgs.class);
                String string79 = parcel.readString();
                if (string79.equals("NONE")) {
                    num = 0Rv.A00;
                } else if (string79.equals("ICON")) {
                    num = 0Rv.A01;
                } else if (string79.equals("IMAGE")) {
                    num = 0Rv.A0C;
                } else if (string79.equals("VIDEO")) {
                    num = 0Rv.A0N;
                } else {
                    if (!string79.equals("TEXT_ONLY")) {
                        throw 001.A0O(string79);
                    }
                    num = 0Rv.A0Y;
                }
                switcherCategorizedNotifMap = new MetaAINuxArgs(metaAILoggingParams, enumC4132MDbValueOf, metaAINuxUiConfig, num, string77, string78, parcel.readString(), z4, zA1X4, 18n.A1O(parcel), AbstractC1603L6w.A1a(parcel), AbstractC1603L6w.A1a(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 37:
                switcherCategorizedNotifMap = new MetaAINuxUiConfig(parcel.readString(), AbstractC1600L6t.A07(parcel) != 0, AbstractC1602L6v.A1X(parcel), AbstractC1603L6w.A1a(parcel), AbstractC1603L6w.A1a(parcel));
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 38:
                String strA0p20 = ANR.A0p(parcel);
                String string80 = parcel.readString();
                String string81 = parcel.readString();
                long j4 = parcel.readLong();
                switcherCategorizedNotifMap = new FXDeviceItem(j4 != -1 ? Long.valueOf(j4) : null, string81, strA0p20 != null ? 9Bc.valueOf(strA0p20) : null, string80 != null ? R58.valueOf(string80) : null);
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            case 39:
                switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap(AbstractC1600L6t.A07(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (0BR.A00) {
                    return switcherCategorizedNotifMap;
                }
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.$t) {
            case 0:
                return new EditSuggestionResponse.Loading[i];
            case TonePalette.NEUTRAL /* 1 */:
                return new EditSuggestionResponse.Success[i];
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new ImagineError.Cancelled[i];
            case 3:
                return new ImagineError.GraphQLFailure[i];
            case 4:
                return new ImagineError.IgnoreMEmu[i];
            case 5:
                return new ImagineError.InvalidResponse[i];
            case 6:
                return new ImagineError.NoMEmuProfile[i];
            case 7:
                return new ImagineError.QuotaExhausted[i];
            case 8:
                return new ImagineError.Unknown[i];
            case 9:
                return new ImagineGeneratedMedia[i];
            case 10:
                return new ImagineSuggestion[i];
            case 11:
                return new SpotlightItem[i];
            case 12:
                return new SuggestionsPromptMetadata[i];
            case 13:
                return new UnifiedIntentParams[i];
            case 14:
                return new ImagineVideoGeneration[i];
            case 15:
                return new ImagineVideoParams[i];
            case 16:
                return new ImagineVideoParams.StartingAsset.UserImage[i];
            case 17:
                return new ImagineVideoParams.StartingAsset.UserVideo[i];
            case 18:
                return new ImagineVideoParams.StartingAsset.VideoGenEnt[i];
            case 19:
                return new ImagineVideoPromptPiece[i];
            case 20:
                return new ImagineVideoResponse.OptimisticGenerate[i];
            case 21:
                return new ImagineVideoResponse.SelectPromptPieceResult[i];
            case 22:
                return new ImagineVideoResponse.StartingAsset[i];
            case 23:
                return new ImagineVideoResponse.Success[i];
            case 24:
                return new ContextualTaskParams[i];
            case 25:
                return new Message[i];
            case 26:
                return new Task.AnalyzeMessages[i];
            case 27:
                return new Task.MetaAI[i];
            case 28:
                return new MetaAIPsiConversationModel[i];
            case 29:
                return new MetaAIPsiQueryModel[i];
            case 30:
                return new MetaAiPsiMessageModel[i];
            case 31:
                return new FeedbackMedia[i];
            case 32:
                return new FeedbackSuggestionPreviewState[i];
            case 33:
                return new FeedbackBadOption[i];
            case 34:
                return new FeedbackFragmentArgs[i];
            case 35:
                return new MetaAILoggingParams[i];
            case 36:
                return new MetaAINuxArgs[i];
            case 37:
                return new MetaAINuxUiConfig[i];
            case 38:
                return new FXDeviceItem[i];
            case 39:
                return new SwitcherCategorizedNotifMap[i];
            default:
                return new Object[0];
        }
    }
}
