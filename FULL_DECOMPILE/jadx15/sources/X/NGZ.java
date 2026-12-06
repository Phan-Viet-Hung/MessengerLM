package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.presence.status.voice.StatusAudioRecordingController;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.dropin.repository.DropInRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.shared.nux.service.MetaAINuxNetworkService;
import com.meta.metaai.shared.soccerrefresh.MetaAISoccerRefreshService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import com.meta.metaai.voicecard.core.impl.ui.litho.VoiceCardBotTranscriptionComponentV3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGZ extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGZ(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }

    public static void A00(Object obj, NGZ ngz) {
        ngz.A03 = obj;
        ngz.A00 |= Integer.MIN_VALUE;
    }

    public static void A01(NGZ ngz, int i) {
        ngz.A01 = null;
        ngz.A02 = null;
        ngz.A00 = i;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return ((AiBotImmersiveRepository) this.A04).A02(null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((CloseFriendsFeedGalleryCounterVisibilityState) this.A04).A00(this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((NoteEasterEggManager) this.A04).A01(this);
            case 3:
                return ((NoteEasterEggCreationTriggerFetcher) this.A04).A00(this);
            case 4:
                return NotesCreationFragment.A05(null, (NotesCreationFragment) this.A04, null, this);
            case 5:
                return ((NotesCreationScreenInfoManager) this.A04).A02(this);
            case 6:
                return ((C6364NCn) this.A04).A00(null, this);
            case 7:
                return StatusViewerViewModel.A00((StatusViewerViewModel) this.A04, this, null, null);
            case 8:
                return StatusAudioRecordingController.A00((StatusAudioRecordingController) this.A04, this);
            case 9:
                return RichResponseCitationInlineEntitySpanHandler.A02((RichResponseCitationInlineEntitySpanHandler) this.A04, null, this);
            case 10:
                return ((DropInRepository) this.A04).A03(this);
            case 11:
                return ((ImagineEditRepository) this.A04).A06(null, null, this);
            case 12:
                return ((ImagineEditCanvasRepository) this.A04).A04(null, this);
            case 13:
                return ((ImagineEditCanvasNetworkService) this.A04).A06(null, this);
            case 14:
                return ((ImagineNetworkService) this.A04).A0G(null, this);
            case 15:
                return ((ThreadPromptSheetAIRepository) this.A04).A04(null, null, this);
            case 16:
                return DeterministicThreadAIViewModel.A03((DeterministicThreadAIViewModel) this.A04, this);
            case 17:
                return ((MetaAINuxNetworkService) this.A04).A01(null, this);
            case 18:
                return ((MetaAISoccerRefreshService) this.A04).A00(null, this);
            case 19:
                return TopicSubscriptionsNetworkService.A01(null, (TopicSubscriptionsNetworkService) this.A04, this);
            case 20:
                return ((TopicSubscriptionsNetworkService) this.A04).A0A(null, this);
            default:
                return VoiceCardBotTranscriptionComponentV3.A03(null, (VoiceCardBotTranscriptionComponentV3) this.A04, this);
        }
    }
}
