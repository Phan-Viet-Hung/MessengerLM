package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.messaging.aibot.threading.chats.MetaAiThreadingChatsViewModel;
import com.facebook.messaging.crossappsaves.ui.CrossAppSavesBottomSheet;
import com.facebook.messaging.crossappsaves.ui.CrossAppSavesCollectionsSheet;
import com.facebook.messaging.crossappsaves.ui.CrossAppSavesPreviewScreen;
import com.facebook.messaging.friending.story.friendrequests.FriendRequestsMidCardSeeMoreSheetFragment;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.memberpreviewhscroll.ThreadSettingsMemberPreviewHScrollRow;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyV2BottomSheet;
import com.facebook.messaging.msys.thread.schedulemessage.ui.ScheduledMessagesListBottomSheet;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.GroupThreadLimitWarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.threadwarning.GroupThreadWarningCardFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfH extends ct3 implements Function0 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public KfH(Object obj, int i) {
        Class<GroupThreadWarningCardFragment> cls;
        String strA00;
        int i2;
        String str;
        this.$t = i;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                cls = Runnable.class;
                strA00 = "run()V";
                i2 = 0;
                str = "run";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = JTf.class;
                strA00 = "onDeleteConfirmed()V";
                i2 = 0;
                str = "onDeleteConfirmed";
                break;
            case 3:
                cls = AiSingleSubscriptionBottomSheetDialogFragment.class;
                strA00 = "onDeleteConfirmed()V";
                i2 = 0;
                str = "onDeleteConfirmed";
                break;
            case 4:
                cls = AiSubscriptionsBottomSheetDialogFragment.class;
                strA00 = "dismiss()V";
                i2 = 0;
                str = "dismiss";
                break;
            case 5:
                cls = Jn8.class;
                strA00 = "onDoneClick()V";
                i2 = 0;
                str = "onDoneClick";
                break;
            case 6:
                cls = Js3.class;
                strA00 = "onDigestSubscriptionToggle()V";
                i2 = 0;
                str = "onDigestSubscriptionToggle";
                break;
            case 7:
                cls = Js3.class;
                strA00 = "onSelectedFriendsClick()V";
                i2 = 0;
                str = "onSelectedFriendsClick";
                break;
            case 8:
                cls = J3o.class;
                strA00 = Fv2.A00(365);
                i2 = 0;
                str = "onBackPress";
                break;
            case 9:
            case 21:
                cls = MetaAiThreadingChatsViewModel.class;
                strA00 = "resetSelection()V";
                i2 = 0;
                str = "resetSelection";
                break;
            case 10:
            case 23:
                cls = MetaAiThreadingChatsViewModel.class;
                strA00 = "pinSelected()V";
                i2 = 0;
                str = "pinSelected";
                break;
            case 11:
            case 24:
                cls = MetaAiThreadingChatsViewModel.class;
                strA00 = "unpinSelected()V";
                i2 = 0;
                str = "unpinSelected";
                break;
            case 12:
                cls = MetaAiThreadingChatsViewModel.class;
                strA00 = "deleteSelected()V";
                i2 = 0;
                str = "deleteSelected";
                break;
            case 13:
                cls = I0W.class;
                strA00 = "onViewMediaClicked()V";
                i2 = 0;
                str = "onViewMediaClicked";
                break;
            case 14:
                cls = I0W.class;
                strA00 = "onNewFolderClicked()V";
                i2 = 0;
                str = "onNewFolderClicked";
                break;
            case 15:
                cls = I0W.class;
                strA00 = "onNearEnd()V";
                i2 = 0;
                str = "onNearEnd";
                break;
            case 16:
                cls = I0W.class;
                strA00 = "onSearchClicked()V";
                i2 = 0;
                str = "onSearchClicked";
                break;
            case 17:
                cls = I0W.class;
                strA00 = "onHistoryListVisible()V";
                i2 = 0;
                str = "onHistoryListVisible";
                break;
            case 18:
                cls = I0W.class;
                strA00 = QJC.A00(512);
                i2 = 0;
                str = "onNewChatClicked";
                break;
            case 19:
                cls = I0K.class;
                strA00 = Fv2.A00(366);
                i2 = 0;
                str = "onBackPressed";
                break;
            case 20:
                cls = Hw9.class;
                strA00 = "fetchMoreThreads()V";
                i2 = 0;
                str = "fetchMoreThreads";
                break;
            case 22:
                cls = I0w.class;
                strA00 = "onBulkDeleteClicked()V";
                i2 = 0;
                str = "onBulkDeleteClicked";
                break;
            case 25:
                cls = J3u.class;
                strA00 = "maybeLogSettingsImpression()V";
                i2 = 0;
                str = "maybeLogSettingsImpression";
                break;
            case 26:
                cls = J3u.class;
                strA00 = "onVoiceSelectionClick()V";
                i2 = 0;
                str = "onVoiceSelectionClick";
                break;
            case 27:
                cls = Uj3.class;
                strA00 = "toggle()V";
                i2 = 0;
                str = "toggle";
                break;
            case 28:
                cls = Jgf.class;
                strA00 = "onEveryoneCanMessageClicked()V";
                i2 = 0;
                str = "onEveryoneCanMessageClicked";
                break;
            case 29:
                cls = Jgf.class;
                strA00 = "onOnlyAdmodsCanMessageClicked()V";
                i2 = 0;
                str = "onOnlyAdmodsCanMessageClicked";
                break;
            case 30:
                cls = Hw2.class;
                strA00 = "handleEmptyStateImpression()V";
                i2 = 0;
                str = "handleEmptyStateImpression";
                break;
            case 31:
                cls = Hw2.class;
                strA00 = "handleCollectionDropdownClick()V";
                i2 = 0;
                str = "handleCollectionDropdownClick";
                break;
            case 32:
                cls = Hw2.class;
                strA00 = "handleCloseClick()V";
                i2 = 0;
                str = "handleCloseClick";
                break;
            case 33:
                cls = Hw2.class;
                strA00 = 000.A00(302);
                i2 = 0;
                str = "loadMore";
                break;
            case 34:
                cls = Hw2.class;
                strA00 = "handlePreviewClick()V";
                i2 = 0;
                str = "handlePreviewClick";
                break;
            case 35:
                cls = Hw2.class;
                strA00 = "handleSendClick()V";
                i2 = 0;
                str = "handleSendClick";
                break;
            case 36:
                cls = CrossAppSavesBottomSheet.class;
                strA00 = "handleGetStartedClick()V";
                i2 = 0;
                str = "handleGetStartedClick";
                break;
            case 37:
                cls = Hw2.class;
                strA00 = "handleNotNowClick()V";
                i2 = 0;
                str = "handleNotNowClick";
                break;
            case 38:
                cls = Hw2.class;
                strA00 = "handleLinkingUpsellImpression()V";
                i2 = 0;
                str = "handleLinkingUpsellImpression";
                break;
            case 39:
                cls = CrossAppSavesCollectionsSheet.class;
                strA00 = "handleCancelClick()V";
                i2 = 0;
                str = "handleCancelClick";
                break;
            case 40:
                cls = CrossAppSavesPreviewScreen.class;
                strA00 = "handleCloseClick()V";
                i2 = 0;
                str = "handleCloseClick";
                break;
            case 41:
                cls = CrossAppSavesPreviewScreen.class;
                strA00 = "handleOpenInAppClick()V";
                i2 = 0;
                str = "handleOpenInAppClick";
                break;
            case 42:
                cls = CrossAppSavesPreviewScreen.class;
                strA00 = "handleSendClick()V";
                i2 = 0;
                str = "handleSendClick";
                break;
            case 43:
                cls = Nt6.class;
                strA00 = "handleNavigationClick()V";
                i2 = 0;
                str = "handleNavigationClick";
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                cls = Nt7.class;
                strA00 = "handleNavigationClick()V";
                i2 = 0;
                str = "handleNavigationClick";
                break;
            case 45:
                cls = OPI.class;
                strA00 = "showActionFailed()V";
                i2 = 0;
                str = "showActionFailed";
                break;
            case 46:
                cls = FriendRequestsMidCardSeeMoreSheetFragment.class;
                strA00 = "showActionFailed()V";
                i2 = 0;
                str = "showActionFailed";
                break;
            case 47:
                cls = ThreadSettingsMemberPreviewHScrollRow.class;
                strA00 = "logImpressions()V";
                i2 = 0;
                str = "logImpressions";
                break;
            case 48:
                cls = ThreadSettingsMemberPreviewHScrollRow.class;
                strA00 = "logScroll()V";
                i2 = 0;
                str = "logScroll";
                break;
            case 49:
                cls = MarketplaceAutoReplyV2BottomSheet.class;
                strA00 = "handleSettingsClick()V";
                i2 = 0;
                str = "handleSettingsClick";
                break;
            case 50:
                cls = ScheduledMessagesListBottomSheet.class;
                strA00 = "dismiss()V";
                i2 = 0;
                str = "dismiss";
                break;
            case 51:
                cls = ScheduledMessagesListBottomSheet.class;
                strA00 = "refreshContent()V";
                i2 = 0;
                str = "refreshContent";
                break;
            case 52:
                cls = I1F.class;
                strA00 = "refreshContent()V";
                i2 = 0;
                str = "refreshContent";
                break;
            case 53:
                cls = I0e.class;
                strA00 = "onToggleClicked()V";
                i2 = 0;
                str = "onToggleClicked";
                break;
            case 54:
                cls = I10.class;
                strA00 = 000.A00(268);
                i2 = 0;
                str = "closeFragment";
                break;
            case 55:
                cls = I10.class;
                strA00 = "onNameInputFocusRequested()V";
                i2 = 0;
                str = "onNameInputFocusRequested";
                break;
            case 56:
                cls = I10.class;
                strA00 = "onImageIconClicked()V";
                i2 = 0;
                str = "onImageIconClicked";
                break;
            case 57:
                cls = I10.class;
                strA00 = "clearUploadedImage()V";
                i2 = 0;
                str = "clearUploadedImage";
                break;
            case 58:
                cls = I10.class;
                strA00 = "showGeneratePhotoDialog()V";
                i2 = 0;
                str = "showGeneratePhotoDialog";
                break;
            case 59:
                cls = I11.class;
                strA00 = "onImageIconClicked()V";
                i2 = 0;
                str = "onImageIconClicked";
                break;
            case 60:
                cls = I11.class;
                strA00 = "onRequestToJoinLearnMore()V";
                i2 = 0;
                str = "onRequestToJoinLearnMore";
                break;
            case 61:
                cls = I11.class;
                strA00 = "retryPendingCreation()V";
                i2 = 0;
                str = "retryPendingCreation";
                break;
            case 62:
                cls = I11.class;
                strA00 = "createOpenChat()V";
                i2 = 0;
                str = "createOpenChat";
                break;
            case 63:
                cls = I11.class;
                strA00 = "retryTopicsLoad()V";
                i2 = 0;
                str = "retryTopicsLoad";
                break;
            case 64:
                cls = I11.class;
                strA00 = "clearUploadedImage()V";
                i2 = 0;
                str = "clearUploadedImage";
                break;
            case 65:
                cls = I11.class;
                strA00 = "showGeneratePhotoDialog()V";
                i2 = 0;
                str = "showGeneratePhotoDialog";
                break;
            case 66:
                cls = J3I.class;
                strA00 = "handleUnreadReelsSettingToggle()V";
                i2 = 0;
                str = "handleUnreadReelsSettingToggle";
                break;
            case 67:
                cls = SharedMediaTabContentImplementation.class;
                strA00 = "openGalleryMomentsNux()V";
                i2 = 0;
                str = "openGalleryMomentsNux";
                break;
            case 68:
                cls = SharedMediaTabContentImplementation.class;
                strA00 = "onGalleryUpsellDismiss()V";
                i2 = 0;
                str = "onGalleryUpsellDismiss";
                break;
            case 69:
                cls = SharedMediaTabContentImplementation.class;
                strA00 = "logGalleryUpsellImpression()V";
                i2 = 0;
                str = "logGalleryUpsellImpression";
                break;
            case 70:
                cls = HtJ.class;
                strA00 = "readOpenLinks()Lcom/google/common/util/concurrent/ListenableFuture;";
                i2 = 0;
                str = "readOpenLinks";
                break;
            case 71:
                cls = HtJ.class;
                strA00 = "readOpenMedia()Lcom/google/common/util/concurrent/ListenableFuture;";
                i2 = 0;
                str = "readOpenMedia";
                break;
            case 72:
                cls = GroupThreadLimitWarningBottomSheetFragment.class;
                strA00 = "onGroupLeaveClick()V";
                i2 = 0;
                str = "onGroupLeaveClick";
                break;
            default:
                cls = GroupThreadWarningCardFragment.class;
                strA00 = QJC.A00(405);
                i2 = 0;
                str = "dismissAllowingStateLoss";
                break;
        }
        super(i2, obj, cls, str, strA00, i2);
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:229:0x0589  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:399:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:468:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:476:0x0d99  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v44 java.lang.Object, still in use, count: 2, list:
          (r2v44 java.lang.Object) from 0x0a98: PHI (r2 I:??) = (r2v41 java.lang.Object), (r2v44 java.lang.Object) binds: [B:401:0x0ac3, B:580:0x0a98] A[DONT_GENERATE, DONT_INLINE]
          (r2v44 java.lang.Object) from 0x0a8e: CHECK_CAST (X.IpW) (r2v44 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 4426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KfH.invoke():java.lang.Object");
    }
}
