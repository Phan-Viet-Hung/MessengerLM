package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM4 extends Vuw implements Function0 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $downloadMedia;
    public final /* synthetic */ 6VJ $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ CharSequence $headerSubtitleText = null;
    public final /* synthetic */ ImageAspectRatio $imageAspectRatio;
    public final /* synthetic */ ImagineSource $imageSource;
    public final /* synthetic */ boolean $isE2EE;
    public final /* synthetic */ boolean $isEditWithAI;
    public final /* synthetic */ MediaEditParams $mediaEditParams;
    public final /* synthetic */ int $numberOfImagesToGenerate;
    public final /* synthetic */ Function1 $onSuccessCallback;
    public final /* synthetic */ PopoverParams $popoverParams;
    public final /* synthetic */ PromptParams $promptParams;
    public final /* synthetic */ boolean $shouldOverrideSaveAction;
    public final /* synthetic */ String $surfaceSessionId;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ 5xj this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM4(Context context, 0YG r4, FbUserSession fbUserSession, 5xj r6, ThreadKey threadKey, 6VJ r8, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, String str, Function1 function1, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$entryPoint = r8;
        this.this$0 = r6;
        this.$isE2EE = z;
        this.$isEditWithAI = z2;
        this.$shouldOverrideSaveAction = z3;
        this.$promptParams = promptParams;
        this.$threadKey = threadKey;
        this.$imageSource = imagineSource;
        this.$imageAspectRatio = imageAspectRatio;
        this.$surfaceSessionId = str;
        this.$popoverParams = popoverParams;
        this.$numberOfImagesToGenerate = i;
        this.$mediaEditParams = mediaEditParams;
        this.$fragmentManager = r4;
        this.$downloadMedia = z4;
        this.$onSuccessCallback = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x020a  */
    /* JADX WARN: Code duplicated, block: B:68:0x020d  */
    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        int i;
        5k2 r4;
        long j;
        boolean zA1Y;
        boolean zA1Y2;
        5k2 r5;
        long j2;
        ImagineFeature imagineFeature;
        boolean zA1Y3;
        5k2 r6;
        long j3;
        EnumC4100MBu enumC4100MBu;
        int iOrdinal;
        CharSequence charSequence;
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        switch (this.$entryPoint.ordinal()) {
            case 0:
                5xj.A01(this.this$0);
                i = 0;
                r4 = 18l.A0N(this.$fbUserSession, 0);
                j = 36316856190840075L;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                5xj.A01(this.this$0);
                i = 0;
                r4 = 18l.A0N(this.$fbUserSession, 0);
                j = 36316856190905612L;
                break;
            case 14:
                5xj.A01(this.this$0);
                i = 0;
                r4 = 18k.A0X(this.$fbUserSession, 0);
                j = 72340499239606592L;
                break;
            default:
                throw 18k.A1A();
        }
        boolean zA1Y4 = 18k.A1Y(r4, j);
        switch (this.$entryPoint.ordinal()) {
            case 0:
                5xj.A01(this.this$0);
                switch (this.$entryPoint.ordinal()) {
                    case 0:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856193592602L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                } else {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if ((iOrdinal == 10 && iOrdinal != 14 && iOrdinal != 11 && iOrdinal != 12) || (promptParams = this.$promptParams) == null) {
                                }
                                PromptParams promptParams = new PromptParams(promptParams.A01, promptParams.A00, promptParams.A03, promptParams.A02, i, promptParams.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey = this.$threadKey;
                                4So r12 = threadKey != null ? 4Sn.A00(threadKey) : null;
                                ImagineSource imagineSource = this.$imageSource;
                                ImageAspectRatio imageAspectRatio = this.$imageAspectRatio;
                                String str = this.$surfaceSessionId;
                                boolean z = this.$isE2EE;
                                PopoverParams popoverParams = this.$popoverParams;
                                int i2 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams = this.$mediaEditParams;
                                String strA0f = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f, str, null, null, null, null, null, null, null, null, null);
                                Integer num = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio, enumC4100MBu, imagineFeature, imagineSource, mediaEditParams, popoverParams, promptParams, metaAILoggingParams, null, charSequence, num, num, null, null, str, strA0f, null, null, null, null, i2, zA1Y4, zA1Y, zA1Y2, i, i, z, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                PromptParams promptParams2 = iOrdinal == 10 ? new PromptParams(null, null, i, i, true, true) : new PromptParams(null, null, i, i, true, true);
                                PromptParams promptParams3 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey2 = this.$threadKey;
                                if (threadKey2 != null) {
                                }
                                ImagineSource imagineSource2 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio2 = this.$imageAspectRatio;
                                String str2 = this.$surfaceSessionId;
                                boolean z2 = this.$isE2EE;
                                PopoverParams popoverParams2 = this.$popoverParams;
                                int i3 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams2 = this.$mediaEditParams;
                                String strA0f2 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f2, str2, null, null, null, null, null, null, null, null, null);
                                Integer num2 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio2, enumC4100MBu, imagineFeature, imagineSource2, mediaEditParams2, popoverParams2, promptParams3, metaAILoggingParams2, null, charSequence, num2, num2, null, null, str2, strA0f2, null, null, null, null, i3, zA1Y4, zA1Y, zA1Y2, i, i, z2, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams4 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey3 = this.$threadKey;
                                if (threadKey3 != null) {
                                }
                                ImagineSource imagineSource3 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio3 = this.$imageAspectRatio;
                                String str3 = this.$surfaceSessionId;
                                boolean z3 = this.$isE2EE;
                                PopoverParams popoverParams3 = this.$popoverParams;
                                int i4 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams3 = this.$mediaEditParams;
                                String strA0f3 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams3 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f3, str3, null, null, null, null, null, null, null, null, null);
                                Integer num3 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio3, enumC4100MBu, imagineFeature, imagineSource3, mediaEditParams3, popoverParams3, promptParams4, metaAILoggingParams3, null, charSequence, num3, num3, null, null, str3, strA0f3, null, null, null, null, i4, zA1Y4, zA1Y, zA1Y2, i, i, z3, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 19:
                    case 21:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856191298831L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams5 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey4 = this.$threadKey;
                                if (threadKey4 != null) {
                                }
                                ImagineSource imagineSource4 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio4 = this.$imageAspectRatio;
                                String str4 = this.$surfaceSessionId;
                                boolean z4 = this.$isE2EE;
                                PopoverParams popoverParams4 = this.$popoverParams;
                                int i5 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams4 = this.$mediaEditParams;
                                String strA0f4 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams4 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f4, str4, null, null, null, null, null, null, null, null, null);
                                Integer num4 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio4, enumC4100MBu, imagineFeature, imagineSource4, mediaEditParams4, popoverParams4, promptParams5, metaAILoggingParams4, null, charSequence, num4, num4, null, null, str4, strA0f4, null, null, null, null, i5, zA1Y4, zA1Y, zA1Y2, i, i, z4, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams6 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey5 = this.$threadKey;
                                if (threadKey5 != null) {
                                }
                                ImagineSource imagineSource5 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio5 = this.$imageAspectRatio;
                                String str5 = this.$surfaceSessionId;
                                boolean z5 = this.$isE2EE;
                                PopoverParams popoverParams5 = this.$popoverParams;
                                int i6 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams5 = this.$mediaEditParams;
                                String strA0f5 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams5 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f5, str5, null, null, null, null, null, null, null, null, null);
                                Integer num5 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio5, enumC4100MBu, imagineFeature, imagineSource5, mediaEditParams5, popoverParams5, promptParams6, metaAILoggingParams5, null, charSequence, num5, num5, null, null, str5, strA0f5, null, null, null, null, i6, zA1Y4, zA1Y, zA1Y2, i, i, z5, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams7 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey6 = this.$threadKey;
                                if (threadKey6 != null) {
                                }
                                ImagineSource imagineSource6 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio6 = this.$imageAspectRatio;
                                String str6 = this.$surfaceSessionId;
                                boolean z6 = this.$isE2EE;
                                PopoverParams popoverParams6 = this.$popoverParams;
                                int i7 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams6 = this.$mediaEditParams;
                                String strA0f6 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams6 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f6, str6, null, null, null, null, null, null, null, null, null);
                                Integer num6 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio6, enumC4100MBu, imagineFeature, imagineSource6, mediaEditParams6, popoverParams6, promptParams7, metaAILoggingParams6, null, charSequence, num6, num6, null, null, str6, strA0f6, null, null, null, null, i7, zA1Y4, zA1Y, zA1Y2, i, i, z6, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case 5:
                    case 9:
                    case 13:
                    case 14:
                    case 18:
                    case 20:
                        zA1Y2 = false;
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams8 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey7 = this.$threadKey;
                                if (threadKey7 != null) {
                                }
                                ImagineSource imagineSource7 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio7 = this.$imageAspectRatio;
                                String str7 = this.$surfaceSessionId;
                                boolean z7 = this.$isE2EE;
                                PopoverParams popoverParams7 = this.$popoverParams;
                                int i8 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams7 = this.$mediaEditParams;
                                String strA0f7 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams7 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f7, str7, null, null, null, null, null, null, null, null, null);
                                Integer num7 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio7, enumC4100MBu, imagineFeature, imagineSource7, mediaEditParams7, popoverParams7, promptParams8, metaAILoggingParams7, null, charSequence, num7, num7, null, null, str7, strA0f7, null, null, null, null, i8, zA1Y4, zA1Y, zA1Y2, i, i, z7, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams9 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey8 = this.$threadKey;
                                if (threadKey8 != null) {
                                }
                                ImagineSource imagineSource8 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio8 = this.$imageAspectRatio;
                                String str8 = this.$surfaceSessionId;
                                boolean z8 = this.$isE2EE;
                                PopoverParams popoverParams8 = this.$popoverParams;
                                int i9 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams8 = this.$mediaEditParams;
                                String strA0f8 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams8 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f8, str8, null, null, null, null, null, null, null, null, null);
                                Integer num8 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio8, enumC4100MBu, imagineFeature, imagineSource8, mediaEditParams8, popoverParams8, promptParams9, metaAILoggingParams8, null, charSequence, num8, num8, null, null, str8, strA0f8, null, null, null, null, i9, zA1Y4, zA1Y, zA1Y2, i, i, z8, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams10 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey9 = this.$threadKey;
                                if (threadKey9 != null) {
                                }
                                ImagineSource imagineSource9 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio9 = this.$imageAspectRatio;
                                String str9 = this.$surfaceSessionId;
                                boolean z9 = this.$isE2EE;
                                PopoverParams popoverParams9 = this.$popoverParams;
                                int i10 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams9 = this.$mediaEditParams;
                                String strA0f9 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams9 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f9, str9, null, null, null, null, null, null, null, null, null);
                                Integer num9 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio9, enumC4100MBu, imagineFeature, imagineSource9, mediaEditParams9, popoverParams9, promptParams10, metaAILoggingParams9, null, charSequence, num9, num9, null, null, str9, strA0f9, null, null, null, null, i10, zA1Y4, zA1Y, zA1Y2, i, i, z9, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    default:
                        throw 18k.A1A();
                }
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 6:
            case 8:
            case 10:
            case 11:
            case 12:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                boolean z10 = this.$isE2EE;
                5xj.A01(this.this$0);
                zA1Y = z10 ? 18k.A1Y(18l.A0N(this.$fbUserSession, i), 36316856194641187L) : true;
                switch (this.$entryPoint.ordinal()) {
                    case 0:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856193592602L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams11 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey10 = this.$threadKey;
                                if (threadKey10 != null) {
                                }
                                ImagineSource imagineSource10 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio10 = this.$imageAspectRatio;
                                String str10 = this.$surfaceSessionId;
                                boolean z11 = this.$isE2EE;
                                PopoverParams popoverParams10 = this.$popoverParams;
                                int i11 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams10 = this.$mediaEditParams;
                                String strA0f10 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams10 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f10, str10, null, null, null, null, null, null, null, null, null);
                                Integer num10 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio10, enumC4100MBu, imagineFeature, imagineSource10, mediaEditParams10, popoverParams10, promptParams11, metaAILoggingParams10, null, charSequence, num10, num10, null, null, str10, strA0f10, null, null, null, null, i11, zA1Y4, zA1Y, zA1Y2, i, i, z11, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams12 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey11 = this.$threadKey;
                                if (threadKey11 != null) {
                                }
                                ImagineSource imagineSource11 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio11 = this.$imageAspectRatio;
                                String str11 = this.$surfaceSessionId;
                                boolean z12 = this.$isE2EE;
                                PopoverParams popoverParams11 = this.$popoverParams;
                                int i12 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams11 = this.$mediaEditParams;
                                String strA0f11 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams11 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f11, str11, null, null, null, null, null, null, null, null, null);
                                Integer num11 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio11, enumC4100MBu, imagineFeature, imagineSource11, mediaEditParams11, popoverParams11, promptParams12, metaAILoggingParams11, null, charSequence, num11, num11, null, null, str11, strA0f11, null, null, null, null, i12, zA1Y4, zA1Y, zA1Y2, i, i, z12, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams13 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey12 = this.$threadKey;
                                if (threadKey12 != null) {
                                }
                                ImagineSource imagineSource12 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio12 = this.$imageAspectRatio;
                                String str12 = this.$surfaceSessionId;
                                boolean z13 = this.$isE2EE;
                                PopoverParams popoverParams12 = this.$popoverParams;
                                int i13 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams12 = this.$mediaEditParams;
                                String strA0f12 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams12 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f12, str12, null, null, null, null, null, null, null, null, null);
                                Integer num12 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio12, enumC4100MBu, imagineFeature, imagineSource12, mediaEditParams12, popoverParams12, promptParams13, metaAILoggingParams12, null, charSequence, num12, num12, null, null, str12, strA0f12, null, null, null, null, i13, zA1Y4, zA1Y, zA1Y2, i, i, z13, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 19:
                    case 21:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856191298831L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams14 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey13 = this.$threadKey;
                                if (threadKey13 != null) {
                                }
                                ImagineSource imagineSource13 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio13 = this.$imageAspectRatio;
                                String str13 = this.$surfaceSessionId;
                                boolean z14 = this.$isE2EE;
                                PopoverParams popoverParams13 = this.$popoverParams;
                                int i14 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams13 = this.$mediaEditParams;
                                String strA0f13 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams13 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f13, str13, null, null, null, null, null, null, null, null, null);
                                Integer num13 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio13, enumC4100MBu, imagineFeature, imagineSource13, mediaEditParams13, popoverParams13, promptParams14, metaAILoggingParams13, null, charSequence, num13, num13, null, null, str13, strA0f13, null, null, null, null, i14, zA1Y4, zA1Y, zA1Y2, i, i, z14, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams15 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey14 = this.$threadKey;
                                if (threadKey14 != null) {
                                }
                                ImagineSource imagineSource14 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio14 = this.$imageAspectRatio;
                                String str14 = this.$surfaceSessionId;
                                boolean z15 = this.$isE2EE;
                                PopoverParams popoverParams14 = this.$popoverParams;
                                int i15 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams14 = this.$mediaEditParams;
                                String strA0f14 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams14 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f14, str14, null, null, null, null, null, null, null, null, null);
                                Integer num14 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio14, enumC4100MBu, imagineFeature, imagineSource14, mediaEditParams14, popoverParams14, promptParams15, metaAILoggingParams14, null, charSequence, num14, num14, null, null, str14, strA0f14, null, null, null, null, i15, zA1Y4, zA1Y, zA1Y2, i, i, z15, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams16 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey15 = this.$threadKey;
                                if (threadKey15 != null) {
                                }
                                ImagineSource imagineSource15 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio15 = this.$imageAspectRatio;
                                String str15 = this.$surfaceSessionId;
                                boolean z16 = this.$isE2EE;
                                PopoverParams popoverParams15 = this.$popoverParams;
                                int i16 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams15 = this.$mediaEditParams;
                                String strA0f15 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams15 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f15, str15, null, null, null, null, null, null, null, null, null);
                                Integer num15 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio15, enumC4100MBu, imagineFeature, imagineSource15, mediaEditParams15, popoverParams15, promptParams16, metaAILoggingParams15, null, charSequence, num15, num15, null, null, str15, strA0f15, null, null, null, null, i16, zA1Y4, zA1Y, zA1Y2, i, i, z16, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case 5:
                    case 9:
                    case 13:
                    case 14:
                    case 18:
                    case 20:
                        zA1Y2 = false;
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams17 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey16 = this.$threadKey;
                                if (threadKey16 != null) {
                                }
                                ImagineSource imagineSource16 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio16 = this.$imageAspectRatio;
                                String str16 = this.$surfaceSessionId;
                                boolean z17 = this.$isE2EE;
                                PopoverParams popoverParams16 = this.$popoverParams;
                                int i17 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams16 = this.$mediaEditParams;
                                String strA0f16 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams16 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f16, str16, null, null, null, null, null, null, null, null, null);
                                Integer num16 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio16, enumC4100MBu, imagineFeature, imagineSource16, mediaEditParams16, popoverParams16, promptParams17, metaAILoggingParams16, null, charSequence, num16, num16, null, null, str16, strA0f16, null, null, null, null, i17, zA1Y4, zA1Y, zA1Y2, i, i, z17, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams18 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey17 = this.$threadKey;
                                if (threadKey17 != null) {
                                }
                                ImagineSource imagineSource17 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio17 = this.$imageAspectRatio;
                                String str17 = this.$surfaceSessionId;
                                boolean z18 = this.$isE2EE;
                                PopoverParams popoverParams17 = this.$popoverParams;
                                int i18 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams17 = this.$mediaEditParams;
                                String strA0f17 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams17 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f17, str17, null, null, null, null, null, null, null, null, null);
                                Integer num17 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio17, enumC4100MBu, imagineFeature, imagineSource17, mediaEditParams17, popoverParams17, promptParams18, metaAILoggingParams17, null, charSequence, num17, num17, null, null, str17, strA0f17, null, null, null, null, i18, zA1Y4, zA1Y, zA1Y2, i, i, z18, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams19 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey18 = this.$threadKey;
                                if (threadKey18 != null) {
                                }
                                ImagineSource imagineSource18 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio18 = this.$imageAspectRatio;
                                String str18 = this.$surfaceSessionId;
                                boolean z19 = this.$isE2EE;
                                PopoverParams popoverParams18 = this.$popoverParams;
                                int i19 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams18 = this.$mediaEditParams;
                                String strA0f18 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams18 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f18, str18, null, null, null, null, null, null, null, null, null);
                                Integer num18 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio18, enumC4100MBu, imagineFeature, imagineSource18, mediaEditParams18, popoverParams18, promptParams19, metaAILoggingParams18, null, charSequence, num18, num18, null, null, str18, strA0f18, null, null, null, null, i19, zA1Y4, zA1Y, zA1Y2, i, i, z19, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    default:
                        throw 18k.A1A();
                }
            case 5:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
                zA1Y = false;
                switch (this.$entryPoint.ordinal()) {
                    case 0:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856193592602L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams110 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey19 = this.$threadKey;
                                if (threadKey19 != null) {
                                }
                                ImagineSource imagineSource19 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio19 = this.$imageAspectRatio;
                                String str19 = this.$surfaceSessionId;
                                boolean z110 = this.$isE2EE;
                                PopoverParams popoverParams19 = this.$popoverParams;
                                int i110 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams19 = this.$mediaEditParams;
                                String strA0f19 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams19 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f19, str19, null, null, null, null, null, null, null, null, null);
                                Integer num19 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio19, enumC4100MBu, imagineFeature, imagineSource19, mediaEditParams19, popoverParams19, promptParams110, metaAILoggingParams19, null, charSequence, num19, num19, null, null, str19, strA0f19, null, null, null, null, i110, zA1Y4, zA1Y, zA1Y2, i, i, z110, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams111 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey110 = this.$threadKey;
                                if (threadKey110 != null) {
                                }
                                ImagineSource imagineSource110 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio110 = this.$imageAspectRatio;
                                String str110 = this.$surfaceSessionId;
                                boolean z111 = this.$isE2EE;
                                PopoverParams popoverParams110 = this.$popoverParams;
                                int i111 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams110 = this.$mediaEditParams;
                                String strA0f110 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams110 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f110, str110, null, null, null, null, null, null, null, null, null);
                                Integer num110 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio110, enumC4100MBu, imagineFeature, imagineSource110, mediaEditParams110, popoverParams110, promptParams111, metaAILoggingParams110, null, charSequence, num110, num110, null, null, str110, strA0f110, null, null, null, null, i111, zA1Y4, zA1Y, zA1Y2, i, i, z111, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams112 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey111 = this.$threadKey;
                                if (threadKey111 != null) {
                                }
                                ImagineSource imagineSource111 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio111 = this.$imageAspectRatio;
                                String str111 = this.$surfaceSessionId;
                                boolean z112 = this.$isE2EE;
                                PopoverParams popoverParams111 = this.$popoverParams;
                                int i112 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams111 = this.$mediaEditParams;
                                String strA0f111 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams111 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f111, str111, null, null, null, null, null, null, null, null, null);
                                Integer num111 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio111, enumC4100MBu, imagineFeature, imagineSource111, mediaEditParams111, popoverParams111, promptParams112, metaAILoggingParams111, null, charSequence, num111, num111, null, null, str111, strA0f111, null, null, null, null, i112, zA1Y4, zA1Y, zA1Y2, i, i, z112, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 19:
                    case 21:
                        5xj.A01(this.this$0);
                        r5 = 18l.A0N(this.$fbUserSession, i);
                        j2 = 36316856191298831L;
                        zA1Y2 = 18k.A1Y(r5, j2);
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams113 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey112 = this.$threadKey;
                                if (threadKey112 != null) {
                                }
                                ImagineSource imagineSource112 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio112 = this.$imageAspectRatio;
                                String str112 = this.$surfaceSessionId;
                                boolean z113 = this.$isE2EE;
                                PopoverParams popoverParams112 = this.$popoverParams;
                                int i113 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams112 = this.$mediaEditParams;
                                String strA0f112 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams112 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f112, str112, null, null, null, null, null, null, null, null, null);
                                Integer num112 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio112, enumC4100MBu, imagineFeature, imagineSource112, mediaEditParams112, popoverParams112, promptParams113, metaAILoggingParams112, null, charSequence, num112, num112, null, null, str112, strA0f112, null, null, null, null, i113, zA1Y4, zA1Y, zA1Y2, i, i, z113, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams114 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey113 = this.$threadKey;
                                if (threadKey113 != null) {
                                }
                                ImagineSource imagineSource113 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio113 = this.$imageAspectRatio;
                                String str113 = this.$surfaceSessionId;
                                boolean z114 = this.$isE2EE;
                                PopoverParams popoverParams113 = this.$popoverParams;
                                int i114 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams113 = this.$mediaEditParams;
                                String strA0f113 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams113 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f113, str113, null, null, null, null, null, null, null, null, null);
                                Integer num113 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio113, enumC4100MBu, imagineFeature, imagineSource113, mediaEditParams113, popoverParams113, promptParams114, metaAILoggingParams113, null, charSequence, num113, num113, null, null, str113, strA0f113, null, null, null, null, i114, zA1Y4, zA1Y, zA1Y2, i, i, z114, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams115 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey114 = this.$threadKey;
                                if (threadKey114 != null) {
                                }
                                ImagineSource imagineSource114 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio114 = this.$imageAspectRatio;
                                String str114 = this.$surfaceSessionId;
                                boolean z115 = this.$isE2EE;
                                PopoverParams popoverParams114 = this.$popoverParams;
                                int i115 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams114 = this.$mediaEditParams;
                                String strA0f114 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams114 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f114, str114, null, null, null, null, null, null, null, null, null);
                                Integer num114 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio114, enumC4100MBu, imagineFeature, imagineSource114, mediaEditParams114, popoverParams114, promptParams115, metaAILoggingParams114, null, charSequence, num114, num114, null, null, str114, strA0f114, null, null, null, null, i115, zA1Y4, zA1Y, zA1Y2, i, i, z115, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    case 5:
                    case 9:
                    case 13:
                    case 14:
                    case 18:
                    case 20:
                        zA1Y2 = false;
                        if (this.$isEditWithAI) {
                            imagineFeature = ImagineFeature.EDIT;
                        } else {
                            imagineFeature = ImagineFeature.CREATION;
                        }
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856193658139L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams116 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey115 = this.$threadKey;
                                if (threadKey115 != null) {
                                }
                                ImagineSource imagineSource115 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio115 = this.$imageAspectRatio;
                                String str115 = this.$surfaceSessionId;
                                boolean z116 = this.$isE2EE;
                                PopoverParams popoverParams115 = this.$popoverParams;
                                int i116 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams115 = this.$mediaEditParams;
                                String strA0f115 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams115 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f115, str115, null, null, null, null, null, null, null, null, null);
                                Integer num115 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio115, enumC4100MBu, imagineFeature, imagineSource115, mediaEditParams115, popoverParams115, promptParams116, metaAILoggingParams115, null, charSequence, num115, num115, null, null, str115, strA0f115, null, null, null, null, i116, zA1Y4, zA1Y, zA1Y2, i, i, z116, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                5xj.A01(this.this$0);
                                r6 = 18l.A0N(this.$fbUserSession, i);
                                j3 = 36316856192478487L;
                                zA1Y3 = 18k.A1Y(r6, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams117 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey116 = this.$threadKey;
                                if (threadKey116 != null) {
                                }
                                ImagineSource imagineSource116 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio116 = this.$imageAspectRatio;
                                String str116 = this.$surfaceSessionId;
                                boolean z117 = this.$isE2EE;
                                PopoverParams popoverParams116 = this.$popoverParams;
                                int i117 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams116 = this.$mediaEditParams;
                                String strA0f116 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams116 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f116, str116, null, null, null, null, null, null, null, null, null);
                                Integer num116 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio116, enumC4100MBu, imagineFeature, imagineSource116, mediaEditParams116, popoverParams116, promptParams117, metaAILoggingParams116, null, charSequence, num116, num116, null, null, str116, strA0f116, null, null, null, null, i117, zA1Y4, zA1Y, zA1Y2, i, i, z117, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            case 14:
                                zA1Y3 = true;
                                if (this.$shouldOverrideSaveAction) {
                                    enumC4100MBu = EnumC4100MBu.DONE;
                                } else if (this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            enumC4100MBu = EnumC4100MBu.DONE;
                                            break;
                                        case TonePalette.NEUTRAL /* 1 */:
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                            enumC4100MBu = EnumC4100MBu.SEND;
                                            break;
                                        case 9:
                                        case 13:
                                            enumC4100MBu = EnumC4100MBu.APPLY;
                                            break;
                                        default:
                                            throw 18k.A1A();
                                    }
                                } else {
                                    enumC4100MBu = EnumC4100MBu.SEND;
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams118 = new PromptParams(promptParams2.A01, promptParams2.A00, promptParams2.A03, promptParams2.A02, i, promptParams2.A05);
                                if (iOrdinal == 10) {
                                    charSequence = this.$headerSubtitleText;
                                } else {
                                    charSequence = null;
                                }
                                ThreadKey threadKey117 = this.$threadKey;
                                if (threadKey117 != null) {
                                }
                                ImagineSource imagineSource117 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio117 = this.$imageAspectRatio;
                                String str117 = this.$surfaceSessionId;
                                boolean z118 = this.$isE2EE;
                                PopoverParams popoverParams117 = this.$popoverParams;
                                int i118 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams117 = this.$mediaEditParams;
                                String strA0f117 = 18l.A0f();
                                MetaAILoggingParams metaAILoggingParams117 = new MetaAILoggingParams(EnumC4229MHe.MISC, r12, null, strA0f117, str117, null, null, null, null, null, null, null, null, null);
                                Integer num117 = 0Rv.A00;
                                AbstractC5294Mlo.A02(context, new N0C(this.$fragmentManager, "IMAGINE_CREATE_LAUNCHER"), fbUserSession, new ImagineCreateParams(r12, null, null, imageAspectRatio117, enumC4100MBu, imagineFeature, imagineSource117, mediaEditParams117, popoverParams117, promptParams118, metaAILoggingParams117, null, charSequence, num117, num117, null, null, str117, strA0f117, null, null, null, null, i118, zA1Y4, zA1Y, zA1Y2, i, i, z118, zA1Y3, true, i, i, i, i, i, i, i, i, i), new N57(this.$context, this.$fbUserSession, this.this$0, this.$imageSource, this.$onSuccessCallback, this.$shouldOverrideSaveAction, this.$downloadMedia), L82.A01(128));
                                return Unit.INSTANCE;
                            default:
                                throw 18k.A1A();
                        }
                    default:
                        throw 18k.A1A();
                }
            default:
                throw 18k.A1A();
        }
    }
}
