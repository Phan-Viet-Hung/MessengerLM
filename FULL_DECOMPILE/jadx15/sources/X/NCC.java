package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$run$$inlined$CoroutineExceptionHandler$1;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCC implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1";
    public final /* synthetic */ UAF A00;
    public final /* synthetic */ MsgrNoteEntryPoint A01;
    public final /* synthetic */ 2lT A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ 7Gy A04;
    public final /* synthetic */ Note A05;
    public final /* synthetic */ 0Jy A06;
    public final /* synthetic */ User A07;
    public final /* synthetic */ boolean A08;

    public NCC(UAF uaf, MsgrNoteEntryPoint msgrNoteEntryPoint, 2lT r3, ThreadKey threadKey, 7Gy r5, Note note, 0Jy r7, User user, boolean z) {
        this.A08 = z;
        this.A05 = note;
        this.A07 = user;
        this.A06 = r7;
        this.A01 = msgrNoteEntryPoint;
        this.A04 = r5;
        this.A02 = r3;
        this.A00 = uaf;
        this.A03 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A08;
        String strA00 = 18j.A00(13);
        if (z) {
            Note note = this.A05;
            long j = note.A05;
            String str = this.A07.A18;
            boolean z2 = note.A0Z;
            StringBuilder sbA0t = 18l.A0t("NotesConsumptionLaunchTrace stage=ui_entry note=", j);
            sbA0t.append(" user=");
            sbA0t.append(str);
            0sS.A0F(strA00, 18n.A0Y(000.A00(186), sbA0t, z2));
        }
        0Jy r14 = this.A06;
        4ax r17 = (4ax) r14.get();
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.A01;
        Note note2 = this.A05;
        long j2 = note2.A05;
        4ax.A09(msgrNoteEntryPoint, note2.A0B, r17, Long.valueOf(j2), 2, false, true);
        7Gy r4 = this.A04;
        MontageBucketPreview montageBucketPreview = r4.A08;
        boolean z3 = false;
        if (montageBucketPreview != null) {
            19I.A0H(this.A02.A0E);
            4bI.A00(montageBucketPreview);
            z3 = true;
        }
        4ax r21 = (4ax) r14.get();
        2lT r1 = this.A02;
        8eU r16 = 2lT.A00(msgrNoteEntryPoint);
        UAF uaf = this.A00;
        User user = this.A07;
        4ax.A06((2lG) null, r16, 2bM.A0p, uaf, 2bQ.A0X, 2qm.A09, r21, (Integer) null, r4.C7E().A02, j2, 7Bs.A07(user), 0L, false, z3);
        0MK r9 = r1.A0M.A00;
        2OW r11 = (2OW) r9.get();
        FbUserSession fbUserSession = r1.A03;
        if (!r11.A0M(fbUserSession, note2.A0Z)) {
            if (7MZ.A00(note2)) {
                2lT.A0B(r1);
                if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                    if (z) {
                        0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_branch_selected");
                    }
                    1G9.A06(new FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$run$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new C1622L7p(uaf, msgrNoteEntryPoint, r1, this.A03, r4, note2, r14, null, z, z3), LifecycleOwnerKt.getLifecycleScope(r1.A02));
                    return;
                }
            }
            if (z) {
                0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=standalone_branch_selected");
            }
            1zm r22 = r4.A0A.DIK();
            csz.A0a(r22);
            L9j l9jA03 = L9j.A03(this.A03, note2, new NoteViewerDataModel(null, r16, uaf, AjP.A00(r4, 5zX.A2B, 3n2.A00(r4)), r22, r4.C7E().A02, z3), user, null, false);
            l9jA03.A0L = new NPP(6, r14, l9jA03, r1, r4);
            if (z) {
                0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=standalone_launch_check");
            }
            5KX r5 = r1.A04;
            if (r5.E4M()) {
                if (z) {
                    0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=standalone_launch_accepted");
                }
                r5.FtW(l9jA03, 0Rv.A0j, L9j.__redex_internal_original_name);
                if (!z) {
                    return;
                } else {
                    0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=standalone_show_returned");
                }
            } else if (!z) {
                return;
            }
            0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=standalone_launch_check_finished");
            return;
        }
        if (z) {
            0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=status_selected");
        }
        1zm r19 = r4.A0A.DIK();
        csz.A0a(r19);
        NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(null, r16, uaf, AjP.A00(r4, 5zX.A2B, 3n2.A00(r4)), r19, r4.C7E().A02, z3);
        if (((2OW) r9.get()).A0C(fbUserSession)) {
            ThreadKey threadKey = this.A03;
            8eU r3 = noteViewerDataModel.A02;
            M1H m1h = new M1H();
            m1h.A00 = noteViewerDataModel;
            m1h.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragmentA03 = StatusViewerBottomSheetFragment.A03(r3, threadKey, montageBucketPreview, note2, null, m1h, user);
            statusViewerBottomSheetFragmentA03.A04 = C1629L7w.A03(r1, 108);
            0YG r0 = r1.A01;
            MSG.A00(r0, statusViewerBottomSheetFragmentA03);
            statusViewerBottomSheetFragmentA03.A24(r0);
            return;
        }
        ThreadKey threadKey2 = this.A03;
        StatusViewerBottomSheet statusViewerBottomSheet = new StatusViewerBottomSheet();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, note2, "note");
        AbstractC1603L6w.A11(bundleA06, user, threadKey2, noteViewerDataModel, "user");
        if (montageBucketPreview != null) {
            0Da.A02(bundleA06, montageBucketPreview, "montage_thread_info");
        }
        statusViewerBottomSheet.setArguments(bundleA06);
        statusViewerBottomSheet.A0A = C1629L7w.A03(r1, 109);
        statusViewerBottomSheet.A0B = C6614NOl.A03(r1, 102);
        0YG r2 = r1.A01;
        if (r2.A1W() || r2.A0B || r2.A0a("StatusViewerBottomSheet") != null) {
            return;
        }
        statusViewerBottomSheet.A1L(r2, "StatusViewerBottomSheet");
    }
}
