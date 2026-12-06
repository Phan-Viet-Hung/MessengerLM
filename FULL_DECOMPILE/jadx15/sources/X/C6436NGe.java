package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.rp.platform.metaai.messenger.psi.MessengerMetaAiVoicePsiController$openMessageLoader$1;
import com.facebook.silverstone.deeplink.FbMuseHsdpFacepileActivity;
import com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.dropin.repository.DropInRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.shared.modelselection.data.ModelSelectionRepository;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import com.meta.metaai.shared.nux.service.MetaAINuxNetworkService;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import com.meta.metaai.voicecard.nux.impl.fb.fragment.FbMetaAIVoiceNuxFragment;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;

/* JADX INFO: renamed from: X.NGe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6436NGe extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6436NGe(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A03 = obj;
    }

    public static C6436NGe A00(Object obj, 5Bx r2, int i) {
        return new C6436NGe(obj, r2, i);
    }

    public static void A01(Object obj, C6436NGe c6436NGe) {
        c6436NGe.A02 = obj;
        c6436NGe.A00 |= Integer.MIN_VALUE;
    }

    public static void A02(C6436NGe c6436NGe) {
        c6436NGe.A01 = null;
        c6436NGe.A00 = 1;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A01(obj, this);
        switch (i) {
            case 0:
                return NotesCreationFragment.A07((NotesCreationFragment) this.A03, null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return StatusComposerViewModel.A01((StatusComposerViewModel) this.A03, this, null);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((SelfStatusesRepositoryImpl) this.A03).A01(null, this);
            case 3:
                return ((SelfStatusesRepositoryImpl) this.A03).A02(null, this);
            case 4:
                return ((MessengerMetaAiVoicePsiController$openMessageLoader$1) this.A03).EA0(null, this);
            case 5:
                return FbMuseHsdpFacepileActivity.A1I(null, (FbMuseHsdpFacepileActivity) this.A03, this);
            case 6:
                return ((AiStudioHomeDataRepository$fetchHomeData$3) this.A03).emit(null, this);
            case 7:
                return AiStudioSearchDataRepository.A01((AiStudioSearchDataRepository) this.A03, this);
            case 8:
                return RichResponseCitationInlineEntitySpanHandler.A03((RichResponseCitationInlineEntitySpanHandler) this.A03, null, this);
            case 9:
                return DropInRepository.A00((DropInRepository) this.A03, null, this);
            case 10:
                return DropInRepository.A01((DropInRepository) this.A03, null, this);
            case 11:
                return ((ImagineGenerationImageRepository) this.A03).A05(null, this);
            case 12:
                return ((ImagineCanvasNetworkService) this.A03).A00(null, this);
            case 13:
                return ((ImagineNetworkService) this.A03).A07(null, this);
            case 14:
                return MEmuProfileManager.A00(null, (MEmuProfileManager) this.A03, this);
            case 15:
                return ImagineVideoViewModel.A01(null, (ImagineVideoViewModel) this.A03, this);
            case 16:
                return DeterministicThreadAIAskMetaAiViewModel.A00((DeterministicThreadAIAskMetaAiViewModel) this.A03, this);
            case 17:
                return ScheduleMessageViewModel.A01((ScheduleMessageViewModel) this.A03, null, this);
            case 18:
                return ScheduleMessageViewModel.A00((ScheduleMessageViewModel) this.A03, null, this);
            case 19:
                return ((ModelSelectionRepository) this.A03).A02(this);
            case 20:
                return ((ModelSelectionRepository) this.A03).A03(this);
            case 21:
                return ((MetaAINuxRepository) this.A03).A02(null, this);
            case 22:
                return ((MetaAINuxRepository) this.A03).A03(null, this);
            case 23:
                return ((MetaAINuxNetworkService) this.A03).A02(null, this);
            case 24:
                return ((MetaAINuxNetworkService) this.A03).A03(null, this);
            case 25:
                return ((BenefitQuotaFetcher) this.A03).A00(this);
            case 26:
                return TaskViewModel.A05((TaskViewModel) this.A03, this);
            case 27:
                return TaskViewModel.A03(null, (TaskViewModel) this.A03, this);
            case 28:
                return ((TopicSubscriptionsNetworkService) this.A03).A0B(this);
            case 29:
                return ((FbMetaAIVoiceNuxFragment) this.A03).A25(null, this);
            case 30:
                return ((WriteSuggestionsRepository) this.A03).A04(null, this);
            default:
                return ((WriteWithAINetworkService) this.A03).A05(null, this);
        }
    }
}
