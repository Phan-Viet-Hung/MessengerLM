package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.disconnect.HatchDisconnectApi;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESearchRunner;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import com.facebook.messaging.homebase.HomebaseNuxLauncher;
import com.facebook.messaging.homebase.plugins.threadsettings.sharingdata.HomebaseThreadSettingsSharingDataImplementationKt;
import com.facebook.messaging.homebase.repository.HomebaseRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photobucket.repository.MomentsGalleryUpsellStore;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.facebook.messaging.photobucket.share.ShareMomentViewModelKt;
import com.facebook.messaging.photobucket.upload.PhotoBucketPhotoUploader;
import com.facebook.messaging.threadsettings2.data.membershiprequests.impl.ExperimentalATMMembershipRequestsRepository;
import com.facebook.orca.notify.mute.MuteNotificationHelper;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceFetcher;
import com.facebook.presence.note.graphql.repository.GraphQLNotesCustomAudienceRepository;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.user.model.User;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeJ extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeJ(int i, 5Bx r2) {
        super(r2);
        this.$t = i;
    }

    public static void A00(Object obj, KeJ keJ) {
        keJ.A03 = obj;
        keJ.A00 |= Integer.MIN_VALUE;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                A00(obj, this);
                return ((HatchDisconnectApi) this.A04).A00(this);
            case TonePalette.NEUTRAL /* 1 */:
                A00(obj, this);
                return ((MobiClawE2EESearchRunner.MsysBackend) this.A04).FZL((String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                A00(obj, this);
                return ((MobiClawE2EESearchRunner.MsysBackend) this.A04).Fc9((JNw) null, (String) null, this);
            case 3:
                A00(obj, this);
                return MobiClawE2EESearchRunner.A01((MobiClawE2EESearchRunner) this.A04, (String) null, this, (Function1) null);
            case 4:
                A00(obj, this);
                return MetaAiFolderGraphQLRepository.A03((GrR) null, (MetaAiFolderGraphQLRepository) this.A04, (String) null, this);
            case 5:
                A00(obj, this);
                return MetaAiFolderGraphQLRepository.A04((MetaAiFolderGraphQLRepository) this.A04, (String) null, (String) null, this);
            case 6:
                A00(obj, this);
                return GroupMembersViewData.A00((GroupMembersViewData) this.A04, (List) null, this);
            case 7:
                A00(obj, this);
                return GroupMembersViewData.A01((GroupMembersViewData) this.A04, (List) null, this);
            case 8:
                A00(obj, this);
                return HomebaseNuxLauncher.A00((FbUserSession) null, (HomebaseNuxLauncher) this.A04, (ThreadKey) null, this);
            case 9:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return HomebaseThreadSettingsSharingDataImplementationKt.A00((HomebaseRepository) null, (ThreadKey) null, this);
            case 10:
                A00(obj, this);
                return MomentsGalleryUpsellStore.A00((MomentsGalleryUpsellStore) this.A04, this);
            case 11:
                A00(obj, this);
                return ShareMomentViewModel.A04((ShareMomentViewModel) this.A04, (User) null, this);
            case 12:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ShareMomentViewModelKt.A00((FbUserSession) null, (Hsi) null, (User) null, this);
            case 13:
                A00(obj, this);
                Object objA00 = ((PhotoBucketPhotoUploader) this.A04).A00((File) null, (String) null, this);
                return objA00 == 1HI.A02 ? objA00 : new 04J(objA00);
            case 14:
                A00(obj, this);
                return ((KdY) this.A04).A01(null, this);
            case 15:
                A00(obj, this);
                return ExperimentalATMMembershipRequestsRepository.A00((ExperimentalATMMembershipRequestsRepository) this.A04, (List) null, this);
            case 16:
                A00(obj, this);
                return MuteNotificationHelper.A01((FbUserSession) null, (MuteNotificationHelper) this.A04, this);
            case 17:
                A00(obj, this);
                return ((GraphQLNotesCustomAudienceFetcher) this.A04).A00(this);
            case 18:
                A00(obj, this);
                return ((GraphQLNotesCustomAudienceRepository) this.A04).Aow(null, this);
            case 19:
                A00(obj, this);
                return ((GraphQLNotesCustomAudienceRepository) this.A04).G34(null, null, this);
            default:
                A00(obj, this);
                return SurfaceViewVideoViewController.A02((SurfaceViewVideoViewController) this.A04, (Throwable) null, this, (Function1) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeJ(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }
}
