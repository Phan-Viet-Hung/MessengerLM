package X;

import android.icu.text.BreakIterator;
import android.widget.PopupWindow;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.hatch.artifact.viewer.MuseArtifactViewerFragment;
import com.facebook.messaging.homebase.onboarding.HomebaseChatEditorDialogFragment;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyBadFeedbackScreen;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyFeedbackScreen;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyV2BottomSheet;
import com.facebook.messaging.msys.thread.arena.fragment.ArenaMarketBottomSheetFragment;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment;
import com.facebook.messaging.rtc.incall.endcallsurvey.EndCallSurveyActivity;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;
import com.meta.hatch.ui.chat.view.MuseActivity;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIU extends ct3 implements Function0 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NIU(Object obj, int i) {
        Class<MuseActivity> cls;
        String strA00;
        int i2;
        String strA01;
        this.$t = i;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                cls = C5125MhP.class;
                strA00 = "resolvedNavigationBarColor()I";
                i2 = 0;
                strA01 = "resolvedNavigationBarColor";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = C1796LFo.class;
                strA00 = "openThreadDetails()V";
                i2 = 0;
                strA01 = "openThreadDetails";
                break;
            case 3:
                cls = LDK.class;
                strA00 = "logVoiceScreenLinkXmaRendered()V";
                i2 = 0;
                strA01 = "logVoiceScreenLinkXmaRendered";
                break;
            case 4:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = Fv2.A00(297);
                i2 = 0;
                strA01 = Fv2.A00(296);
                break;
            case 5:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "logPreviewTextInputRendered()V";
                i2 = 0;
                strA01 = "logPreviewTextInputRendered";
                break;
            case 6:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "logPreviewScreenVoiceIconRendered()V";
                i2 = 0;
                strA01 = "logPreviewScreenVoiceIconRendered";
                break;
            case 7:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handleTextInputClicked()V";
                i2 = 0;
                strA01 = "handleTextInputClicked";
                break;
            case 8:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handleVoiceIconClicked()V";
                i2 = 0;
                strA01 = "handleVoiceIconClicked";
                break;
            case 9:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handlePreviewCardClicked()V";
                i2 = 0;
                strA01 = "handlePreviewCardClicked";
                break;
            case 10:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handlePreviewScreenIntroVideoStartPlaying()V";
                i2 = 0;
                strA01 = "handlePreviewScreenIntroVideoStartPlaying";
                break;
            case 11:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handlePreviewScreenIntroVideoEndPlaying()V";
                i2 = 0;
                strA01 = "handlePreviewScreenIntroVideoEndPlaying";
                break;
            case 12:
                cls = AiBotImmersivePreviewTabViewModel.class;
                strA00 = "handleRetryClicked()V";
                i2 = 0;
                strA01 = "handleRetryClicked";
                break;
            case 13:
                cls = LFW.class;
                strA00 = "onEndCallClick()V";
                i2 = 0;
                strA01 = "onEndCallClick";
                break;
            case 14:
                cls = LFW.class;
                strA00 = "onMicButtonClick()V";
                i2 = 0;
                strA01 = "onMicButtonClick";
                break;
            case 15:
                cls = LFW.class;
                strA00 = "onStatusBarClick()V";
                i2 = 0;
                strA01 = "onStatusBarClick";
                break;
            case 16:
                cls = LFW.class;
                strA00 = "onStatusBarVisible()V";
                i2 = 0;
                strA01 = "onStatusBarVisible";
                break;
            case 17:
                cls = C3839Lzd.class;
                strA00 = "maybeLogPickerImpression()V";
                i2 = 0;
                strA01 = "maybeLogPickerImpression";
                break;
            case 18:
                cls = LFN.class;
                strA00 = "onPlayButtonClicked()V";
                i2 = 0;
                strA01 = "onPlayButtonClicked";
                break;
            case 19:
                cls = LFN.class;
                strA00 = "onCloseButtonClicked()V";
                i2 = 0;
                strA01 = "onCloseButtonClicked";
                break;
            case 20:
                cls = LFN.class;
                strA00 = "onNavigatingBackToThread()V";
                i2 = 0;
                strA01 = "onNavigatingBackToThread";
                break;
            case 21:
                cls = C4612MWl.class;
                strA00 = "onDestroy()V";
                i2 = 0;
                strA01 = "onDestroy";
                break;
            case 22:
                cls = MuseArtifactViewerFragment.class;
                strA00 = "confirmDelete()V";
                i2 = 0;
                strA01 = "confirmDelete";
                break;
            case 23:
                cls = C4652MYa.class;
                strA00 = "resendPause()V";
                i2 = 0;
                strA01 = "resendPause";
                break;
            case 24:
                cls = WDO.class;
                strA00 = "cancelNavigation()V";
                i2 = 0;
                strA01 = "cancelNavigation";
                break;
            case 25:
                cls = C1788LFf.class;
                strA00 = "onEditDetails()V";
                i2 = 0;
                strA01 = "onEditDetails";
                break;
            case 26:
                cls = C1788LFf.class;
                strA00 = "onCreate()V";
                i2 = 0;
                strA01 = "onCreate";
                break;
            case 27:
                cls = C1788LFf.class;
                strA00 = "close()V";
                i2 = 0;
                strA01 = "close";
                break;
            case 28:
                cls = HomebaseChatEditorDialogFragment.class;
                strA00 = "dismissKeyboardForPresetGrid()V";
                i2 = 0;
                strA01 = "dismissKeyboardForPresetGrid";
                break;
            case 29:
                cls = HomebaseChatEditorDialogFragment.class;
                strA00 = "dismissEditor()V";
                i2 = 0;
                strA01 = "dismissEditor";
                break;
            case 30:
                cls = MarketplaceAutoReplyBadFeedbackScreen.class;
                strA00 = "handleBackClick()V";
                i2 = 0;
                strA01 = "handleBackClick";
                break;
            case 31:
                cls = MarketplaceAutoReplyFeedbackScreen.class;
                strA00 = "handleGoodSuggestion()V";
                i2 = 0;
                strA01 = "handleGoodSuggestion";
                break;
            case 32:
                cls = MarketplaceAutoReplyFeedbackScreen.class;
                strA00 = "handleBadSuggestion()V";
                i2 = 0;
                strA01 = "handleBadSuggestion";
                break;
            case 33:
                cls = MarketplaceAutoReplyFeedbackScreen.class;
                strA00 = "handleBackClick()V";
                i2 = 0;
                strA01 = "handleBackClick";
                break;
            case 34:
                cls = MarketplaceAutoReplyV2BottomSheet.class;
                strA00 = "handleFeedbackClick$fbandroid_java_com_facebook_messaging_marketplace_smartreply_v2_v2()V";
                i2 = 0;
                strA01 = "handleFeedbackClick";
                break;
            case 35:
                cls = MarketplaceAutoReplyV2BottomSheet.class;
                strA00 = "handleToggleClick()V";
                i2 = 0;
                strA01 = "handleToggleClick";
                break;
            case 36:
                cls = MarketplaceAutoReplyV2BottomSheet.class;
                strA00 = "dismiss()V";
                i2 = 0;
                strA01 = "dismiss";
                break;
            case 37:
                cls = LCZ.class;
                strA00 = "onContainerClicked()V";
                i2 = 0;
                strA01 = "onContainerClicked";
                break;
            case 38:
                cls = LCZ.class;
                strA00 = "onSeeHistoryClicked()V";
                i2 = 0;
                strA01 = "onSeeHistoryClicked";
                break;
            case 39:
                cls = C1747LDa.class;
                strA00 = "retryMarket()V";
                i2 = 0;
                strA01 = "retryMarket";
                break;
            case 40:
                cls = C1747LDa.class;
                strA00 = "openPredict()V";
                i2 = 0;
                strA01 = "openPredict";
                break;
            case 41:
                cls = ArenaMarketBottomSheetFragment.class;
                strA00 = Fv2.A00(254);
                i2 = 0;
                strA01 = "closeSheet";
                break;
            case 42:
                cls = ArenaMarketBottomSheetFragment.class;
                strA00 = "openArenaAppOrStore()V";
                i2 = 0;
                strA01 = "openArenaAppOrStore";
                break;
            case 43:
                cls = MessageRepliesBottomSheetFragment.class;
                strA00 = "loadMoreReplies()V";
                i2 = 0;
                strA01 = "loadMoreReplies";
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                cls = MessageRepliesBottomSheetFragment.class;
                strA00 = "fetchPermissionsAndReplies()V";
                i2 = 0;
                strA01 = "fetchPermissionsAndReplies";
                break;
            case 45:
            case 46:
                cls = MsgrQuicksnapArchiveCardLazyListFragment.class;
                strA00 = "dismiss()V";
                i2 = 0;
                strA01 = "dismiss";
                break;
            case 47:
                cls = EndCallSurveyActivity.class;
                strA00 = "finish()V";
                i2 = 0;
                strA01 = "finish";
                break;
            case 48:
                cls = BreakIterator.class;
                strA00 = "next()I";
                i2 = 0;
                strA01 = "next";
                break;
            case 49:
                cls = MWn.class;
                strA00 = "onDismiss()V";
                i2 = 0;
                strA01 = "onDismiss";
                break;
            case 50:
                cls = LFS.class;
                strA00 = Nc0.A00(641);
                i2 = 0;
                strA01 = "updateContent";
                break;
            case 51:
            case 52:
                cls = SelfStatusViewerBottomSheet.class;
                strA00 = "confirmDelete()V";
                i2 = 0;
                strA01 = "confirmDelete";
                break;
            case 53:
                cls = NotesCreationFragment.class;
                strA00 = "fallBackFromDeletedList()V";
                i2 = 0;
                strA01 = "fallBackFromDeletedList";
                break;
            case 54:
                cls = C5028Mff.class;
                strA00 = "onProfilePicRendered()V";
                i2 = 0;
                strA01 = "onProfilePicRendered";
                break;
            case 55:
                cls = C5028Mff.class;
                strA00 = "onBubbleRendered()V";
                i2 = 0;
                strA01 = "onBubbleRendered";
                break;
            case 56:
                cls = C5028Mff.class;
                strA00 = "onElementBarRendered()V";
                i2 = 0;
                strA01 = "onElementBarRendered";
                break;
            case 57:
                cls = StatusVoiceRecorderSheetFragment.class;
                strA00 = "discard()V";
                i2 = 0;
                strA01 = "discard";
                break;
            case 58:
                cls = FriendStatusViewerDelegate.class;
                strA00 = "onCarouselLockedTap$fbandroid_java_com_facebook_presence_status_viewer_viewer()V";
                i2 = 0;
                strA01 = "onCarouselLockedTap";
                break;
            case 59:
                cls = FriendStatusViewerDelegate.class;
                strA00 = "handleViewerImpression$fbandroid_java_com_facebook_presence_status_viewer_viewer()V";
                i2 = 0;
                strA01 = "handleViewerImpression";
                break;
            case 60:
                cls = FriendStatusViewerDelegate.class;
                strA00 = "handleBubbleFullImpression$fbandroid_java_com_facebook_presence_status_viewer_viewer()V";
                i2 = 0;
                strA01 = "handleBubbleFullImpression";
                break;
            case 61:
                cls = FriendStatusViewerDelegate.class;
                strA00 = "isCarouselLocked$fbandroid_java_com_facebook_presence_status_viewer_viewer()Z";
                i2 = 0;
                strA01 = "isCarouselLocked";
                break;
            case 62:
                cls = C5843MwR.class;
                strA00 = "launchCloseFriendsPicker()V";
                i2 = 0;
                strA01 = "launchCloseFriendsPicker";
                break;
            case 63:
                cls = C5843MwR.class;
                strA00 = "logSelfViewerImpression()V";
                i2 = 0;
                strA01 = "logSelfViewerImpression";
                break;
            case 64:
                cls = C5843MwR.class;
                strA00 = "confirmDeleteFocusedStatus()V";
                i2 = 0;
                strA01 = "confirmDeleteFocusedStatus";
                break;
            case 65:
                cls = LDU.class;
                strA00 = "finish()V";
                i2 = 0;
                strA01 = "finish";
                break;
            case 66:
                cls = LDU.class;
                strA00 = "retake()V";
                i2 = 0;
                strA01 = "retake";
                break;
            case 67:
                cls = LDU.class;
                strA00 = "retry()V";
                i2 = 0;
                strA01 = "retry";
                break;
            case 68:
                cls = LDU.class;
                strA00 = "newQuiz()V";
                i2 = 0;
                strA01 = "newQuiz";
                break;
            case 69:
                cls = LDU.class;
                strA00 = "share()V";
                i2 = 0;
                strA01 = "share";
                break;
            case 70:
                cls = LDU.class;
                strA00 = "close()V";
                i2 = 0;
                strA01 = "close";
                break;
            case 71:
                cls = BaseArenaMarketBottomSheetFragment.class;
                strA00 = "openArenaAppOrStore()V";
                i2 = 0;
                strA01 = "openArenaAppOrStore";
                break;
            case 72:
                cls = C1747LDa.class;
                strA00 = "onLockInClicked()V";
                i2 = 0;
                strA01 = "onLockInClicked";
                break;
            case 73:
                cls = C1747LDa.class;
                strA00 = "onCancelLockInClicked()V";
                i2 = 0;
                strA01 = "onCancelLockInClicked";
                break;
            case 74:
                cls = C1747LDa.class;
                strA00 = "onDoneClicked()V";
                i2 = 0;
                strA01 = 4HV.A00(737);
                break;
            case 75:
                cls = C1747LDa.class;
                strA00 = "retryPick()V";
                i2 = 0;
                strA01 = "retryPick";
                break;
            case 76:
                cls = C1747LDa.class;
                strA00 = "onComposerActivated()V";
                i2 = 0;
                strA01 = "onComposerActivated";
                break;
            case 77:
                cls = C1747LDa.class;
                strA00 = "backToPredict()V";
                i2 = 0;
                strA01 = "backToPredict";
                break;
            case 78:
                cls = C1747LDa.class;
                strA00 = "onCustomAmountToggled()V";
                i2 = 0;
                strA01 = "onCustomAmountToggled";
                break;
            case 79:
                cls = C1747LDa.class;
                strA00 = "onPickBackClicked()V";
                i2 = 0;
                strA01 = "onPickBackClicked";
                break;
            case 80:
                cls = MuseActivity.class;
                strA00 = "finish()V";
                i2 = 0;
                strA01 = "finish";
                break;
            case 81:
                cls = CanvasCreationViewModel.class;
                strA00 = "onRetryClicked()V";
                i2 = 0;
                strA01 = "onRetryClicked";
                break;
            case 82:
                cls = C3967M6l.class;
                strA00 = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                strA01 = "onPositiveFeedback";
                break;
            case 83:
                cls = C4008M8f.class;
                strA00 = "openCanonicalChat()V";
                i2 = 0;
                strA01 = "openCanonicalChat";
                break;
            case 84:
                cls = C4006M8d.class;
                strA00 = "openCanonicalChat()V";
                i2 = 0;
                strA01 = "openCanonicalChat";
                break;
            case 85:
            case 89:
                cls = C4006M8d.class;
                strA00 = "navToNullState$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                strA01 = "navToNullState";
                break;
            case 86:
                cls = C4006M8d.class;
                strA00 = "isQuotaExhausted$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()Z";
                i2 = 0;
                strA01 = "isQuotaExhausted";
                break;
            case 87:
            case 88:
                cls = C4006M8d.class;
                strA00 = "showPositiveFeedbackSnackbar$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment()V";
                i2 = 0;
                strA01 = "showPositiveFeedbackSnackbar";
                break;
            case 90:
                cls = C4009M8g.class;
                strA00 = "openCanonicalChat()V";
                i2 = 0;
                strA01 = "openCanonicalChat";
                break;
            case 91:
            case 92:
                cls = C4022M8t.class;
                strA00 = "openCanonicalChat()V";
                i2 = 0;
                strA01 = "openCanonicalChat";
                break;
            case 93:
                cls = PopupWindow.class;
                strA00 = "dismiss()V";
                i2 = 0;
                strA01 = "dismiss";
                break;
            case 94:
                cls = LD0.class;
                strA00 = "onPromptBarLostFocus()V";
                i2 = 0;
                strA01 = "onPromptBarLostFocus";
                break;
            case 95:
                cls = C1736LCh.class;
                strA00 = "onLongPressTooltipDismissed()V";
                i2 = 0;
                strA01 = "onLongPressTooltipDismissed";
                break;
            case 96:
                cls = C1736LCh.class;
                strA00 = "onListScrolled()V";
                i2 = 0;
                strA01 = "onListScrolled";
                break;
            case 97:
                cls = C1736LCh.class;
                strA00 = "onPromptBarFocused()V";
                i2 = 0;
                strA01 = "onPromptBarFocused";
                break;
            case 98:
                cls = C3968M6m.class;
                strA00 = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                strA01 = "onPositiveFeedback";
                break;
            case 99:
                cls = C3968M6m.class;
                strA00 = "onActionButtonClickHandled$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                strA01 = "onActionButtonClickHandled";
                break;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                cls = C4007M8e.class;
                strA00 = "onPositiveFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment()V";
                i2 = 0;
                strA01 = "onPositiveFeedback";
                break;
            case 101:
                cls = C3964M6i.class;
                strA00 = "onFeedbackSubmitted$fbandroid_java_com_meta_metaai_imagine_feedback_fragment_fragment()V";
                i2 = 0;
                strA01 = "onFeedbackSubmitted";
                break;
            case 102:
                cls = C3964M6i.class;
                strA00 = "onFeedbackSkipped$fbandroid_java_com_meta_metaai_imagine_feedback_fragment_fragment()V";
                i2 = 0;
                strA01 = "onFeedbackSkipped";
                break;
            case 103:
                cls = LCf.class;
                strA00 = "onLearnMoreUrlClicked()V";
                i2 = 0;
                strA01 = "onLearnMoreUrlClicked";
                break;
            case 104:
            case 105:
                cls = M6U.class;
                strA00 = "onVoiceCloningFinishRecording()V";
                i2 = 0;
                strA01 = "onVoiceCloningFinishRecording";
                break;
            case 106:
                cls = LDO.class;
                strA00 = "onComposerSubmitted()V";
                i2 = 0;
                strA01 = "onComposerSubmitted";
                break;
            case 107:
                cls = LDO.class;
                strA00 = "onAttachmentButtonClick()V";
                i2 = 0;
                strA01 = "onAttachmentButtonClick";
                break;
            case 108:
                cls = LDO.class;
                strA00 = "onRetry()V";
                i2 = 0;
                strA01 = "onRetry";
                break;
            case 109:
                cls = C1743LCt.class;
                strA00 = "onUndoClicked()V";
                i2 = 0;
                strA01 = "onUndoClicked";
                break;
            case 110:
                cls = C1743LCt.class;
                strA00 = "onRedoClicked()V";
                i2 = 0;
                strA01 = "onRedoClicked";
                break;
            case 111:
                cls = C1743LCt.class;
                strA00 = "onPositiveFeedbackClicked()V";
                i2 = 0;
                strA01 = "onPositiveFeedbackClicked";
                break;
            case 112:
                cls = C1743LCt.class;
                strA00 = "onNegativeFeedbackClicked()V";
                i2 = 0;
                strA01 = "onNegativeFeedbackClicked";
                break;
            case 113:
                cls = C1743LCt.class;
                strA00 = "onSaveImageClicked()V";
                i2 = 0;
                strA01 = "onSaveImageClicked";
                break;
            case 114:
                cls = C1743LCt.class;
                strA00 = "onRegenerateClicked()V";
                i2 = 0;
                strA01 = "onRegenerateClicked";
                break;
            case 115:
            case 117:
            case 119:
                cls = C1743LCt.class;
                strA00 = "updateUnifiedUndoRedoState()V";
                i2 = 0;
                strA01 = "updateUnifiedUndoRedoState";
                break;
            case 116:
            case 118:
                cls = C1743LCt.class;
                strA00 = "restoreCursorToTip()V";
                i2 = 0;
                strA01 = "restoreCursorToTip";
                break;
            case 120:
                cls = ImagineVideoViewModel.class;
                strA00 = "onUpgradeFinish()V";
                i2 = 0;
                strA01 = "onUpgradeFinish";
                break;
            case 121:
                cls = M8K.class;
                strA00 = "close()V";
                i2 = 0;
                strA01 = "close";
                break;
            case 122:
                cls = M8K.class;
                strA00 = "openPremiumUpgradeBottomSheet()V";
                i2 = 0;
                strA01 = "openPremiumUpgradeBottomSheet";
                break;
            case 123:
                cls = ImagineVideoViewModel.class;
                strA00 = "onAudioToggled()V";
                i2 = 0;
                strA01 = "onAudioToggled";
                break;
            case 124:
                cls = ImagineVideoViewModel.class;
                strA00 = "onUndoClicked()V";
                i2 = 0;
                strA01 = "onUndoClicked";
                break;
            case 125:
                cls = ImagineVideoViewModel.class;
                strA00 = "onRedoClicked()V";
                i2 = 0;
                strA01 = "onRedoClicked";
                break;
            case 126:
                cls = ImagineVideoViewModel.class;
                strA00 = "onRegenerateClicked()V";
                i2 = 0;
                strA01 = "onRegenerateClicked";
                break;
            case 127:
                cls = ImagineVideoViewModel.class;
                strA00 = "onDescribeTileClicked()V";
                i2 = 0;
                strA01 = "onDescribeTileClicked";
                break;
            case 128:
                cls = ImagineVideoViewModel.class;
                strA00 = "onPlayPauseToggled()V";
                i2 = 0;
                strA01 = "onPlayPauseToggled";
                break;
            case 129:
                cls = ImagineVideoViewModel.class;
                strA00 = "fetchPresets()V";
                i2 = 0;
                strA01 = "fetchPresets";
                break;
            case 130:
                cls = ImagineVideoViewModel.class;
                strA00 = "trimVideo()V";
                i2 = 0;
                strA01 = "trimVideo";
                break;
            case 131:
                cls = MmD.class;
                strA00 = "onBottomSheetCreated()V";
                i2 = 0;
                strA01 = "onBottomSheetCreated";
                break;
            default:
                cls = MmD.class;
                strA00 = "onBottomSheetContainerReattached()V";
                i2 = 0;
                strA01 = "onBottomSheetContainerReattached";
                break;
        }
        super(i2, obj, cls, strA01, strA00, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1008:0x1b2e A[PHI: r0 r1
      0x1b2e: PHI (r0v70 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel) = 
      (r0v45 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v65 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v69 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v72 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
     binds: [B:1007:0x1b26, B:952:0x1a35, B:922:0x19b6, B:896:0x1908] A[DONT_GENERATE, DONT_INLINE]
      0x1b2e: PHI (r1v41 boolean) = (r1v9 boolean), (r1v22 boolean), (r1v36 boolean), (r1v52 boolean) binds: [B:1007:0x1b26, B:952:0x1a35, B:922:0x19b6, B:896:0x1908] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:1054:0x1c46  */
    /* JADX WARN: Code duplicated, block: B:106:0x0233  */
    /* JADX WARN: Code duplicated, block: B:109:0x023b  */
    /* JADX WARN: Code duplicated, block: B:1118:0x0fd3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1119:0x1c41 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1123:0x1054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1126:0x1025 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[PHI: r3
      0x0073: PHI (r3v136 X.MmD) = (r3v138 X.MmD), (r3v139 X.MmD), (r3v140 X.MmD) binds: [B:8:0x0017, B:10:0x0025, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:532:0x0e85  */
    /* JADX WARN: Code duplicated, block: B:574:0x0f88  */
    /* JADX WARN: Code duplicated, block: B:577:0x0f94  */
    /* JADX WARN: Code duplicated, block: B:579:0x0faf  */
    /* JADX WARN: Code duplicated, block: B:591:0x0fde  */
    /* JADX WARN: Code duplicated, block: B:593:0x0fea  */
    /* JADX WARN: Code duplicated, block: B:598:0x101b A[Catch: ActivityNotFoundException | SecurityException -> 0x101f, TRY_LEAVE, TryCatch #7 {ActivityNotFoundException | SecurityException -> 0x101f, blocks: (B:596:0x1005, B:598:0x101b), top: B:1070:0x1005 }] */
    /* JADX WARN: Code duplicated, block: B:599:0x101f  */
    /* JADX WARN: Code duplicated, block: B:602:0x102d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:720:0x1424  */
    /* JADX WARN: Code duplicated, block: B:785:0x1606  */
    /* JADX WARN: Code duplicated, block: B:849:0x17f1  */
    /* JADX WARN: Code duplicated, block: B:869:0x1865  */
    /* JADX WARN: Code duplicated, block: B:943:0x1a00  */
    /* JADX WARN: Code duplicated, block: B:953:0x1a37 A[PHI: r0
      0x1a37: PHI (r0v66 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel) = 
      (r0v65 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v69 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
     binds: [B:952:0x1a35, B:924:0x19bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0216  */
    /* JADX WARN: Code duplicated, block: B:99:0x021a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v122 java.lang.Object, still in use, count: 2, list:
          (r1v122 java.lang.Object) from 0x1602: PHI (r1 I:??) = (r1v119 java.lang.Object), (r1v122 java.lang.Object) binds: [B:787:0x1614, B:1134:0x1602] A[DONT_GENERATE, DONT_INLINE]
          (r1v122 java.lang.Object) from 0x15f8: CHECK_CAST (X.6f4) (r1v122 java.lang.Object)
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
            Method dump skipped, instruction units count: 7514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIU.invoke():java.lang.Object");
    }
}
