package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NKM extends ct3 implements fum {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NKM(Object obj, int i) {
        Class<NotesReactionsManager> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = C5069MgQ.class;
                str = "emitsPassIndex$fbandroid_libraries_bloks_stdlib_components_bk_components_shadereffect_bk_components_shadereffect(ILjava/lang/String;)Z";
                i2 = 0;
                i3 = 2;
                str2 = "emitsPassIndex";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = MessageRepliesBottomSheetFragment.class;
                str = "onReactionIconClicked(Ljava/lang/String;Landroid/view/View;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onReactionIconClicked";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = MessageRepliesBottomSheetFragment.class;
                str = "onMenuClicked(Ljava/lang/String;Landroid/view/View;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onMenuClicked";
                break;
            case 3:
                cls = MessageRepliesBottomSheetFragment.class;
                str = "onRetryReply(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onRetryReply";
                break;
            case 4:
                cls = FriendStatusViewerDelegate.class;
                str = "handleStatusElementLongClick(Lcom/facebook/presence/status/viewer/component/carousel/uimodel/StatusCarouselItemUiModel;Lcom/facebook/presence/status/data/model/StatusElementModel;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleStatusElementLongClick";
                break;
            case 5:
                cls = C5843MwR.class;
                str = "handleFocusedStatusChanged(Lcom/facebook/presence/status/viewer/component/carousel/uimodel/StatusCarouselItemUiModel;Lcom/facebook/presence/status/viewer/component/carousel/StatusCarouselFocusSource;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleFocusedStatusChanged";
                break;
            case 6:
                cls = NotesReactionsManager.class;
                str = "fetchSelfStatusReactions(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 2;
                str2 = "fetchSelfStatusReactions";
                break;
            case 7:
                cls = LDU.class;
                str = "selectAnswer(II)V";
                i2 = 0;
                i3 = 2;
                str2 = "selectAnswer";
                break;
            case 8:
            case 9:
                cls = C5266Mks.class;
                str = "reportException(Ljava/lang/Exception;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "reportException";
                break;
            case 10:
                cls = C5200Mjc.class;
                str = "parse(Ljava/lang/String;Lcom/meta/foa/session/FoaUserSession;)Llibraries/foa/products/unifiedresponse/core/models/UnifiedResponseModel$UnifiedResponseDataModel;";
                i2 = 0;
                i3 = 2;
                str2 = "parse";
                break;
            case 11:
                cls = LDY.class;
                str = "showSearchLinkSources(Ljava/lang/String;Ljava/util/List;)V";
                i2 = 0;
                i3 = 2;
                str2 = "showSearchLinkSources";
                break;
            case 12:
                cls = C3967M6l.class;
                str = "onMediaSelected$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;Ljava/util/Map;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onMediaSelected";
                break;
            case 13:
                cls = M8G.class;
                str = "openCameraRollClicked(Lcom/meta/foa/hostapp/mediapicker/MediaPickerType;Lcom/meta/metaai/imagine/canvas/model/CanvasIcebreakersNavigationState;)V";
                i2 = 0;
                i3 = 2;
                str2 = "openCameraRollClicked";
                break;
            case 14:
                cls = C3967M6l.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 15:
                cls = C4006M8d.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 16:
                cls = C4006M8d.class;
                str = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/lang/String;Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToResults";
                break;
            case 17:
                cls = M8H.class;
                str = "openCameraRollClicked(Lcom/meta/foa/hostapp/mediapicker/MediaPickerType;Lcom/meta/metaai/imagine/canvas/model/InspirationNavigationDestination;)V";
                i2 = 0;
                i3 = 2;
                str2 = "openCameraRollClicked";
                break;
            case 18:
                cls = C4022M8t.class;
                str = "showSavedToast(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "showSavedToast";
                break;
            case 19:
                cls = C1736LCh.class;
                str = "onImageClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageClicked";
                break;
            case 20:
                cls = C1736LCh.class;
                str = "onGeneratedMediaVisible(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onGeneratedMediaVisible";
                break;
            case 21:
                cls = C3968M6m.class;
                str = "onCurrentMediaUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onCurrentMediaUpdated";
                break;
            case 22:
                cls = C3968M6m.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;F)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToNegativeFeedback";
                break;
            case 23:
                cls = C3968M6m.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 24:
                cls = C4007M8e.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 25:
                cls = C4007M8e.class;
                str = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;F)V";
                i2 = 0;
                i3 = 2;
                str2 = "navToNegativeFeedback";
                break;
            case 26:
                cls = LCf.class;
                str = "onNegativeFeedbackOptionClicked(Lcom/meta/metaai/shared/feedback/model/FeedbackSource;Lcom/meta/metaai/shared/feedback/model/FeedbackSuggestionPreviewState;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onNegativeFeedbackOptionClicked";
                break;
            case 27:
                cls = LDO.class;
                str = "onPresetVisible(Ljava/lang/String;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onPresetVisible";
                break;
            case 28:
                cls = C3969M6n.class;
                str = "onImageSaved(ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onImageSaved";
                break;
            case 29:
                cls = ImagineVideoViewModel.class;
                str = "onTrimStartUpdated(FZ)V";
                i2 = 0;
                i3 = 2;
                str2 = "onTrimStartUpdated";
                break;
            case 30:
                cls = ImagineVideoViewModel.class;
                str = "onTrimEndUpdated(FZ)V";
                i2 = 0;
                i3 = 2;
                str2 = "onTrimEndUpdated";
                break;
            default:
                cls = C4015M8m.class;
                str = "handleMenuClick(Lcom/facebook/litho/ComponentContext;Lcom/meta/metaai/shared/litho/ui/tooltip/AnchorHandle;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleMenuClick";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:160:0x0410  */
    /* JADX WARN: Code duplicated, block: B:183:0x0536  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be A[RETURN] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4 {
        Object value;
        C4810Mc2 c4810Mc2;
        int iA00;
        long j;
        float f;
        Object value2;
        C5339Mmj c5339Mmj;
        Object value3;
        C4810Mc2 c4810Mc3;
        int iA01;
        long j2;
        float f2;
        Object value4;
        C5339Mmj c5339Mmj2;
        C4430MPf c4430MPf;
        5Jf r0;
        FeedbackMedia feedbackMedia;
        boolean z;
        String string;
        EnumC4097MBr enumC4097MBr;
        Context context;
        N5W n5w;
        List list;
        MPU mpu;
        Note note;
        JSONObject jSONObject;
        switch (this.$t) {
            case 0:
                int iA02 = 001.A00(obj);
                String str = (String) obj2;
                csz.A0o(str);
                19A r1 = C5069MgQ.A06;
                return Boolean.valueOf(iA02 > 0 && C5069MgQ.A0A.A09(str));
            case TonePalette.NEUTRAL /* 1 */:
                String str2 = (String) obj;
                View view = (View) obj2;
                csz.A0n(str2);
                csz.A0o(view);
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) ((ct1) this).receiver;
                MessageRepliesBottomSheetFragment.A0E(messageRepliesBottomSheetFragment, str2, false);
                MessageRepliesBottomSheetFragment.A06(view, messageRepliesBottomSheetFragment, str2, false);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str3 = (String) obj;
                View view2 = (View) obj2;
                boolean zA1S = 18m.A1S(str3, view2);
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment2 = (MessageRepliesBottomSheetFragment) ((ct1) this).receiver;
                MessageRepliesBottomSheetFragment.A0E(messageRepliesBottomSheetFragment2, str3, zA1S);
                MessageRepliesBottomSheetFragment.A06(view2, messageRepliesBottomSheetFragment2, str3, zA1S);
                break;
            case 3:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                csz.A0n(str4);
                csz.A0q(str5, 1);
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment3 = (MessageRepliesBottomSheetFragment) ((ct1) this).receiver;
                ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
                String str6 = BqJ.A00;
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment3).fbUserSession;
                String str7 = messageRepliesBottomSheetFragment3.A03;
                Long lA0A = str7 != null ? 39F.A0A(str7) : null;
                csz.A0n(fbUserSession);
                BqJ.A01(fbUserSession, lA0A, 39C.A03("reply_id", str4), 411);
                synchronized (messageRepliesBottomSheetFragment3.A0G) {
                    List list2 = messageRepliesBottomSheetFragment3.A04;
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj3 : list2) {
                        AbstractC1602L6v.A1T(((C2489Lcx) obj3).A06, obj3, str4, arrayListA0z);
                    }
                    messageRepliesBottomSheetFragment3.A04 = arrayListA0z;
                }
                MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment3);
                MessageRepliesBottomSheetFragment.A0B(messageRepliesBottomSheetFragment3, str5, str4);
                break;
            case 4:
                C2451LcI c2451LcI = (C2451LcI) obj;
                StatusElementModel.StatusMusicElementModel statusMusicElementModel = (StatusElementModel) obj2;
                csz.A0n(c2451LcI);
                csz.A0o(statusMusicElementModel);
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) ((ct1) this).receiver;
                if (statusMusicElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                    StatusElementModel.StatusMusicElementModel statusMusicElementModel2 = statusMusicElementModel;
                    if (statusMusicElementModel2.A0K) {
                        StatusViewerViewModel statusViewerViewModel = friendStatusViewerDelegate.A0N;
                        if (statusViewerViewModel == null) {
                            csz.A0x("statusViewerViewModel");
                            throw 0S4.createAndThrow();
                        }
                        NoteWithUserInfo noteWithUserInfoA06 = statusViewerViewModel.A06(c2451LcI.A02);
                        if (noteWithUserInfoA06 != null && (note = noteWithUserInfoA06.A00) != null) {
                            FriendStatusViewerDelegate.A09(note, statusMusicElementModel2, friendStatusViewerDelegate);
                        }
                    }
                }
                break;
            case 5:
                C2451LcI c2451LcI2 = (C2451LcI) obj;
                csz.A0n(c2451LcI2);
                csz.A0o(obj2);
                C5843MwR c5843MwR = (C5843MwR) ((ct1) this).receiver;
                java.util.Map map = c5843MwR.A0M;
                String str8 = c2451LcI2.A02;
                map.put(str8, obj2);
                StatusViewerViewModel statusViewerViewModel2 = c5843MwR.A0G;
                if (statusViewerViewModel2 == null) {
                    csz.A0x("statusViewerViewModel");
                    throw 0S4.createAndThrow();
                }
                csz.A0n(str8);
                Qm2 qm2 = (Qm2) statusViewerViewModel2.A0K.get(str8);
                if (qm2 != null) {
                    Iterator it = statusViewerViewModel2.A0A.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (!str8.equals(((Qm2) it.next()).A02)) {
                            i++;
                        } else if (i >= 0) {
                            C2503LdE c2503LdE = new C2503LdE(qm2.A02, i, null);
                            if (!c2503LdE.equals(statusViewerViewModel2.A08)) {
                                statusViewerViewModel2.A08 = c2503LdE;
                                StatusViewerViewModel.A04(statusViewerViewModel2, Collections.singletonList(qm2));
                                StatusViewerViewModel.A02(statusViewerViewModel2);
                            }
                        }
                    }
                }
                StatusViewerViewModel statusViewerViewModel3 = c5843MwR.A0G;
                if (statusViewerViewModel3 == null) {
                    csz.A0x("statusViewerViewModel");
                    throw 0S4.createAndThrow();
                }
                Qm2 qm3 = (Qm2) statusViewerViewModel3.A0K.get(str8);
                if (qm3 != null) {
                    C5843MwR.A04(qm3, c5843MwR);
                }
                break;
                break;
            case 6:
                return NotesReactionsManager.A01((NotesReactionsManager) ((ct1) this).receiver, (String) obj, (5Bx) obj2, true);
            case 7:
                int iA03 = 001.A00(obj);
                int iA04 = 001.A00(obj2);
                LDU ldu = (LDU) ((ct1) this).receiver;
                if (ldu.A09() && !ldu.A07() && !ldu.A06().A06 && (n5w = ldu.A07) != null && (list = n5w.A02) != null && (mpu = (MPU) QJb.A13(list, iA03)) != null && ldu.A0A.contains(Integer.valueOf(iA03)) && iA04 >= 0 && iA04 < mpu.A04.size()) {
                    C5280Ml7 c5280Ml7 = ldu.A01;
                    LcV lcV = ldu.A04;
                    String str9 = ldu.A08;
                    csz.A0q(lcV, 0);
                    if (iA03 >= 0) {
                        C5280Ml7.A01(c5280Ml7, lcV, new NMz(iA03, iA04, str9), false);
                    }
                }
                break;
            case 8:
                String str10 = (String) obj2;
                csz.A0o(str10);
                0sS.A0H("CdsContainerLauncher", str10, (Throwable) obj);
                break;
            case 9:
                String str11 = (String) obj2;
                csz.A0o(str11);
                0sS.A0H("CdsContainerLauncher", str11, (Throwable) obj);
                break;
            case 10:
                String str12 = (String) obj;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) obj2;
                csz.A0n(str12);
                csz.A0o(interfaceC6707NSb);
                try {
                    String strA12 = 4HW.A12(str12);
                    Object obj4 = null;
                    csz.A0q(strA12, 0);
                    if (strA12.startsWith("[")) {
                        JSONArray jSONArray = new JSONArray(strA12);
                        for (Object obj5 : 1qe.A0I(C1612L7f.A03(jSONArray, 120), QJb.A0h(1Zw.A0H(0, jSONArray.length())))) {
                            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj5).optJSONArray("sections");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                obj4 = obj5;
                                jSONObject = (JSONObject) obj4;
                                if (jSONObject == null) {
                                    return null;
                                }
                            }
                        }
                        jSONObject = (JSONObject) obj4;
                        if (jSONObject == null) {
                            return null;
                        }
                    } else {
                        if (!strA12.startsWith("{")) {
                            return null;
                        }
                        jSONObject = new JSONObject(strA12);
                    }
                    return new C5315MmI().A05(interfaceC6707NSb, new LM5(jSONObject), new C4818McA(null, MGN.A08, 0L, 0L, false, false));
                } catch (Exception e) {
                    0sS.A0I("MetaAiVoiceUnifiedResponseHelper", "Failed to parse unified response payload", e);
                    return null;
                }
            case 11:
                String strA0u = ANR.A0u(obj);
                ViewModel viewModel = (ViewModel) ((ct1) this).receiver;
                long j3 = LDY.A0w;
                1G9.A06(1vc.A00, new C6445NHa(obj2, viewModel, strA0u, null, 8), AbstractC1600L6t.A15(viewModel));
                break;
            case 12:
                List list3 = (List) obj;
                java.util.Map map2 = (java.util.Map) obj2;
                csz.A0n(list3);
                csz.A0o(map2);
                C3967M6l c3967M6l = (C3967M6l) ((ct1) this).receiver;
                Function1 function1 = c3967M6l.A04;
                if (function1 == null) {
                    csz.A0x("onResult");
                    throw 0S4.createAndThrow();
                }
                ArrayList arrayListA02 = 39B.A02(list3);
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayListA02.add(AbstractC4950MeK.A01((C4840McX) it2.next(), false));
                }
                AbstractC1601L6u.A1X(function1, new N33(arrayListA02, map2));
                if (AbstractC1600L6t.A0h(c3967M6l.A0B).A0b) {
                    c3967M6l.A0F();
                    C3916M4g c3916M4g = C3916M4g.A00;
                }
                c3967M6l.A0O(null);
                break;
                break;
            case 13:
                MBT mbt = (MBT) obj;
                csz.A0q(mbt, 0);
                Fragment fragment = (Fragment) ((ct1) this).receiver;
                C4008M8f c4008M8fA01 = C4008M8f.A01(fragment);
                NIY niyA13 = AbstractC1600L6t.A13(fragment, 47);
                if (c4008M8fA01.isAdded()) {
                    MT8.A00(c4008M8fA01.requireContext(), c4008M8fA01.A0F(), new CanvasCameraRollParams(mbt, null, 1, false), L89.A00(obj2, c4008M8fA01, niyA13, 78));
                }
                break;
            case 14:
                boolean zA1V = 001.A1V(obj);
                C3967M6l c3967M6l2 = (C3967M6l) ((ct1) this).receiver;
                C3967M6l.A02(c3967M6l2, C1612L7f.A03(c3967M6l2.requireContext(), zA1V ? 147 : 148));
                break;
            case 15:
                boolean zA1V2 = 001.A1V(obj);
                C4006M8d c4006M8d = (C4006M8d) ((ct1) this).receiver;
                View view3 = ((Fragment) c4006M8d).mView;
                if (view3 != null && (context = view3.getContext()) != null) {
                    C4006M8d.A02(c4006M8d, C1612L7f.A03(context, zA1V2 ? 151 : 152));
                }
                break;
            case 16:
                String str13 = (String) obj;
                ((C4006M8d) AbstractC1600L6t.A0z(str13, this)).A0R((ImagineGeneratedMedia) obj2, str13);
                break;
            case 17:
                MBT mbt2 = (MBT) obj;
                csz.A0q(mbt2, 0);
                Fragment fragment2 = (Fragment) ((ct1) this).receiver;
                C4009M8g c4009M8gA01 = C4009M8g.A01(fragment2);
                MT8.A00(c4009M8gA01.requireContext(), c4009M8gA01.A0F(), new CanvasCameraRollParams(mbt2, null, 1, false), L89.A00(obj2, c4009M8gA01, AbstractC1600L6t.A13(fragment2, 59), 79));
                break;
            case 18:
                boolean zA1V3 = 001.A1V(obj);
                C4022M8t c4022M8t = (C4022M8t) ((ct1) this).receiver;
                Context context2 = ((MmD) c4022M8t).A00;
                if (zA1V3) {
                    string = context2.getString(2132029408);
                    enumC4097MBr = EnumC4097MBr.Success;
                } else {
                    string = context2.getString(2132029406);
                    enumC4097MBr = EnumC4097MBr.Error;
                }
                C4022M8t.A02(enumC4097MBr, c4022M8t, string);
                break;
            case 19:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                int iA05 = 001.A00(obj2);
                csz.A0q(imagineGeneratedMedia, 0);
                C1736LCh c1736LCh = (C1736LCh) ((ct1) this).receiver;
                ImagineCreateParams imagineCreateParams = c1736LCh.A07;
                if (imagineCreateParams.A0Z || !AbstractC1601L6u.A1Z(imagineGeneratedMedia)) {
                    if (AbstractC5190Mia.A02(c1736LCh.A01, imagineCreateParams)) {
                        z = imagineGeneratedMedia.A01 == MGL.MEMU;
                    }
                    C5178MiL c5178MiL = c1736LCh.A02;
                    boolean z2 = imagineGeneratedMedia.A0M;
                    String str14 = imagineGeneratedMedia.A0C;
                    c5178MiL.A0E(z, "suggested", iA05, str14, z2);
                    c5178MiL.A0C("suggested", imagineGeneratedMedia.A0A, str14, imagineGeneratedMedia.A0D, imagineGeneratedMedia.A08, z, false);
                }
                c1736LCh.A0H.invoke(imagineGeneratedMedia);
                break;
            case 20:
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) obj;
                int iA0C = Dhh.A0C(obj2, imagineGeneratedMedia2);
                C1736LCh c1736LCh2 = (C1736LCh) ((ct1) this).receiver;
                C5213Mjp.A00(c1736LCh2.A03, "topical_result_tile_visible");
                C5310MmB c5310MmB = c1736LCh2.A04;
                String str15 = imagineGeneratedMedia2.A0C;
                c5310MmB.A07(str15);
                c1736LCh2.A02.A0A("suggested", null, imagineGeneratedMedia2.A0B, str15, imagineGeneratedMedia2.A0A, iA0C, 001.A1W(imagineGeneratedMedia2.A01, MGL.MEMU));
                break;
            case 21:
                boolean zA1V4 = 001.A1V(obj2);
                C3968M6m c3968M6m = (C3968M6m) ((ct1) this).receiver;
                c3968M6m.A01 = (ImagineGeneratedMedia) obj;
                c3968M6m.A07 = zA1V4;
                break;
            case 22:
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) obj;
                float fA02 = 18k.A02(obj2);
                csz.A0q(imagineGeneratedMedia3, 0);
                C3968M6m c3968M6m2 = (C3968M6m) ((ct1) this).receiver;
                MTE.A00(c3968M6m2.requireContext(), c3968M6m2.A0F(), new FeedbackBadResultParams(AbstractC1600L6t.A0j(c3968M6m2.A0E).A03, imagineGeneratedMedia3, fA02, false), C6556NMe.A02(c3968M6m2, 155));
                break;
            case 23:
                boolean zA1V5 = 001.A1V(obj);
                C3968M6m c3968M6m3 = (C3968M6m) ((ct1) this).receiver;
                C3968M6m.A03(c3968M6m3, C6613NOk.A04(c3968M6m3.requireContext(), zA1V5 ? 61 : 62));
                break;
            case 24:
                boolean zA1V6 = 001.A1V(obj);
                C4007M8e c4007M8e = (C4007M8e) ((ct1) this).receiver;
                C4007M8e.A03(c4007M8e, C6613NOk.A04(c4007M8e.requireContext(), zA1V6 ? 66 : 67));
                break;
            case 25:
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) obj;
                float fA03 = 18k.A02(obj2);
                C4007M8e c4007M8e2 = (C4007M8e) AbstractC1600L6t.A0z(imagineGeneratedMedia4, this);
                MTE.A00(c4007M8e2.requireContext(), c4007M8e2.A0F(), new FeedbackBadResultParams(AbstractC1600L6t.A0m(c4007M8e2.A0C).A04, imagineGeneratedMedia4, fA03, 001.A1W(c4007M8e2.A0K(), MEJ.ForceDarkMode)), C6556NMe.A02(c4007M8e2, 168));
                break;
            case 26:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj2;
                LCf lCf = (LCf) AbstractC1600L6t.A0z(obj, this);
                if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
                    lCf.A08.invoke();
                } else {
                    String str16 = feedbackMedia.A03;
                    String str17 = feedbackMedia.A04;
                    if (str16 == null || str17 == null) {
                        lCf.A08.invoke();
                    } else {
                        1G9.A07(new NHe(obj, lCf, str16, str17, null, 7), ViewModelKt.getViewModelScope(lCf));
                    }
                }
                break;
            case 27:
                String str18 = (String) obj;
                int iA0C2 = Dhh.A0C(obj2, str18);
                LDO ldo = (LDO) ((ct1) this).receiver;
                Yod yod = ((C5242MkQ) ldo.A09.getValue()).A02;
                if (yod != null && (c4430MPf = (C4430MPf) QJb.A13(yod, iA0C2)) != null) {
                    String str19 = c4430MPf.A02;
                    if (str18.equals(str19)) {
                        if (ldo.A05.add(str19)) {
                            NTZ ntz = ldo.A02.A01;
                            String str20 = c4430MPf.A02;
                            ntz.ECN("presets", str20, c4430MPf.A00, (c4430MPf.A05 ? EnumC4214MGh.A03 : EnumC4214MGh.A02).toString(), str20, iA0C2);
                        }
                        if (iA0C2 >= yod.size() - 4) {
                            String str21 = ldo.A04;
                            if (ldo.A0D && str21 != null && ((r0 = ldo.A06) == null || !r0.Dta())) {
                                ldo.A06 = 1G9.A05(new C6445NHa(ldo, str21, null, 11), ViewModelKt.getViewModelScope(ldo));
                            }
                        }
                    }
                }
                break;
            case 28:
                boolean zA1V7 = 001.A1V(obj);
                C3969M6n c3969M6n = (C3969M6n) ((ct1) this).receiver;
                Context context3 = c3969M6n.getContext();
                if (context3 != null) {
                    C3969M6n.A04(c3969M6n, C6612NOj.A03(context3, zA1V7 ? 3 : 4));
                }
                break;
            case 29:
                float fA04 = 18k.A02(obj);
                boolean zA1V8 = 001.A1V(obj2);
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) ((ct1) this).receiver;
                LCn lCnA00 = ImagineVideoViewModel.A00(imagineVideoViewModel);
                lCnA00.A0B = false;
                long jCeil = (long) Math.ceil(fA04 * lCnA00.A02);
                lCnA00.A01 = jCeil;
                long jA09 = 1Zw.A09(lCnA00.A00 - jCeil, lCnA00.A03);
                Yoq yoq = lCnA00.A09;
                do {
                    value3 = yoq.getValue();
                    c4810Mc3 = (C4810Mc2) value3;
                    iA01 = (int) AbstractC1602L6v.A00(jA09);
                    if (zA1V8) {
                        j2 = lCnA00.A01;
                        f2 = j2 / lCnA00.A02;
                    } else {
                        j2 = c4810Mc3.A03;
                        f2 = c4810Mc3.A01;
                    }
                } while (!yoq.AYl(value3, C4810Mc2.A00(c4810Mc3.A04, f2, c4810Mc3.A00, iA01, j2, c4810Mc3.A05)));
                Yoq yoq2 = imagineVideoViewModel.A0P;
                do {
                    value4 = yoq2.getValue();
                    c5339Mmj2 = (C5339Mmj) value4;
                } while (!yoq2.AYl(value4, C5339Mmj.A00(null, null, null, c5339Mmj2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 8191, 0L, zA1V8 ? false : c5339Mmj2.A0U, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                break;
            case 30:
                float fA05 = 18k.A02(obj);
                boolean zA1V9 = 001.A1V(obj2);
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) ((ct1) this).receiver;
                LCn lCnA01 = ImagineVideoViewModel.A00(imagineVideoViewModel2);
                long jFloor = (long) Math.floor(fA05 * lCnA01.A02);
                lCnA01.A00 = jFloor;
                long jA010 = 1Zw.A09(jFloor - lCnA01.A01, lCnA01.A03);
                Yoq yoq3 = lCnA01.A09;
                do {
                    value = yoq3.getValue();
                    c4810Mc2 = (C4810Mc2) value;
                    iA00 = (int) AbstractC1602L6v.A00(jA010);
                    if (zA1V9) {
                        j = lCnA01.A00;
                        f = j / lCnA01.A02;
                    } else {
                        j = c4810Mc2.A03;
                        f = c4810Mc2.A01;
                    }
                } while (!yoq3.AYl(value, C4810Mc2.A00(c4810Mc2.A04, f, c4810Mc2.A00, iA00, j, c4810Mc2.A05)));
                Yoq yoq4 = imagineVideoViewModel2.A0P;
                do {
                    value2 = yoq4.getValue();
                    c5339Mmj = (C5339Mmj) value2;
                } while (!yoq4.AYl(value2, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 8191, 0L, zA1V9 ? false : c5339Mmj.A0U, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                break;
            default:
                csz.A0n(obj);
                csz.A0o(obj2);
                C4015M8m c4015M8m = (C4015M8m) ((ct1) this).receiver;
                C4015M8m.A03(c4015M8m);
                LDQ ldq = c4015M8m.A01;
                if (ldq == null) {
                    csz.A0x("feedbackViewModel");
                    throw 0S4.createAndThrow();
                }
                ldq.A06(0Rv.A00, null, C6571NMt.A02(obj, obj2, c4015M8m, 126));
                break;
                break;
        }
        return Unit.INSTANCE;
    }
}
