package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.ui.consumption.self.NotesFullScreenSelfConsumptionFragment$deleteNote$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.consumption.self.SelfConsumptionActionSheetFragment;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mvz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5815Mvz implements Ho8 {
    public final int $t;
    public final Object A00;

    public C5815Mvz(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void ELy() {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        String strA01;
        SelfConsumptionActionSheetFragment selfConsumptionActionSheetFragment;
        Fragment fragment;
        0YG childFragmentManager;
        String str;
        switch (this.$t) {
            case 0:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putInt("delete_action_label_res", 2132033232);
                bundleA06.putString("server_status_id", null);
                selfConsumptionActionSheetFragment.setArguments(bundleA06);
                fragment = c4703MaF.A01;
                childFragmentManager = 18l.A0E(fragment);
                str = "SelfConsumptionActionSheetFragment";
                if (childFragmentManager.A0a("SelfConsumptionActionSheetFragment") != null) {
                    return;
                }
                selfConsumptionActionSheetFragment.A1L(childFragmentManager, str);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                fragment = (Fragment) this.A00;
                selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
                Bundle bundleA07 = 001.A06();
                bundleA07.putInt("delete_action_label_res", 2132022387);
                bundleA07.putString("server_status_id", null);
                selfConsumptionActionSheetFragment.setArguments(bundleA07);
                childFragmentManager = 18l.A0E(fragment);
                str = "SelfConsumptionActionSheetFragment";
                if (childFragmentManager.A0a("SelfConsumptionActionSheetFragment") != null) {
                    return;
                }
                selfConsumptionActionSheetFragment.A1L(childFragmentManager, str);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                statusViewerBottomSheetFragment = (Fragment) this.A00;
                1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                strA01 = null;
                selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
                Bundle bundleA08 = 001.A06();
                bundleA08.putInt("delete_action_label_res", 2132022387);
                bundleA08.putString("server_status_id", strA01);
                selfConsumptionActionSheetFragment.setArguments(bundleA08);
                childFragmentManager = statusViewerBottomSheetFragment.getChildFragmentManager();
                str = "SelfConsumptionActionSheetFragment";
                selfConsumptionActionSheetFragment.A1L(childFragmentManager, str);
                return;
            case 3:
                return;
            default:
                C5843MwR c5843MwR = (C5843MwR) this.A00;
                statusViewerBottomSheetFragment = c5843MwR.A0F;
                if (statusViewerBottomSheetFragment != null) {
                    StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
                    strA01 = null;
                    if (statusViewerViewModel == null) {
                        csz.A0x("statusViewerViewModel");
                        throw 0S4.createAndThrow();
                    }
                    if (statusViewerViewModel.A0N.getValue() != null && (strA01 = C5843MwR.A01(c5843MwR)) == null) {
                        return;
                    }
                    selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
                    Bundle bundleA09 = 001.A06();
                    bundleA09.putInt("delete_action_label_res", 2132022387);
                    bundleA09.putString("server_status_id", strA01);
                    selfConsumptionActionSheetFragment.setArguments(bundleA09);
                    childFragmentManager = statusViewerBottomSheetFragment.getChildFragmentManager();
                    str = "SelfConsumptionActionSheetFragment";
                    selfConsumptionActionSheetFragment.A1L(childFragmentManager, str);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void EMP() {
        09m r4;
        Function0 function0A02;
        C2426Lbn c2426LbnBXI;
        Qm2 qm2;
        String str;
        switch (this.$t) {
            case 0:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                c4703MaF.A0I = false;
                c4703MaF.A0G.invoke();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX lfx = (LFX) this.A00;
                lfx.A0C = false;
                4ax r1 = lfx.A05;
                if (r1 == null) {
                    AbstractC1600L6t.A1C();
                    throw 0S4.createAndThrow();
                }
                r1.A0T((Long) null);
                LFX.A03(lfx);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r4 = (SelfStatusViewerBottomSheet) this.A00;
                1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                fum fumVar = r4.A0D;
                if (fumVar != null) {
                    Note note = r4.A05;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                    } else {
                        User user = r4.A07;
                        if (user != null) {
                            NoteWithUserInfo noteWithUserInfo = new NoteWithUserInfo(note, user);
                            r4.A1O();
                            fumVar.invoke(noteWithUserInfo, r4.A09);
                            return;
                        }
                        csz.A0x("user");
                    }
                    throw 0S4.createAndThrow();
                }
                r4.A1O();
                return;
            case 3:
                throw 0S4.createAndThrow();
            default:
                C5843MwR c5843MwR = (C5843MwR) this.A00;
                4ax r2 = c5843MwR.A09;
                if (r2 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    Note note2 = c5843MwR.A07;
                    if (note2 != null) {
                        r2.A0T(Long.valueOf(note2.A05));
                        r4 = c5843MwR.A0F;
                        if (r4 != null) {
                            fum fumVar2 = c5843MwR.A0R;
                            if (fumVar2 != null) {
                                StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
                                if (statusViewerViewModel == null) {
                                    csz.A0x("statusViewerViewModel");
                                } else if (statusViewerViewModel.A0N.getValue() != null) {
                                    StatusViewerViewModel statusViewerViewModel2 = c5843MwR.A0G;
                                    if (statusViewerViewModel2 == null) {
                                        csz.A0x("statusViewerViewModel");
                                    } else {
                                        NSN nsn = (NSN) statusViewerViewModel2.A0N.getValue();
                                        if (nsn == null || (c2426LbnBXI = nsn.BXI()) == null || (qm2 = c2426LbnBXI.A01) == null || (str = qm2.A02) == null) {
                                            return;
                                        }
                                        StatusViewerViewModel statusViewerViewModel3 = c5843MwR.A0G;
                                        if (statusViewerViewModel3 != null) {
                                            Qm2 qm3 = (Qm2) statusViewerViewModel3.A0K.get(str);
                                            if (qm3 == null || qm3.A00() == null) {
                                                return;
                                            }
                                            NoteWithUserInfo noteWithUserInfo2 = qm3.A00;
                                            String str2 = noteWithUserInfo2.A00.A0I;
                                            String str3 = str2.length() != 0 ? str2 : null;
                                            MKJ mkj = new MKJ();
                                            mkj.A00 = noteWithUserInfo2;
                                            mkj.A01 = str3;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            function0A02 = C1664L9f.A03(fumVar2, mkj, 59);
                                            r4.A25(function0A02);
                                            return;
                                        }
                                        csz.A0x("statusViewerViewModel");
                                    }
                                } else {
                                    Note note3 = c5843MwR.A07;
                                    if (note3 == null) {
                                        AbstractC1600L6t.A19();
                                    } else {
                                        User user2 = c5843MwR.A0I;
                                        if (user2 != null) {
                                            function0A02 = C6571NMt.A02(new NoteWithUserInfo(note3, user2), fumVar2, c5843MwR, 63);
                                            r4.A25(function0A02);
                                            return;
                                        }
                                        csz.A0x("user");
                                    }
                                }
                            }
                            r4.A1O();
                            return;
                        }
                        return;
                    }
                    AbstractC1600L6t.A19();
                }
                throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EXw() throws 0S4 {
        switch (this.$t) {
            case 0:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                190.A03(82008);
                HvU hvUA03 = 7lj.A03(c4703MaF.A00, c4703MaF.A08);
                hvUA03.A0L(2132033231);
                hvUA03.A03(2132033233);
                hvUA03.A0F(DialogInterfaceOnClickListenerC5380MnQ.A00, 2132033298);
                DialogInterfaceOnClickListenerC5390Mna.A00(hvUA03, c4703MaF, 8, 2132033232);
                Fv4.A12(hvUA03);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX lfx = (LFX) this.A00;
                4ax r0 = lfx.A05;
                if (r0 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    r0.A0S((Long) null);
                    4ae r5 = lfx.A04;
                    if (r5 == null) {
                        csz.A0x("notesDeletionLatencyQPLLogger");
                    } else if (lfx.A00 == null) {
                        18k.A1I();
                    } else {
                        4ae.A00(r5).markerStart(913377048, false);
                        18l.A1N(r5.A00);
                        4ae.A00(r5).markerAnnotate(913377048, 18j.A00(109), (18k.A1Y(1B2.A06(), 72339876476555697L) ? 0Rv.A01 : 0Rv.A00).intValue() != 0 ? "GraphQL" : "MSYS");
                        Note note = lfx.A03;
                        if (note == null) {
                            AbstractC1600L6t.A19();
                        } else {
                            if (note.A05 <= 0) {
                                Context context = lfx.getContext();
                                if (context != null) {
                                    190.A03(213720);
                                    AbstractC1600L6t.A1I(context, 2132038410);
                                    return;
                                }
                                return;
                            }
                            1G9.A06(new NotesFullScreenSelfConsumptionFragment$deleteNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NID(note, lfx, (5Bx) null, 3), 1EX.A08());
                            5KX r1 = lfx.A01;
                            if (r1 == null) {
                                csz.A0x("contentViewManager");
                            } else {
                                if (!r1.E4M()) {
                                    return;
                                }
                                LFX.A02(lfx);
                                4ae r2 = lfx.A04;
                                if (r2 != null) {
                                    4ae.A00(r2).markerPoint(913377048, "self_note_screen_closed");
                                    return;
                                }
                                csz.A0x("notesDeletionLatencyQPLLogger");
                            }
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                SelfStatusViewerBottomSheet.A03((SelfStatusViewerBottomSheet) this.A00);
                return;
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Ect() throws 0S4 {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        switch (this.$t) {
            case 0:
                ((C4703MaF) this.A00).A01(null);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX lfx = (LFX) this.A00;
                LFX.A02(lfx);
                Note note = lfx.A03;
                if (note == null) {
                    return;
                }
                4ax r13 = lfx.A05;
                if (r13 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    GDF gdf = lfx.A06;
                    if (gdf == null) {
                        csz.A0x("consumptionViewDataModel");
                    } else {
                        8eU r8 = gdf.A03;
                        Integer num = gdf.A0A;
                        UAF uaf = gdf.A04;
                        boolean z = gdf.A0C;
                        long j = note.A05;
                        long jA0H = AbstractC1602L6v.A0H(gdf);
                        Note note2 = lfx.A03;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else {
                            long j2 = note2.A02;
                            2bM r9 = 2bM.A0B;
                            2bQ r11 = 2bQ.A07;
                            2lG r7 = 2lG.A0U;
                            GDF gdf2 = lfx.A06;
                            if (gdf2 != null) {
                                4ax.A05(r7, r8, r9, uaf, r11, gdf2.A00(), r13, (C2407LbU) null, num, (Long) null, gdf2.A00, j, jA0H, j2, z, gdf2.A0B, true);
                                return;
                            }
                            csz.A0x("consumptionViewDataModel");
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                statusViewerBottomSheetFragment = (09m) this.A00;
                statusViewerBottomSheetFragment.A1O();
                return;
            case 3:
                LFV lfv = (LFV) this.A00;
                5KX r0 = lfv.A01;
                if (r0 == null) {
                    csz.A0x("contentViewManager");
                } else {
                    if (!r0.E4M()) {
                        return;
                    }
                    FragmentActivity activity = lfv.getActivity();
                    Integer num2 = lfv.A05;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        lfv.A05 = null;
                        if (activity != null) {
                            activity.setRequestedOrientation(iIntValue);
                        }
                    }
                    5KX r1 = lfv.A01;
                    if (r1 != null) {
                        r1.FUk(LFV.__redex_internal_original_name);
                        Function0 function0 = lfv.A08;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        return;
                    }
                    csz.A0x("contentViewManager");
                }
                break;
            default:
                statusViewerBottomSheetFragment = ((C5843MwR) this.A00).A0F;
                if (statusViewerBottomSheetFragment == null) {
                    return;
                }
                statusViewerBottomSheetFragment.A1O();
                return;
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Ehe(User user) throws 0S4 {
        switch (this.$t) {
            case 0:
                csz.A0n(user);
                C4703MaF.A00((C4703MaF) this.A00, user);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(user);
                LFX lfx = (LFX) this.A00;
                LFX.A02(lfx);
                LFX.A04(lfx, user);
                Note note = lfx.A03;
                if (note != null) {
                    4ax r13 = lfx.A05;
                    if (r13 == null) {
                        AbstractC1600L6t.A1C();
                    } else {
                        GDF gdf = lfx.A06;
                        if (gdf == null) {
                            csz.A0x("consumptionViewDataModel");
                        } else {
                            8eU r8 = gdf.A03;
                            Integer num = gdf.A0A;
                            UAF uaf = gdf.A04;
                            boolean z = gdf.A0C;
                            long j = note.A05;
                            long jA0H = AbstractC1602L6v.A0H(gdf);
                            Note note2 = lfx.A03;
                            if (note2 == null) {
                                csz.A0x("note");
                            } else {
                                long j2 = note2.A02;
                                2bM r9 = 2bM.A0B;
                                2bQ r11 = 2bQ.A16;
                                GDF gdf2 = lfx.A06;
                                if (gdf2 != null) {
                                    4ax.A05((2lG) null, r8, r9, uaf, r11, gdf2.A00(), r13, (C2407LbU) null, num, (Long) null, gdf2.A00, j, jA0H, j2, z, gdf2.A0B, true);
                                    return;
                                }
                                csz.A0x("consumptionViewDataModel");
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                return;
            default:
                return;
        }
    }

    public void Ejb() {
        switch (this.$t) {
            case 0:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                c4703MaF.A0I = true;
                c4703MaF.A0G.invoke();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                LFX lfx = (LFX) this.A00;
                lfx.A0C = true;
                LFX.A03(lfx);
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Ela(User user) throws 0S4 {
        switch (this.$t) {
            case 0:
                C4703MaF.A00((C4703MaF) this.A00, user);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX.A04((LFX) this.A00, user);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                throw 0S4.createAndThrow();
            case 3:
                LFV.A03((LFV) this.A00, user);
                return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Elb(User user) throws 0S4 {
        switch (this.$t) {
            case 0:
                C4703MaF.A00((C4703MaF) this.A00, user);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX.A04((LFX) this.A00, user);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                throw 0S4.createAndThrow();
            case 3:
                LFV.A03((LFV) this.A00, user);
                return;
        }
    }

    public void F0q() {
        Function0 function0;
        switch (this.$t) {
            case 0:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                5KX r3 = c4703MaF.A05;
                if (r3.E4M()) {
                    c4703MaF.A01(null);
                    NotePrompt notePrompt = c4703MaF.A09.A02;
                    NoteViewerDataModel noteViewerDataModel = c4703MaF.A0A;
                    boolean z = c4703MaF.A0H;
                    csz.A0f(notePrompt);
                    csz.A0g(noteViewerDataModel);
                    r3.FtW(C1786LFd.A01(notePrompt, noteViewerDataModel, z), 0Rv.A0j, "PromptResponseCreationFragment");
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                LFX lfx = (LFX) this.A00;
                4ax r1 = lfx.A05;
                if (r1 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    4ax.A0B(r1, 5);
                    5KX r0 = lfx.A01;
                    if (r0 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r0.E4M()) {
                            return;
                        }
                        lfx.A0B = false;
                        LFX.A02(lfx);
                        InterfaceC0780KpV interfaceC0780KpV = (InterfaceC0780KpV) 19I.A0F(lfx.A0I);
                        FbUserSession fbUserSession = lfx.A00;
                        if (fbUserSession == null) {
                            18k.A1I();
                        } else {
                            5KX r5 = lfx.A01;
                            if (r5 != null) {
                                interfaceC0780KpV.E8K(null, 8eU.A0G, MsgrNoteEntryPoint.A01, fbUserSession, r5, null, null);
                                return;
                            }
                            csz.A0x("contentViewManager");
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                SelfStatusViewerBottomSheet selfStatusViewerBottomSheet = (SelfStatusViewerBottomSheet) this.A00;
                1cg r2 = BaseMigBottomSheetDialogFragment.A00;
                Function0 function1 = selfStatusViewerBottomSheet.A0B;
                if (function1 != null) {
                    selfStatusViewerBottomSheet.A1O();
                    function1.invoke();
                    return;
                }
                return;
            case 3:
                break;
            default:
                C5843MwR c5843MwR = (C5843MwR) this.A00;
                4ax r4 = c5843MwR.A09;
                if (r4 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    4ax.A0B(r4, 5);
                    2bM r6 = 2bM.A0A;
                    2bQ r7 = 2bQ.A07;
                    2lG r8 = 2lG.A0c;
                    Note note = c5843MwR.A07;
                    if (note != null) {
                        C5843MwR.A02(r8, r6, r7, c5843MwR, note.A05);
                        C5326MmW c5326MmW = c5843MwR.A0E;
                        if (c5326MmW != null) {
                            c5326MmW.A0C("open_status_composer_tap");
                        }
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = c5843MwR.A0F;
                        if (statusViewerBottomSheetFragment == null || (function0 = statusViewerBottomSheetFragment.A04) == null) {
                            return;
                        }
                        statusViewerBottomSheetFragment.A25(function0);
                        return;
                    }
                    AbstractC1600L6t.A19();
                }
                break;
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void FCd(MotionEvent motionEvent) throws 0S4 {
        Nhb nhb;
        switch (this.$t) {
            case 0:
                nhb = ((C4703MaF) this.A00).A07;
                if (nhb == null) {
                    csz.A0x("swipeGestureController");
                    throw 0S4.createAndThrow();
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                nhb = ((LFX) this.A00).A02;
                if (nhb == null) {
                    csz.A0x("swipeGestureController");
                    throw 0S4.createAndThrow();
                }
                break;
            default:
                throw 0S4.createAndThrow();
        }
        nhb.A02(motionEvent);
    }
}
