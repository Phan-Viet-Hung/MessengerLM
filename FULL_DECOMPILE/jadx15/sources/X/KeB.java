package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESearchRunner;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.encryptedbackups.virtualdevice.EncryptedBackupsVirtualDeviceTypesRepository;
import com.facebook.messaging.gadget.graphql.GadgetPetPresetServiceImpl;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.subscriptionsfoldersection.SubscriptionsFolderSection;
import com.facebook.messaging.threadsettings2.data.membershiprequests.impl.ExperimentalATMMembershipRequestsRepository;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.meta.metaai.shared.modelselection.data.ModelSelectionRemoteDataSource;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeB extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeB(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A03 = obj;
    }

    public static void A00(Object obj, KeB keB) {
        keB.A02 = obj;
        keB.A00 |= Integer.MIN_VALUE;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return ((MobiClawE2EESearchRunner.MsysBackend) this.A03).AqH((String) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return MobiClawE2EESemanticSearchBackendImpl.A00((MobiClawE2EESemanticSearchBackendImpl) this.A03, (String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MobiClawE2EESemanticSearchBackendImpl.A01((MobiClawE2EESemanticSearchBackendImpl) this.A03, this, (Function1) null);
            case 3:
                return MetaAiFolderGraphQLRepository.A07((MetaAiFolderGraphQLRepository) this.A03, (String) null, this);
            case 4:
                return ((EncryptedBackupsVirtualDeviceTypesRepository) this.A03).A01((FbUserSession) null, this);
            case 5:
                return ((GadgetPetPresetServiceImpl) this.A03).ApJ(this);
            case 6:
                return ((KdV) this.A03).emit(null, this);
            case 7:
                return SubscriptionsFolderSection.A00((86r) null, (SubscriptionsFolderSection) this.A03, this);
            case 8:
                return ExperimentalATMMembershipRequestsRepository.A01((ExperimentalATMMembershipRequestsRepository) this.A03, (List) null, this);
            case 9:
                return AiNotesLoader.A00((AiNotesLoader) this.A03, this);
            default:
                return ((ModelSelectionRemoteDataSource) this.A03).A00(this);
        }
    }
}
