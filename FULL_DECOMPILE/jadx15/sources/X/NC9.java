package X;

import android.os.Bundle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC9 implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onCloseConnectionNote$1$onSuccess$1";
    public final /* synthetic */ UAF A00;
    public final /* synthetic */ MsgrNoteEntryPoint A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ 2lT A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ 2UQ A05;
    public final /* synthetic */ Note A06;
    public final /* synthetic */ User A07;

    public NC9(UAF uaf, MsgrNoteEntryPoint msgrNoteEntryPoint, 19I r3, 2lT r4, ThreadKey threadKey, 2UQ r6, Note note, User user) {
        this.A06 = note;
        this.A03 = r4;
        this.A05 = r6;
        this.A01 = msgrNoteEntryPoint;
        this.A00 = uaf;
        this.A04 = threadKey;
        this.A07 = user;
        this.A02 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    /* JADX WARN: Code duplicated, block: B:8:0x002b A[PHI: r17
      0x002b: PHI (r17v4 boolean) = (r17v0 boolean), (r17v5 boolean) binds: [B:7:0x0029, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:6:0x000e, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        Note note = this.A06;
        boolean z4 = note.A0Z;
        if (z4) {
            z = true;
            if (18k.A1Y(1nU.A01((1nU) 19I.A0F(this.A03.A08)), 72339605901348085L)) {
            }
        } else {
            z = false;
            if (note.A0W) {
                z = true;
                z2 = 18k.A1Y(1nU.A01((1nU) 19I.A0F(this.A03.A08)), 72339605901348085L);
            }
        }
        2UQ r3 = this.A05;
        MontageBucketPreview montageBucketPreview = r3.A03;
        if (montageBucketPreview != null) {
            19I.A0H(this.A03.A0E);
            4bI.A00(montageBucketPreview);
            z3 = true;
        } else {
            z3 = false;
        }
        2lT r1 = this.A03;
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.A01;
        8eU r19 = 2lT.A00(msgrNoteEntryPoint);
        UAF uaf = this.A00;
        1zm r25 = 1zm.A0V;
        FbUserSession fbUserSession = r1.A03;
        NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(null, r19, uaf, AjP.A00(r3, 5zX.A2B, 3n2.A01(r3)), r25, r3.C7E().A02, z3);
        if (z && !z2) {
            2lT.A0F(r1, this.A04, r3, (String) null);
            return;
        }
        19I r11 = this.A02;
        0MK r15 = r11.A00;
        4ax r24 = (4ax) r15.get();
        long j = note.A05;
        User user = this.A07;
        4ax.A06((2lG) null, r19, 2bM.A0p, uaf, 2bQ.A0X, 2qm.A09, r24, (Integer) null, r3.C7E().A02, j, 7Bs.A07(user), 0L, false, z3);
        if (z2) {
            0MK r14 = r1.A0M.A00;
            if (((2OW) r14.get()).A0M(fbUserSession, z4)) {
                boolean zA0C = ((2OW) r14.get()).A0C(fbUserSession);
                ThreadKey threadKey = this.A04;
                if (zA0C) {
                    8eU r7 = noteViewerDataModel.A02;
                    M1H m1h = new M1H();
                    m1h.A00 = noteViewerDataModel;
                    m1h.A01 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    StatusViewerBottomSheetFragment statusViewerBottomSheetFragmentA03 = StatusViewerBottomSheetFragment.A03(r7, threadKey, montageBucketPreview, note, null, m1h, user);
                    statusViewerBottomSheetFragmentA03.A04 = C1629L7w.A03(r1, 106);
                    0YG r0 = r1.A01;
                    MSG.A00(r0, statusViewerBottomSheetFragmentA03);
                    statusViewerBottomSheetFragmentA03.A24(r0);
                    return;
                }
                StatusViewerBottomSheet statusViewerBottomSheet = new StatusViewerBottomSheet();
                Bundle bundleA06 = 001.A06();
                0Da.A02(bundleA06, note, "note");
                AbstractC1603L6w.A11(bundleA06, user, threadKey, noteViewerDataModel, "user");
                if (montageBucketPreview != null) {
                    0Da.A02(bundleA06, montageBucketPreview, "montage_thread_info");
                }
                statusViewerBottomSheet.setArguments(bundleA06);
                statusViewerBottomSheet.A0A = C1629L7w.A03(r1, 107);
                statusViewerBottomSheet.A0B = C6614NOl.A03(r1, 101);
                0YG r2 = r1.A01;
                if (r2.A1W() || r2.A0B || r2.A0a("StatusViewerBottomSheet") != null) {
                    return;
                }
                statusViewerBottomSheet.A1L(r2, "StatusViewerBottomSheet");
                return;
            }
        }
        if (z) {
            2lT.A0F(r1, this.A04, r3, (String) null);
            return;
        }
        4ax.A09(msgrNoteEntryPoint, note.A0B, (4ax) r15.get(), Long.valueOf(j), 2, false, true);
        L9j l9jA03 = L9j.A03(this.A04, note, noteViewerDataModel, r3.A05, null, false);
        l9jA03.A0L = new NPP(4, r11, l9jA03, r1, r3);
        5KX r4 = r1.A04;
        if (r4.E4M()) {
            r4.FtW(l9jA03, 0Rv.A0j, L9j.__redex_internal_original_name);
        }
    }
}
