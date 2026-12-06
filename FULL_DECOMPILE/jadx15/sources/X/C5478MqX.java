package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MqX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5478MqX implements 0MS {
    public final int $t;
    public final Object A00;

    public C5478MqX(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:307:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x061c  */
    /* JADX WARN: Code duplicated, block: B:322:0x063b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void Eg0(String str, Bundle bundle) throws 0S4 {
        MDR mdrValueOf;
        Long lValueOf;
        Long lValueOf2;
        Object value;
        C4765MbI c4765MbI;
        Object value2;
        C5290Mle c5290Mle;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        StatusComposerViewModel statusComposerViewModelA06;
        String string;
        Integer num;
        RWS rws;
        boolean z;
        Integer num2;
        Integer num3;
        C5832MwG c5832MwG;
        C5832MwG c5832MwG2;
        C5836MwK c5836MwK;
        Integer num4;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        Parcelable.Creator creator5;
        Parcelable.Creator creator6;
        C2524Lds c2524LdsA03;
        C2524Lds c2524Lds;
        try {
            switch (this.$t) {
                case 0:
                    csz.A0o(bundle);
                    if (bundle.getBoolean(QJC.A00(18), false)) {
                        C1790LFh.A02((C1790LFh) this.A00);
                        return;
                    }
                    return;
                case TonePalette.NEUTRAL /* 1 */:
                    csz.A0n(str);
                    csz.A0o(bundle);
                    LFU.A01(bundle, (LFU) this.A00, str);
                    return;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    csz.A0n(str);
                    csz.A0o(bundle);
                    LFU.A01(bundle, (LFU) this.A00, str);
                    return;
                case 3:
                    csz.A0n(str);
                    csz.A0o(bundle);
                    LFS lfs = (LFS) this.A00;
                    if ("SelfConsumptionActionSheetFragment".equals(str)) {
                        C4703MaF c4703MaF = lfs.A00;
                        if (c4703MaF == null) {
                            csz.A0x("notePromptResponseSelfConsumptionController");
                            throw 0S4.createAndThrow();
                        }
                        c4703MaF.A0B.EXw();
                        return;
                    }
                    return;
                case 4:
                    csz.A0n(str);
                    csz.A0o(bundle);
                    LFX lfx = (LFX) this.A00;
                    if ("SelfConsumptionActionSheetFragment".equals(str)) {
                        lfx.A0K.EXw();
                        return;
                    }
                    return;
                case 5:
                    SelfStatusViewerBottomSheet selfStatusViewerBottomSheet = (SelfStatusViewerBottomSheet) this.A00;
                    1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                    selfStatusViewerBottomSheet.A0F.EXw();
                    return;
                case 6:
                    boolean zA1S = 18m.A1S(str, bundle);
                    NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                    switch (str.hashCode()) {
                        case -2143354731:
                            if (str.equals("music_notes_snippet_editor_result_key")) {
                                if (bundle.getBoolean("result_launch_picker", false)) {
                                    NotesCreationFragment.A0W(notesCreationFragment);
                                    return;
                                }
                                boolean z2 = bundle.getBoolean("result_user_deleted", false);
                                Parcelable parcelable = (Parcelable) 081.A01(bundle, Parcelable.class, "result_music_data");
                                Object objA0z = AbstractC1601L6u.A0z(MusicData.class);
                                if (!(objA0z instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0z) == null) {
                                    throw AbstractC1603L6w.A0i(MusicData.class);
                                }
                                MusicData musicData = (Parcelable) 0Da.A01(creator3, parcelable, MusicData.class);
                                if (musicData == null) {
                                    musicData = notesCreationFragment.A0G;
                                }
                                if (z2 || musicData == null) {
                                    NotesCreationFragment.A0N(notesCreationFragment);
                                    return;
                                }
                                long j = bundle.getLong("result_start_time_ms");
                                Parcelable parcelable2 = (Parcelable) 081.A01(bundle, Parcelable.class, "result_lyrics_entry");
                                Object objA0z2 = AbstractC1601L6u.A0z(LyricsEntry.class);
                                if (!(objA0z2 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) objA0z2) == null) {
                                    throw AbstractC1603L6w.A0i(LyricsEntry.class);
                                }
                                NotesCreationFragment.A0L((Parcelable) 0Da.A01(creator4, parcelable2, LyricsEntry.class), musicData, notesCreationFragment, j);
                                return;
                            }
                            return;
                        case -743981068:
                            if (str.equals("music_picker_result_key")) {
                                Parcelable parcelable3 = (Parcelable) 081.A01(bundle, Parcelable.class, "result_music_data");
                                Object objA0z3 = AbstractC1601L6u.A0z(MusicData.class);
                                if (!(objA0z3 instanceof Parcelable.Creator) || (creator5 = (Parcelable.Creator) objA0z3) == null) {
                                    throw AbstractC1603L6w.A0i(MusicData.class);
                                }
                                MusicData musicData2 = (Parcelable) 0Da.A01(creator5, parcelable3, MusicData.class);
                                if (musicData2 != null) {
                                    NotesCreationFragment.A0L(null, musicData2, notesCreationFragment, bundle.getLong("result_start_time_ms"));
                                    return;
                                }
                                return;
                            }
                            return;
                        case 5098587:
                            if (str.equals("NotesGIFSearchFragment")) {
                                Parcelable parcelable4 = (Parcelable) 081.A01(bundle, Parcelable.class, "result_gif");
                                Object objA0z4 = AbstractC1601L6u.A0z(GIFMetadata.class);
                                if (!(objA0z4 instanceof Parcelable.Creator) || (creator6 = (Parcelable.Creator) objA0z4) == null) {
                                    throw AbstractC1603L6w.A0i(GIFMetadata.class);
                                }
                                notesCreationFragment.A0A = (Parcelable) 0Da.A01(creator6, parcelable4, GIFMetadata.class);
                                notesCreationFragment.A0G = null;
                                notesCreationFragment.A0Q = null;
                                notesCreationFragment.A0E = null;
                                notesCreationFragment.A0T = null;
                                LithoView lithoView = notesCreationFragment.A07;
                                if (lithoView == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    APp.A0B(lithoView.A0B, notesCreationFragment.A14, (CharSequence) null);
                                    NotesCreationFragment.A0O(notesCreationFragment);
                                    C2524Lds c2524Lds2 = notesCreationFragment.A0D;
                                    if (c2524Lds2 != null) {
                                        c2524LdsA03 = C2524Lds.A03(c2524Lds2, null, null, null, null, null, 64511, false, false, false, false);
                                        NotesCreationFragment.A0K(c2524LdsA03, notesCreationFragment);
                                        return;
                                    }
                                    csz.A0x("viewDataModel");
                                }
                                throw 0S4.createAndThrow();
                            }
                            return;
                        case 1795032173:
                            if (str.equals("share_with_audience_request_key")) {
                                QSE qse = notesCreationFragment.A09;
                                if (qse != null) {
                                    qse.A07();
                                }
                                0MK r2 = notesCreationFragment.A10.A00;
                                r2.get();
                                AudienceSelection audienceSelection = (AudienceSelection) 081.A01(bundle, AudienceSelection.class, QJC.A00(199));
                                if (audienceSelection != null) {
                                    NotesCreationFragment.A0H(audienceSelection, notesCreationFragment);
                                    return;
                                }
                                r2.get();
                                if (bundle.getBoolean("share_with_audience_stored_selection_gone", false)) {
                                    NotesCreationFragment.A0P(notesCreationFragment);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2132282572:
                            if (str.equals("NotesPreferenceFragment")) {
                                NotesCreationFragment.A0S(notesCreationFragment);
                                if (NotesCreationFragment.A0e(notesCreationFragment)) {
                                    NotesCreationFragment.A0Q(notesCreationFragment);
                                    InputMethodManager inputMethodManager = notesCreationFragment.A02;
                                    if (inputMethodManager == null) {
                                        AbstractC1600L6t.A1G();
                                    } else {
                                        LithoView lithoView2 = notesCreationFragment.A07;
                                        if (lithoView2 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            inputMethodManager.showSoftInput(lithoView2, zA1S ? 1 : 0);
                                            c2524Lds = notesCreationFragment.A0D;
                                            if (c2524Lds == null) {
                                                c2524LdsA03 = C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, NotesCreationFragment.A0e(notesCreationFragment));
                                                NotesCreationFragment.A0K(c2524LdsA03, notesCreationFragment);
                                                return;
                                            }
                                            csz.A0x("viewDataModel");
                                        }
                                    }
                                } else {
                                    c2524Lds = notesCreationFragment.A0D;
                                    if (c2524Lds == null) {
                                        c2524LdsA03 = C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, NotesCreationFragment.A0e(notesCreationFragment));
                                        NotesCreationFragment.A0K(c2524LdsA03, notesCreationFragment);
                                        return;
                                    }
                                    csz.A0x("viewDataModel");
                                }
                                throw 0S4.createAndThrow();
                            }
                            return;
                        default:
                            return;
                    }
                case 7:
                case 8:
                case 13:
                case 14:
                default:
                    4HW.A1R(this.A00);
                    return;
                case 9:
                    csz.A0o(bundle);
                    Serializable serializable = bundle.getSerializable("notes_nux_result_type");
                    csz.A0t(serializable, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.model.NuxType");
                    Serializable serializable2 = bundle.getSerializable("notes_nux_result_action");
                    csz.A0t(serializable2, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.result.NotesNuxResultAction");
                    ((Fragment) this.A00).Esw((EnumC4131MDa) serializable, (EnumC4072MAs) serializable2);
                    return;
                case 10:
                    csz.A0q(bundle, 1);
                    4OV r1 = StatusVoiceRecorderSheetFragment.A03;
                    String string2 = bundle.getString("element");
                    if (string2 != null) {
                        4OV r3 = StatusVoiceRecorderSheetFragment.A03;
                        0V3[] r4 = StatusElementModel$StatusAudioElementModel.A06;
                        StatusElementModel statusElementModel = (StatusElementModel) r3.A00(string2, fV4.A00);
                        if (statusElementModel != null) {
                            C1791LFi c1791LFi = (C1791LFi) this.A00;
                            C1791LFi.A0d(c1791LFi, true);
                            C1791LFi.A06(c1791LFi).A0c(statusElementModel);
                            return;
                        }
                        return;
                    }
                    return;
                case 11:
                    csz.A0q(bundle, 1);
                    String string3 = bundle.getString("status_close_friends_picker_request_id");
                    if (string3 == null || (string = bundle.getString("status_close_friends_picker_outcome")) == null) {
                        return;
                    }
                    if (string.equals("SAVED")) {
                        num = 0Rv.A00;
                    } else if (string.equals(7Bq.A00(181))) {
                        num = 0Rv.A01;
                    } else if (string.equals("CANCELLED")) {
                        num = 0Rv.A0C;
                    } else if (string.equals("UNAVAILABLE")) {
                        num = 0Rv.A0N;
                    } else {
                        if (!string.equals("FAILED")) {
                            throw 001.A0O(string);
                        }
                        num = 0Rv.A0Y;
                    }
                    int iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue == 1) {
                            num4 = 0Rv.A01;
                        } else if (iIntValue != 2) {
                            num4 = iIntValue != 3 ? 0Rv.A0Y : 0Rv.A0N;
                        } else {
                            num4 = 0Rv.A0C;
                        }
                        rws = new RWS((Boolean) null, num4, (Integer) null, string3);
                    } else {
                        if (!bundle.containsKey("status_close_friends_picker_member_count") || !bundle.containsKey("status_close_friends_picker_was_list_created")) {
                            return;
                        }
                        rws = new RWS(Boolean.valueOf(bundle.getBoolean("status_close_friends_picker_was_list_created")), 0Rv.A00, Integer.valueOf(bundle.getInt("status_close_friends_picker_member_count")), string3);
                    }
                    C1791LFi c1791LFi2 = (C1791LFi) this.A00;
                    CallerContext callerContext = C1791LFi.A0x;
                    MYX myx = c1791LFi2.A0o;
                    InterfaceC6669NQo interfaceC6669NQo = myx.A01;
                    String str2 = (!(interfaceC6669NQo instanceof C5836MwK) || (c5836MwK = (C5836MwK) interfaceC6669NQo) == null) ? null : c5836MwK.A00;
                    String str3 = rws.A03;
                    boolean zAreEqual = csz.areEqual(str2, str3);
                    if (zAreEqual) {
                        myx.A01 = null;
                    }
                    C4321MKs c4321MKs = C1791LFi.A06(c1791LFi2).A04;
                    if (!str3.equals((c4321MKs == null || (c5832MwG2 = c4321MKs.A01) == null) ? null : c5832MwG2.A03)) {
                        C4692MZz c4692MZz = C1791LFi.A06(c1791LFi2).A0o;
                        Yoq yoq = c4692MZz.A03;
                        C2523Ldq c2523Ldq = (C2523Ldq) yoq.getValue();
                        NTO nto = c2523Ldq.A02;
                        Integer num5 = null;
                        if (str3.equals(nto != null ? nto.Csh() : null)) {
                            Integer num6 = rws.A02;
                            Integer num7 = 0Rv.A00;
                            if (num6 != num7 || (num2 = rws.A01) == null || num2.intValue() <= 0) {
                                z = false;
                            } else {
                                z = true;
                                num5 = 18m.A1V(rws.A00, true) ? num7 : 0Rv.A01;
                            }
                            c4692MZz.A02 = num5;
                            yoq.Fpa(C2523Ldq.A00(null, null, c2523Ldq, null, 927, 0L, z, false));
                            if (z) {
                                C1791LFi.A0P(c1791LFi2);
                            }
                        }
                        if (zAreEqual) {
                            statusComposerViewModelA06 = C1791LFi.A06(c1791LFi2);
                            statusComposerViewModelA06.A0W();
                            return;
                        }
                        return;
                    }
                    StatusComposerViewModel statusComposerViewModelA07 = C1791LFi.A06(c1791LFi2);
                    C4321MKs c4321MKs2 = statusComposerViewModelA07.A04;
                    if (str3.equals((c4321MKs2 == null || (c5832MwG = c4321MKs2.A01) == null) ? null : c5832MwG.A03)) {
                        statusComposerViewModelA07.A04 = null;
                        if (rws.A02 != 0Rv.A00 || (num3 = rws.A01) == null || num3.intValue() <= 0) {
                            c4321MKs2 = null;
                        }
                    } else {
                        c4321MKs2 = null;
                    }
                    Integer num8 = rws.A02;
                    if (num8 == 0Rv.A00) {
                        C1791LFi.A0P(c1791LFi2);
                    }
                    C1791LFi.A06(c1791LFi2).A0W();
                    if (c4321MKs2 == null) {
                        if (num8 == 0Rv.A0Y || num8 == 0Rv.A0N) {
                            Context context = c1791LFi2.A00;
                            if (context == null) {
                                AbstractC1600L6t.A1A();
                                throw 0S4.createAndThrow();
                            }
                            C1791LFi.A0c(c1791LFi2, context.getString(2132038389));
                            return;
                        }
                        return;
                    }
                    if (AbstractC1602L6v.A0k(c1791LFi2).A07) {
                        C1791LFi.A0I(NotesAudienceControlType.CLOSE_FRIENDS, c1791LFi2);
                    }
                    C2425Lbm c2425Lbm = c4321MKs2.A02;
                    C1791LFi.A0Y(c1791LFi2, c2425Lbm);
                    C1791LFi.A0Z(c1791LFi2, c2425Lbm, c4321MKs2.A00);
                    if (!c1791LFi2.isResumed()) {
                        C1791LFi.A06(c1791LFi2).A0X = true;
                        return;
                    } else {
                        AbstractC1603L6w.A19(c1791LFi2);
                        C1791LFi.A0O(c1791LFi2);
                        return;
                    }
                case 12:
                    boolean zA1S2 = 18m.A1S(str, bundle);
                    C1791LFi c1791LFi3 = (C1791LFi) this.A00;
                    CallerContext callerContext2 = C1791LFi.A0x;
                    19I.A0H(c1791LFi3.A0n);
                    if ("NotesPreferenceFragment".equals(str)) {
                        C1791LFi.A0R(c1791LFi3);
                        C1791LFi.A0Q(c1791LFi3);
                        statusComposerViewModelA06 = C1791LFi.A06(c1791LFi3);
                        statusComposerViewModelA06.A0W();
                        return;
                    }
                    0MK r5 = c1791LFi3.A0d.A00;
                    r5.get();
                    if (!"music_picker_result_key".equals(str)) {
                        r5.get();
                        if (!"music_notes_snippet_editor_result_key".equals(str)) {
                            if ("status_media_viewer_result_key".equals(str)) {
                                Parcelable parcelable5 = (Parcelable) 081.A01(bundle, Parcelable.class, "result_photo_element");
                                Object objA0z5 = AbstractC1601L6u.A0z(StatusElementModel.StatusPhotoElementModel.class);
                                if (!(objA0z5 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z5) == null) {
                                    throw AbstractC1603L6w.A0i(StatusElementModel.StatusPhotoElementModel.class);
                                }
                                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (Parcelable) 0Da.A01(creator2, parcelable5, StatusElementModel.StatusPhotoElementModel.class);
                                if (statusPhotoElementModel != null) {
                                    StatusComposerViewModel statusComposerViewModelA08 = C1791LFi.A06(c1791LFi3);
                                    1G9.A07(new NI8(statusPhotoElementModel, statusComposerViewModelA08, null, 3), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                }
                                C1791LFi.A06(c1791LFi3).A0d(null);
                                return;
                            }
                            if ("share_with_audience_request_key".equals(str)) {
                                if (c1791LFi3.A0L) {
                                    0V3 r6 = c1791LFi3.A0q;
                                    if (r6 == null) {
                                        throw 001.A0P();
                                    }
                                    ((QSE) r6.getValue()).A07();
                                }
                                0MK r7 = c1791LFi3.A0g.A00;
                                r7.get();
                                AudienceSelection audienceSelection2 = (AudienceSelection) 081.A01(bundle, AudienceSelection.class, QJC.A00(199));
                                if (audienceSelection2 != null) {
                                    C1791LFi.A0G(audienceSelection2, c1791LFi3);
                                    return;
                                }
                                r7.get();
                                if (bundle.getBoolean("share_with_audience_stored_selection_gone", false)) {
                                    C1791LFi.A06(c1791LFi3).A0a();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    r5.get();
                    if (bundle.getBoolean("result_launch_picker", false)) {
                        C1791LFi.A0U(c1791LFi3);
                        return;
                    }
                    r5.get();
                    Object objA0z6 = AbstractC1601L6u.A0z(MusicData.class);
                    if (!(objA0z6 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z6) == null) {
                        throw AbstractC1603L6w.A0i(MusicData.class);
                    }
                    MusicData musicDataA0G = Fv9.A0G(bundle, creator, MusicData.class, "result_music_data");
                    if (musicDataA0G == null) {
                        C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi3);
                        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0F;
                        String str4 = c5332MmcA0f.A02;
                        if (str4 != null) {
                            0K2 r8 = C5332Mmc.A01(c5332MmcA0f);
                            if (r8.isSampled()) {
                                AbstractC1602L6v.A1F(enumC4243MHs, r8, str4);
                                r8.A9w("exit_reason", "music_picker_cancelled");
                                r8.EAs();
                            }
                        }
                    } else {
                        long j2 = bundle.getLong("result_start_time_ms");
                        String str5 = musicDataA0G.A0C;
                        String str6 = musicDataA0G.A0B;
                        String str7 = musicDataA0G.A0A;
                        String str8 = musicDataA0G.A09;
                        boolean z3 = musicDataA0G.A0G;
                        String str9 = musicDataA0G.A05;
                        long j3 = musicDataA0G.A01;
                        boolean z4 = musicDataA0G.A0F;
                        0V3[] r9 = StatusElementModel.StatusMusicElementModel.A0L;
                        StatusElementModel.StatusMusicElementModel statusMusicElementModel = new StatusElementModel.StatusMusicElementModel(Boolean.valueOf(z3), Boolean.valueOf(z4), (Integer) null, Long.valueOf(j3), (Long) null, (String) null, str9, (String) null, str5, str6, str7, str8, (String) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, j2, zA1S2);
                        C5332Mmc.A07(EnumC4243MHs.A0U, AbstractC1601L6u.A0f(c1791LFi3));
                        StatusComposerViewModel statusComposerViewModelA09 = C1791LFi.A06(c1791LFi3);
                        1G9.A07(new NI2(statusComposerViewModelA09, statusMusicElementModel, (5Bx) null, zA1S2 ? 1 : 0), ViewModelKt.getViewModelScope(statusComposerViewModelA09));
                        C2524Lds c2524Lds3 = c1791LFi3.A09;
                        if (c2524Lds3 == null) {
                            AbstractC1600L6t.A1E();
                            throw 0S4.createAndThrow();
                        }
                        C1791LFi.A0H(C2524Lds.A03(c2524Lds3, null, null, null, null, null, 64511, false, false, false, false), c1791LFi3);
                    }
                    C1791LFi.A06(c1791LFi3).A0d(null);
                    return;
                case 15:
                    csz.A0o(bundle);
                    C5843MwR c5843MwR = (C5843MwR) this.A00;
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    C5843MwR.A08(c5843MwR, bundle.getString("server_status_id"));
                    return;
                case 16:
                    csz.A0o(bundle);
                    String string4 = bundle.getString("selected_emoji");
                    if (string4 != null) {
                        LDC ldc = ((M46) this.A00).A03;
                        if (ldc == null) {
                            AbstractC1600L6t.A1B();
                            throw 0S4.createAndThrow();
                        }
                        Yoq yoq2 = ldc.A06;
                        do {
                            value2 = yoq2.getValue();
                            c5290Mle = (C5290Mle) value2;
                        } while (!yoq2.AYl(value2, C5290Mle.A00(c5290Mle.A01, c5290Mle.A02, c5290Mle.A03, c5290Mle.A05, string4, c5290Mle.A00, c5290Mle.A06)));
                        return;
                    }
                    return;
                case 17:
                    csz.A0o(bundle);
                    String string5 = bundle.getString("topic_id");
                    if (string5 != null) {
                        String string6 = bundle.getString("cadence");
                        if (string6 != null) {
                            try {
                                mdrValueOf = MDR.valueOf(string6);
                                if (mdrValueOf == null) {
                                    mdrValueOf = MDR.DAILY;
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                        } else {
                            mdrValueOf = MDR.DAILY;
                        }
                        if (bundle.containsKey("delivery_time")) {
                            long j4 = bundle.getLong("delivery_time");
                            lValueOf = Long.valueOf(j4);
                            if (j4 == 0) {
                                lValueOf = null;
                            }
                        } else {
                            lValueOf = null;
                        }
                        if (bundle.containsKey("start_date_time")) {
                            long j5 = bundle.getLong("start_date_time");
                            lValueOf2 = Long.valueOf(j5);
                            if (j5 == 0) {
                                lValueOf2 = null;
                            }
                        } else {
                            lValueOf2 = null;
                        }
                        String string7 = bundle.getString("topic_name");
                        String string8 = bundle.getString("topic_emoji");
                        LDB ldb = ((M44) this.A00).A02;
                        if (ldb == null) {
                            AbstractC1600L6t.A1B();
                            throw 0S4.createAndThrow();
                        }
                        C5132MhW c5132MhW = new C5132MhW(mdrValueOf, lValueOf, lValueOf2, QJZ.A00);
                        Yoq yoq3 = ldb.A05;
                        do {
                            value = yoq3.getValue();
                            C4765MbI c4765MbI2 = (C4765MbI) value;
                            List<MO0> list = c4765MbI2.A00;
                            ArrayList arrayListA02 = 39B.A02(list);
                            for (MO0 mo0 : list) {
                                C4821McD c4821McD = mo0.A00;
                                String str10 = c4821McD.A02;
                                if (string5.equals(str10)) {
                                    C4821McD c4821McD2 = new C4821McD(c4821McD.A00, str10, string7 == null ? c4821McD.A05 : string7, c4821McD.A03, string8 == null ? c4821McD.A01 : string8, c4821McD.A04, c4821McD.A06);
                                    mo0 = new MO0();
                                    mo0.A00 = c4821McD2;
                                    mo0.A01 = c5132MhW;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                arrayListA02.add(mo0);
                            }
                            boolean z5 = c4765MbI2.A01;
                            c4765MbI = new C4765MbI();
                            c4765MbI.A00 = arrayListA02;
                            c4765MbI.A01 = z5;
                        } while (!AbstractC1600L6t.A1a(value, c4765MbI, yoq3));
                        return;
                    }
                    return;
                case 18:
                    C3909M3z.A01((C3909M3z) this.A00).A00(null);
                    return;
                case 19:
                case 20:
                    ViewModel viewModel = (ViewModel) ((C3903M3t) this.A00).A00.getValue();
                    NIF.A07(viewModel, ViewModelKt.getViewModelScope(viewModel), 87);
                    return;
            }
        } catch (IllegalArgumentException unused2) {
        }
    }
}
