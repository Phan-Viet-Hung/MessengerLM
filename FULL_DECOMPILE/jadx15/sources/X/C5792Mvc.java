package X;

import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2p.awareness.PaymentAwarenessActivity;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.settings.audiencepicker.NotesAudiencePickerFragment$notesAudiencePickerListener$1$onApplyButtonClicked$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.Mvc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5792Mvc implements Q9h {
    public final int $t;
    public final Object A00;

    public C5792Mvc(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void onClick(View view) throws 0S4 {
        Function0 function0;
        int i;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(view);
                5nA r1 = ((C2994Llu) this.A00).A02;
                if (r1 != null) {
                    1R7 r0 = new 1R7();
                    r0.A00 = view;
                    r1.A00(r0);
                    return;
                }
                return;
            case 3:
                csz.A0n(view);
                C2997Llx c2997Llx = (C2997Llx) this.A00;
                c2997Llx.A04.invoke(3L);
                MLU mlu = c2997Llx.A01;
                UtS utS = mlu.A03;
                MigColorScheme migColorScheme = mlu.A04;
                T7o t7oA01 = utS.A01(view, migColorScheme);
                for (C2406LbT c2406LbT : mlu.A05) {
                    MenuItem menuItemAdd = ((XOG) t7oA01).A04.add(c2406LbT.A00);
                    menuItemAdd.setIcon(Fv5.A08(c2406LbT.A01, mlu.A01, migColorScheme));
                    menuItemAdd.setOnMenuItemClickListener(new KAC(c2406LbT, mlu, 5));
                }
                t7oA01.A00();
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = mlu.A02.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                LDP ldpA0d = AbstractC1601L6u.A0d(metaAiThreadSummaryBottomSheet);
                5ru.A00((5ru) 18k.A0q(ldpA0d.A0D), (Long) null, ldpA0d.A0A, 7L);
                t7oA01.A01();
                return;
            case 4:
                function0 = ((C3628LwA) this.A00).A0B;
                break;
            case 5:
                function0 = ((C3628LwA) this.A00).A09;
                break;
            case 6:
                function0 = ((C3628LwA) this.A00).A0D;
                break;
            case 7:
                function0 = ((C3628LwA) this.A00).A0C;
                break;
            case 8:
                LFK lfk = ((C4619MWt) this.A00).A00;
                PaymentAwarenessActivity activity = lfk.getActivity();
                if (activity != null) {
                    0e7.A09(lfk.requireContext(), activity.A00);
                    activity.finish();
                    return;
                }
                return;
            case 9:
                C3328LrI c3328LrI = (C3328LrI) this.A00;
                long j = C3328LrI.A04;
                C4623MWx c4623MWx = c3328LrI.A02;
                ImmutableList.Builder builder = ImmutableList.builder();
                C1789LFg c1789LFg = c4623MWx.A00;
                int i2 = C1789LFg.A0K;
                Nsm nsm = c1789LFg.A04;
                if (nsm != null) {
                    ImmutableSet immutableSetA1j = nsm.A1j();
                    DPY dpyA0V = 18l.A0V(immutableSetA1j);
                    while (dpyA0V.hasNext()) {
                        builder.add(Long.valueOf(((ThreadKey) dpyA0V.next()).A12()));
                    }
                    NotesAudienceControlType notesAudienceControlType = c1789LFg.A09;
                    if (notesAudienceControlType == null) {
                        csz.A0x("selectedOptionTag");
                        throw 0S4.createAndThrow();
                    }
                    NotesAudienceListType notesAudienceListType = notesAudienceControlType == NotesAudienceControlType.CUSTOM ? NotesAudienceListType.ALLOWLIST : NotesAudienceListType.BLOCKLIST;
                    NotesAudienceListType notesAudienceListType2 = NotesAudienceListType.ALLOWLIST;
                    4aA r2 = c1789LFg.A06;
                    if (notesAudienceListType == notesAudienceListType2) {
                        if (r2 == null) {
                            csz.A0x("notesCreationLogger");
                            throw 0S4.createAndThrow();
                        }
                        i = 7;
                    } else {
                        if (r2 == null) {
                            csz.A0x("notesCreationLogger");
                            throw 0S4.createAndThrow();
                        }
                        i = 15;
                    }
                    r2.A07(i);
                    8iT r3 = c1789LFg.A0A;
                    if (r3 == null) {
                        csz.A0x("notesSharedPreferences");
                        throw 0S4.createAndThrow();
                    }
                    r3.A05(notesAudienceListType, immutableSetA1j.size());
                    1G9.A06(new NotesAudiencePickerFragment$notesAudiencePickerListener$1$onApplyButtonClicked$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NI9(notesAudienceListType, immutableSetA1j, 393.A00(builder), c1789LFg, null, 13), LifecycleOwnerKt.getLifecycleScope(c1789LFg));
                    return;
                }
                return;
            case 10:
                Fv3.A1W(this.A00);
                return;
            case 11:
                C1790LFh c1790LFh = ((Iyw) this.A00).A09.A00;
                4aA r4 = c1790LFh.A07;
                if (r4 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r4.A07(5);
                4aA r6 = c1790LFh.A07;
                if (r6 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                if (c1790LFh.A06 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                r6.A08((MHY) null, 2lG.A0l, c1790LFh.A04, (JH0) null, c1790LFh.A05, c1790LFh.A0D);
                NotesAudienceControlType notesAudienceControlType2 = c1790LFh.A09;
                if (notesAudienceControlType2 == null) {
                    csz.A0x("selectedAudienceOptionTag");
                    throw 0S4.createAndThrow();
                }
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = c1790LFh.A0A;
                if (notesCreationScreenInfoManager == null) {
                    AbstractC1600L6t.A18();
                    throw 0S4.createAndThrow();
                }
                notesCreationScreenInfoManager.A04(notesAudienceControlType2);
                8iT r5 = c1790LFh.A0B;
                if (r5 == null) {
                    csz.A0x("notesSharedPreferences");
                    throw 0S4.createAndThrow();
                }
                int i3 = c1790LFh.A01;
                5jn r7 = 8iT.A00(r5).edit();
                r7.FOt(1Dn.A02(8iT.A02, r5.A00.A00), i3);
                r7.commit();
                C1790LFh.A01(c1790LFh);
                return;
            case 12:
                C4672MYu c4672MYu = (C4672MYu) ((C5814Mvy) ((C3082LnK) this.A00).A05).A00;
                5KX r8 = c4672MYu.A04;
                if (r8.E4M()) {
                    4ax r9 = (4ax) 19I.A0F(c4672MYu.A05);
                    NotePrompt notePrompt = c4672MYu.A06;
                    r9.A0G(notePrompt.A03, AbstractC1603L6w.A08(notePrompt.A06));
                    NoteViewerDataModel noteViewerDataModel = c4672MYu.A07;
                    boolean z = c4672MYu.A09;
                    csz.A0g(noteViewerDataModel);
                    r8.FtW(C1786LFd.A01(notePrompt, noteViewerDataModel, z), 0Rv.A0j, "PromptResponseCreationFragment");
                    return;
                }
                return;
            case 13:
                ((C3120Lnw) this.A00).A02.F5Y();
                return;
            case 14:
                function0 = ((C4774MbR) this.A00).A02;
                if (function0 == null) {
                    return;
                }
                break;
            default:
                C3451LtH c3451LtH = (C3451LtH) this.A00;
                MQP mqp = c3451LtH.A04;
                7HZ r10 = 7HZ.A05;
                mqp.A02(r10);
                ((H8j) 18k.A0n(c3451LtH.A02)).A00(r10, c3451LtH.A01);
                return;
        }
        function0.invoke();
    }
}
