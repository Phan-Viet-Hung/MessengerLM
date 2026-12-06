package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGT extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGT(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, NGT ngt) {
        ngt.A01 = obj;
        ngt.A00 |= Integer.MIN_VALUE;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return ((NotesSettingsCreationController) this.A02).A07(this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((StatusComposerViewModel) this.A02).A0T(this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MetaAiRsysSdkRealTimeSession.A03((MetaAiRsysSdkRealTimeSession) this.A02, this);
            case 3:
                return ((ImagineCanvasDataRepository) this.A02).A02(this);
            case 4:
                return CanvasCreationViewModel.A00((CanvasCreationViewModel) this.A02, this);
            case 5:
                return CanvasCreationViewModel.A01((CanvasCreationViewModel) this.A02, this);
            case 6:
                return CanvasIcebreakersViewModel.A00((CanvasIcebreakersViewModel) this.A02, this);
            case 7:
                return InspirationViewModel.A02((InspirationViewModel) this.A02, this);
            case 8:
                return TaskViewModel.A04((TaskViewModel) this.A02, this);
            default:
                return VoiceCardFragment.A04((VoiceCardFragment) this.A02, this);
        }
    }
}
