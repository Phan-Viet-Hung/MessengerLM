package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyBadFeedbackScreen;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIY extends ct3 implements Function1 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NIY(Object obj, int i) {
        Class<A0z> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = C5306Mm3.class;
                str = "onTouchEvent(Landroid/view/MotionEvent;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "onTouchEvent";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = C4681MZi.class;
                str = "shouldSuppressSingleTap(J)Z";
                i2 = 0;
                i3 = 1;
                str2 = "shouldSuppressSingleTap";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = C4921Mdq.class;
                str = "findRecyclerViewAncestor(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;";
                i2 = 0;
                i3 = 1;
                str2 = "findRecyclerViewAncestor";
                break;
            case 3:
                cls = C1788LFf.class;
                str = "onSelectIcon(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSelectIcon";
                break;
            case 4:
                cls = 51b.class;
                str = "isMotionReductionEnabled(Landroid/content/Context;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "isMotionReductionEnabled";
                break;
            case 5:
                cls = MarketplaceAutoReplyBadFeedbackScreen.class;
                str = "handleSubmit(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleSubmit";
                break;
            case 6:
            case 13:
                cls = 62a.class;
                str = "enqueue(Lcom/facebook/xapp/messaging/composer/event/ComposerEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "enqueue";
                break;
            case 7:
                cls = LCZ.class;
                str = "onKeepChattingClicked(Lcom/facebook/messaging/msys/thread/aibot/nullstate/model/KeepChattingData;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onKeepChattingClicked";
                break;
            case 8:
                cls = C1747LDa.class;
                str = "onOutcomeClicked(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onOutcomeClicked";
                break;
            case 9:
                cls = C1747LDa.class;
                str = "setInViewport(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "setInViewport";
                break;
            case 10:
                cls = C1747LDa.class;
                str = "onOutcomesToggled(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onOutcomesToggled";
                break;
            case 11:
                cls = C1747LDa.class;
                str = "onDetailsToggled(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onDetailsToggled";
                break;
            case 12:
                cls = C1747LDa.class;
                str = "onRangeSelected(Lcom/meta/arenafoa/marketdetail/pricehistory/TimeRange;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onRangeSelected";
                break;
            case 14:
                cls = ViewOnAttachStateChangeListenerC5485Mqe.class;
                str = "onScreenChanged(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onScreenChanged";
                break;
            case 15:
                cls = MessageRepliesBottomSheetFragment.class;
                str = "onDoubleTapLikeReply(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onDoubleTapLikeReply";
                break;
            case 16:
                cls = MWn.class;
                str = "onClickEvent(J)V";
                i2 = 0;
                i3 = 1;
                str2 = "onClickEvent";
                break;
            case 17:
                cls = A0z.class;
                str = "isWeekendWindow(Ljava/util/Calendar;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "isWeekendWindow";
                break;
            case 18:
                cls = A0z.class;
                str = "isEndOfMonth(Ljava/util/Calendar;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "isEndOfMonth";
                break;
            case 19:
                cls = Set.class;
                str = "add(Ljava/lang/Object;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "add";
                break;
            case 20:
                cls = StatusViewerBottomSheet.class;
                str = "handleStatusViewerContentAction(Lcom/facebook/presence/status/viewer/uimodel/StatusViewerContentAction;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleStatusViewerContentAction";
                break;
            case 21:
            case 22:
                cls = NotesCreationFragment.class;
                str = "onShareWithAudienceSelected(Lcom/facebook/messaging/socialmessenger/creation/audience/model/AudienceSelection;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onShareWithAudienceSelected";
                break;
            case 23:
            case 25:
                cls = C1791LFi.class;
                str = "applyShareWithAudienceSelection(Lcom/facebook/messaging/socialmessenger/creation/audience/model/AudienceSelection;)V";
                i2 = 0;
                i3 = 1;
                str2 = "applyShareWithAudienceSelection";
                break;
            case 24:
                cls = C1791LFi.class;
                str = "onLegacyCloseFriendsAudienceResult(Landroid/os/Bundle;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onLegacyCloseFriendsAudienceResult";
                break;
            case 26:
                cls = FriendStatusViewerDelegate.class;
                str = "handleStatusViewerContentAction(Lcom/facebook/presence/status/viewer/uimodel/StatusViewerContentAction;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleStatusViewerContentAction";
                break;
            case 27:
                cls = FriendStatusViewerDelegate.class;
                str = "handleMoreClick(Lcom/facebook/presence/status/viewer/component/carousel/uimodel/StatusCarouselItemUiModel;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleMoreClick";
                break;
            case 28:
                cls = FriendStatusViewerDelegate.class;
                str = "handleStatusFullImpression(Lcom/facebook/presence/status/viewer/component/carousel/uimodel/StatusCarouselItemUiModel;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleStatusFullImpression";
                break;
            case 29:
                cls = FriendStatusViewerDelegate.class;
                str = "handleStatusAvatarClick(Lcom/facebook/presence/status/viewer/component/carousel/uimodel/StatusCarouselItemUiModel;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleStatusAvatarClick";
                break;
            case 30:
                cls = C5843MwR.class;
                str = "handleFocusedStatusPayloadChanged(Lcom/facebook/presence/status/data/selfstatuses/model/StatusItem;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleFocusedStatusPayloadChanged";
                break;
            case 31:
                cls = C5843MwR.class;
                str = "handleElementClicked(Lcom/facebook/presence/status/data/model/StatusElementModel;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleElementClicked";
                break;
            case 32:
                cls = StatusViewerViewModel.class;
                str = "onStatusFullyVisible(Lcom/facebook/presence/api/model/Note;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onStatusFullyVisible";
                break;
            case 33:
                cls = MZB.class;
                str = "isDecodable(Ljava/io/File;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "isDecodable";
                break;
            case 34:
                cls = C5166Mi5.class;
                str = "setPlayoutAudioInjector(Lkotlin/jvm/functions/Function1;)V";
                i2 = 0;
                i3 = 1;
                str2 = "setPlayoutAudioInjector";
                break;
            case 35:
                cls = LDU.class;
                str = "navigate(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "navigate";
                break;
            case 36:
                cls = LDU.class;
                str = "ask(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "ask";
                break;
            case 37:
                cls = C1747LDa.class;
                str = "setTakeText(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "setTakeText";
                break;
            case 38:
                cls = C1747LDa.class;
                str = "selectConfidence(Lcom/meta/arenafoa/marketdetail/model/ArenaTakeConfidence;)V";
                i2 = 0;
                i3 = 1;
                str2 = "selectConfidence";
                break;
            case 39:
                cls = C1747LDa.class;
                str = "onAddPointsClicked(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "onAddPointsClicked";
                break;
            case 40:
                cls = C1747LDa.class;
                str = "setPoints(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "setPoints";
                break;
            case 41:
                cls = C1747LDa.class;
                str = "onKeyPressed(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onKeyPressed";
                break;
            case 42:
                cls = C1747LDa.class;
                str = "setCustomAmount(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "setCustomAmount";
                break;
            case 43:
                cls = LDY.class;
                str = "launchReel(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "launchReel";
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                cls = M8A.class;
                str = "processMedia(Lcom/meta/metaai/imagine/edit/model/ImagineEditCanvasResponse;)V";
                i2 = 0;
                i3 = 1;
                str2 = "processMedia";
                break;
            case 45:
                cls = C3967M6l.class;
                str = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onMediaSentToMetaAIThread";
                break;
            case 46:
                cls = C3967M6l.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToNegativeFeedback";
                break;
            case 47:
                cls = M8G.class;
                str = "sendEditMediaToMetaAiThread(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "sendEditMediaToMetaAiThread";
                break;
            case 48:
                cls = C4008M8f.class;
                str = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onMediaSentToMetaAIThread";
                break;
            case 49:
            case 57:
                cls = C4006M8d.class;
                str = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineSuggestion;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToResults";
                break;
            case 50:
                cls = C4006M8d.class;
                str = "navToTopicalResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/SpotlightItem;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToTopicalResults";
                break;
            case 51:
            case 54:
                cls = C4006M8d.class;
                str = "onImageSelected$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onImageSelected";
                break;
            case 52:
            case 55:
                cls = C4006M8d.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToNegativeFeedback";
                break;
            case 53:
            case 56:
                cls = C4006M8d.class;
                str = "navToEdit$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToEdit";
                break;
            case 58:
            case 59:
                cls = M8H.class;
                str = "sendEditMediaToMetaAiThread(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "sendEditMediaToMetaAiThread";
                break;
            case 60:
                cls = C4009M8g.class;
                str = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onMediaSentToMetaAIThread";
                break;
            case 61:
            case 62:
                cls = C4022M8t.class;
                str = "createImagineCreationBottomSheetComponent(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetContainerHolder;)Lcom/facebook/litho/Component;";
                i2 = 0;
                i3 = 1;
                str2 = "createImagineCreationBottomSheetComponent";
                break;
            case 63:
                cls = CanvasCreationViewModel.class;
                str = "handleCanvasEvent(Lcom/meta/metaai/imagine/canvas/viewmodel/CanvasEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleCanvasEvent";
                break;
            case 64:
                cls = CanvasCreationViewModel.class;
                str = "onPromptSubmitted(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPromptSubmitted";
                break;
            case 65:
                cls = CanvasIcebreakersViewModel.class;
                str = "handleCanvasIcebreakerEvent(Lcom/meta/metaai/imagine/canvas/viewmodel/CanvasIcebreakerEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleCanvasIcebreakerEvent";
                break;
            case 66:
                cls = CanvasIcebreakersViewModel.class;
                str = "shouldHideSuggestedOption(Ljava/lang/String;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "shouldHideSuggestedOption";
                break;
            case 67:
                cls = C1738LCj.class;
                str = "handleImagineEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleImagineEvent";
                break;
            case 68:
                cls = LD0.class;
                str = "onFlashRendered(Lcom/meta/metaai/imagine/service/model/EmuFlashGeneratedImage;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onFlashRendered";
                break;
            case 69:
                cls = C3968M6m.class;
                str = "onSelectedSuggestionsUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/util/Map;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSelectedSuggestionsUpdated";
                break;
            case 70:
                cls = C3968M6m.class;
                str = "onPromptToGenerateUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPromptToGenerateUpdated";
                break;
            case 71:
                cls = C3968M6m.class;
                str = "onReferenceImageUploaded$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onReferenceImageUploaded";
                break;
            case 72:
                cls = C4007M8e.class;
                str = "onCurrentMediaUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onCurrentMediaUpdated";
                break;
            case 73:
            case 74:
                cls = C1744LCw.class;
                str = "handleEditEvent(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleEditEvent";
                break;
            case 75:
                cls = C1744LCw.class;
                str = "onTextInputSubmitted(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onTextInputSubmitted";
                break;
            case 76:
                cls = LCo.class;
                str = "handleEditEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleEditEvent";
                break;
            case 77:
                cls = LCo.class;
                str = "onPositiveFeedbackClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPositiveFeedbackClicked";
                break;
            case 78:
                cls = LCo.class;
                str = "onNegativeFeedbackClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onNegativeFeedbackClicked";
                break;
            case 79:
                cls = LCo.class;
                str = "onSaveImageClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSaveImageClicked";
                break;
            case 80:
            case 83:
                cls = M6U.class;
                str = "onSwapMePermissionUpdated(Lcom/meta/metaai/imagine/model/MemuSwapMePermission;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSwapMePermissionUpdated";
                break;
            case 81:
            case 82:
                cls = M6U.class;
                str = "onSwapMePermissionConfirmClicked(Lcom/meta/metaai/imagine/model/MemuSwapMePermission;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSwapMePermissionConfirmClicked";
                break;
            case 84:
                cls = M6T.class;
                str = "handleMEmuOnboardingAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiAction;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleMEmuOnboardingAction";
                break;
            case 85:
                cls = M6U.class;
                str = "handleMEmuOnboardingAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiAction;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleMEmuOnboardingAction";
                break;
            case 86:
                cls = LDO.class;
                str = "onComposerTextChanged(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onComposerTextChanged";
                break;
            case 87:
                cls = LDO.class;
                str = "onAttachmentRemoved(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "onAttachmentRemoved";
                break;
            case 88:
                cls = LDO.class;
                str = "onPresetClick(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPresetClick";
                break;
            case 89:
            case 91:
            case 92:
                cls = C1743LCt.class;
                str = "handleEditEvent(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleEditEvent";
                break;
            case 90:
                cls = C1743LCt.class;
                str = "onRemixPromptSubmitted(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onRemixPromptSubmitted";
                break;
            case 93:
                cls = C1743LCt.class;
                str = "onFaceBoxTapped(Landroid/graphics/RectF;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onFaceBoxTapped";
                break;
            case 94:
                cls = C1743LCt.class;
                str = "onImageBitmapLoaded(Landroid/graphics/Bitmap;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onImageBitmapLoaded";
                break;
            case 95:
                cls = C1743LCt.class;
                str = "onTileSelected(Lcom/meta/metaai/imagine/unifiedintent/UnifiedIntentTile;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onTileSelected";
                break;
            case 96:
            case 97:
                cls = M8K.class;
                str = "openPromptPiecePreviewBottomSheet(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiece;)V";
                i2 = 0;
                i3 = 1;
                str2 = "openPromptPiecePreviewBottomSheet";
                break;
            case 98:
                cls = ImagineVideoViewModel.class;
                str = "getLoadingProgressSubtitle(F)Ljava/lang/CharSequence;";
                i2 = 0;
                i3 = 1;
                str2 = "getLoadingProgressSubtitle";
                break;
            case 99:
                cls = ImagineVideoViewModel.class;
                str = "onVideoProgressChanged(J)V";
                i2 = 0;
                i3 = 1;
                str2 = "onVideoProgressChanged";
                break;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                cls = ImagineVideoViewModel.class;
                str = "onPlayHeadUpdated(F)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPlayHeadUpdated";
                break;
            case 101:
                cls = ImagineVideoViewModel.class;
                str = "onPromptTextChanged(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPromptTextChanged";
                break;
            case 102:
                cls = ImagineVideoViewModel.class;
                str = "onSectionSelected(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiecesSection;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSectionSelected";
                break;
            case 103:
                cls = LDL.class;
                str = "onSubmitUserInput(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onSubmitUserInput";
                break;
            case 104:
                cls = MmD.class;
                str = "destroy(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiDismissReason;)V";
                i2 = 0;
                i3 = 1;
                str2 = "destroy";
                break;
            case 105:
                cls = MmD.class;
                str = "onScreenChanged(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onScreenChanged";
                break;
            case 106:
                cls = VoiceCardFragment.class;
                str = "openLinkInBrowser(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "openLinkInBrowser";
                break;
            default:
                cls = VoiceCardFragment.class;
                str = "confirmPermissions(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 1;
                str2 = "confirmPermissions";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:328:0x0835  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:400:0x0b3b A[PHI: r2
      0x0b3b: PHI (r2v90 com.meta.metaai.imagine.service.model.ImagineSuggestion) = 
      (r2v88 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v88 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v93 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v93 com.meta.metaai.imagine.service.model.ImagineSuggestion)
     binds: [B:396:0x0b1f, B:398:0x0b27, B:385:0x0ac4, B:387:0x0ad5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:418:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:717:0x1511  */
    /* JADX WARN: Code duplicated, block: B:724:0x1529  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v41 java.lang.Object, still in use, count: 2, list:
          (r6v41 java.lang.Object) from 0x03d6: PHI (r6 I:??) = (r6v38 java.lang.Object), (r6v41 java.lang.Object) binds: [B:137:0x03d9, B:760:0x03d6] A[DONT_GENERATE, DONT_INLINE]
          (r6v41 java.lang.Object) from 0x03cc: CHECK_CAST (X.Lcx) (r6v41 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r48) {
        /*
            Method dump skipped, instruction units count: 5756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIY.invoke(java.lang.Object):java.lang.Object");
    }
}
