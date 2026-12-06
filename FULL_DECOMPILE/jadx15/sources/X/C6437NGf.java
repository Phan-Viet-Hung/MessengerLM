package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.ui.shared.NotesNuxStatusManager;
import com.facebook.presence.status.data.common.repository.StatusRepositoryImpl;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;

/* JADX INFO: renamed from: X.NGf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6437NGf extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6437NGf(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A05 = obj;
    }

    public static C6437NGf A00(Object obj, 5Bx r2, int i) {
        return new C6437NGf(obj, r2, i);
    }

    public static void A01(Object obj, C6437NGf c6437NGf) {
        c6437NGf.A04 = obj;
        c6437NGf.A00 |= Integer.MIN_VALUE;
    }

    public static void A02(C6437NGf c6437NGf, int i) {
        c6437NGf.A01 = null;
        c6437NGf.A02 = null;
        c6437NGf.A03 = null;
        c6437NGf.A00 = i;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A01(obj, this);
        switch (i) {
            case 0:
            case 10:
            case 20:
            case 21:
            case 33:
            case 34:
                return ((C6351NCa) this.A05).collect(null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return NotesCreationFragment.A06((NotesCreationFragment) this.A05, null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return NotesCreationScreenInfoManager.A01((NotesCreationScreenInfoManager) this.A05, null, this);
            case 3:
                return ((NotesNuxStatusManager) this.A05).A01(null, this);
            case 4:
                return ((NotesNuxStatusManager) this.A05).A00(null, this);
            case 5:
                return ((StatusRepositoryImpl) this.A05).A00(null, this);
            case 6:
                return ((SelfStatusesRepositoryImpl) this.A05).A03(this);
            case 7:
                return ((FriendStatusViewerDelegate) this.A05).A0L(null, this);
            case 8:
            case 14:
            case 15:
            case 19:
            case 27:
            case 28:
            case 35:
            default:
                return ((C6352NCb) this.A05).collect(null, this);
            case 9:
            case 22:
            case 23:
            case 24:
            case 29:
                return ((C6355NCe) this.A05).collect(null, this);
            case 11:
                return ((ImagineCanvasDataRepository) this.A05).A03(null, null, null, this);
            case 12:
                return ((ImagineEditRepository) this.A05).A07(null, null, null, this);
            case 13:
                return ImagineEditRepository.A01(null, null, (ImagineEditRepository) this.A05, this);
            case 16:
                return ((ImagineGenerationImageRepository) this.A05).A06(null, null, null, this);
            case 17:
                return ((ImagineEditCanvasRepository) this.A05).A05(null, null, null, this);
            case 18:
                return ImagineEditCanvasRepository.A00(null, (ImagineEditCanvasRepository) this.A05, this);
            case 25:
            case 41:
                return ((C6353NCc) this.A05).collect(null, this);
            case 26:
                return ((ImagineNetworkService) this.A05).A0F(null, this);
            case 30:
            case 31:
                return ((C6354NCd) this.A05).collect(null, this);
            case 32:
                return ((ImagineSharedNetworkService) this.A05).A00(null, null, this);
            case 36:
                return ((TopicSubscriptionsNetworkService) this.A05).A08(null, this);
            case 37:
                return ((TopicSubscriptionsNetworkService) this.A05).A09(null, this);
            case 38:
                return WriteWithAICreationViewModel.A01(null, (WriteWithAICreationViewModel) this.A05, null, null, this);
            case 39:
                return ((WriteWithAINetworkService) this.A05).A03(null, null, null, this);
            case 40:
                return ((WriteWithAINetworkService) this.A05).A04(null, null, null, this);
        }
    }
}
