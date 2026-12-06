package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.shared.placedetails.MetaAIPlaceDetailsNetworkService;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGa extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGa(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A06 = obj;
    }

    public static void A00(Object obj, NGa nGa) {
        nGa.A05 = obj;
        nGa.A00 |= Integer.MIN_VALUE;
    }

    public static void A01(NGa nGa, int i) {
        nGa.A01 = null;
        nGa.A02 = null;
        nGa.A03 = null;
        nGa.A04 = null;
        nGa.A00 = i;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return ((AiVoiceSettingFetchAndMutateService) this.A06).A01(null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return NotesCreationScreenInfoManager.A00(null, (NotesCreationScreenInfoManager) this.A06, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MetaAiRsysSdkRealTimeSession.A00(null, (MetaAiRsysSdkRealTimeSession) this.A06, null, this);
            case 3:
                return AiStudioSearchDataRepository.A00((AiStudioSearchDataRepository) this.A06, null, this);
            case 4:
                return ((ImagineCanvasDataRepository) this.A06).A04(null, null, null, this);
            case 5:
                return ((FoaImagineMemuProfileChecker) this.A06).A00(null, this);
            case 6:
                return ((ImagineCanvasNetworkService) this.A06).A03(null, null, this);
            case 7:
                return ((ImagineCanvasNetworkService) this.A06).A02(null, null, this);
            case 8:
                return ((ImagineVideoRepository) this.A06).A01(null, this);
            case 9:
                return ((MetaAIPlaceDetailsNetworkService) this.A06).A01(null, null, null, this);
            case 10:
                return TaskViewModel.A02(null, (TaskViewModel) this.A06, null, this, null, null);
            case 11:
                return WriteSuggestionsRepository.A00((WriteSuggestionsRepository) this.A06, null, null, null, null, this);
            default:
                return WriteWithAICreationViewModel.A02(null, (WriteWithAICreationViewModel) this.A06, null, null, this);
        }
    }
}
