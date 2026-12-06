package X;

import android.content.Intent;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawMessagingConsentController;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLX extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLX(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A03 = obj3;
        this.A04 = str;
        this.A02 = obj2;
        this.A05 = z;
        this.A00 = obj;
        this.A01 = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:75:0x008d A[SYNTHETIC] */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        InterfaceC6668NQn interfaceC6668NQn;
        NotesAudienceControlType notesAudienceControlType;
        Integer num;
        Function0 function0;
        Object obj2;
        String str;
        switch (this.$t) {
            case 0:
                if (((UlA) this.A03).A01(this.A04, ((TaH) this.A02).A03) && this.A05 && (obj = this.A00) != null) {
                    1G9.A06(1EX.A01(), new VYv(obj, (5Bx) null, 7), 1EX.A08());
                }
                MobiClawMessagingConsentController.A04((Function0) this.A01, new Skl(44));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                String str2 = this.A04;
                if (str2 == null || !this.A05) {
                    return null;
                }
                return new NP3(this.A01, this.A03, this.A02, this.A00, str2, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2lT r2 = (2lT) this.A03;
                if (((2OW) 19I.A0F(r2.A0M)).A0C(r2.A03)) {
                    NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A01;
                    Note note = noteWithUserInfo.A00;
                    User user = noteWithUserInfo.A01;
                    8eU r5 = 8eU.A0G;
                    String str3 = this.A04;
                    boolean z = this.A05;
                    UAF uaf = (UAF) this.A02;
                    MontageBucketPreview montageBucketPreview = (MontageBucketPreview) this.A00;
                    StatusViewerBottomSheetFragment statusViewerBottomSheetFragmentA03 = StatusViewerBottomSheetFragment.A03(r5, null, montageBucketPreview, note, null, new M1I(null, str3, new C6621NOs(uaf, r2, montageBucketPreview, z)), user);
                    statusViewerBottomSheetFragmentA03.A04 = C1629L7w.A03(r2, 104);
                    0YG r0 = r2.A01;
                    MSG.A00(r0, statusViewerBottomSheetFragmentA03);
                    statusViewerBottomSheetFragmentA03.A24(r0);
                } else {
                    1cg r1 = BaseMigBottomSheetDialogFragment.A00;
                    NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) this.A01;
                    Note note2 = noteWithUserInfo2.A00;
                    User user2 = noteWithUserInfo2.A01;
                    Serializable serializable = 8eU.A0G;
                    String str4 = this.A04;
                    boolean z2 = this.A05;
                    UAF uaf2 = (UAF) this.A02;
                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) this.A00;
                    C6621NOs c6621NOs = new C6621NOs(uaf2, r2, montageBucketPreview2, z2);
                    csz.A0n(note2);
                    csz.A0o(user2);
                    SelfStatusViewerBottomSheet selfStatusViewerBottomSheet = new SelfStatusViewerBottomSheet();
                    Bundle bundleA06 = 001.A06();
                    0Da.A02(bundleA06, note2, "note");
                    0Da.A02(bundleA06, user2, "user");
                    bundleA06.putSerializable("entry_point", serializable);
                    bundleA06.putString("audience_text", str4);
                    if (montageBucketPreview2 != null) {
                        0Da.A02(bundleA06, montageBucketPreview2, "montage_thread_info");
                    }
                    selfStatusViewerBottomSheet.setArguments(bundleA06);
                    selfStatusViewerBottomSheet.A0D = c6621NOs;
                    selfStatusViewerBottomSheet.A0B = C1629L7w.A03(r2, 105);
                    selfStatusViewerBottomSheet.A0C = C6614NOl.A03(r2, 100);
                    0YG r3 = r2.A01;
                    if (!r3.A1W() && !r3.A0B && r3.A0a("SelfStatusViewerBottomSheet") == null) {
                        selfStatusViewerBottomSheet.A1L(r3, "SelfStatusViewerBottomSheet");
                    }
                }
                break;
            case 3:
                emp empVar = (emp) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Intent intent = (Intent) this.A01;
                dSC dsc = (dSC) this.A02;
                String str5 = this.A04;
                csz.A0p(str5);
                dxV dxv = dxV.A0s;
                boolean z3 = this.A05;
                dsc.A09(dxV.A0L, str5, false);
                emp.A02(empVar).A01(intent, fbUserSession, str5, emp.A06(intent, dxv, z3));
                break;
            case 4:
                List<MLC> list = (List) this.A00;
                Function0 function1 = (Function0) this.A02;
                Object obj3 = this.A01;
                boolean z4 = this.A05;
                ArrayList arrayListA02 = 39B.A02(list);
                for (MLC mlc : list) {
                    NotesAudienceControlType notesAudienceControlType2 = mlc.A02;
                    String str6 = mlc.A03;
                    NQN nqn = mlc.A01;
                    if (nqn != null) {
                        C5834MwI c5834MwI = new C5834MwI();
                        c5834MwI.A00 = nqn;
                        obj2 = c5834MwI;
                    } else {
                        ady adyVar = mlc.A00;
                        if (adyVar != null) {
                            C5835MwJ c5835MwJ = new C5835MwJ();
                            c5835MwJ.A00 = adyVar;
                            obj2 = c5835MwJ;
                        } else {
                            interfaceC6668NQn = null;
                        }
                        notesAudienceControlType = NotesAudienceControlType.CLOSE_FRIENDS;
                        if (notesAudienceControlType2 != notesAudienceControlType || notesAudienceControlType2 == NotesAudienceControlType.CUSTOM) {
                            num = 0Rv.A01;
                        } else {
                            num = 0Rv.A00;
                        }
                        C1664L9f c1664L9fA03 = C1664L9f.A03(obj3, mlc, 55);
                        if (z4) {
                            function0 = function1;
                            if (notesAudienceControlType2 != notesAudienceControlType) {
                                function0 = null;
                            }
                        } else {
                            function0 = null;
                        }
                        Integer num2 = 0Rv.A00;
                        arrayListA02.add(new C4674MYw(interfaceC6668NQn, num2, num, num2, notesAudienceControlType2, str6, str6, c1664L9fA03, function0, true));
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC6668NQn = (InterfaceC6668NQn) obj2;
                    notesAudienceControlType = NotesAudienceControlType.CLOSE_FRIENDS;
                    if (notesAudienceControlType2 != notesAudienceControlType) {
                        num = 0Rv.A01;
                    } else {
                        num = 0Rv.A01;
                    }
                    C1664L9f c1664L9fA04 = C1664L9f.A03(obj3, mlc, 55);
                    if (z4) {
                        function0 = function1;
                        if (notesAudienceControlType2 != notesAudienceControlType) {
                            function0 = null;
                        }
                    } else {
                        function0 = null;
                    }
                    Integer num3 = 0Rv.A00;
                    arrayListA02.add(new C4674MYw(interfaceC6668NQn, num3, num, num3, notesAudienceControlType2, str6, str6, c1664L9fA04, function0, true));
                }
                C4979Men c4979Men = C4979Men.A00;
                String str7 = this.A04;
                Integer num4 = 0Rv.A0C;
                return QJb.A1E(new C4674MYw(null, num4, num4, 0Rv.A01, c4979Men, str7, str7, (Function0) this.A03, null, true), arrayListA02);
            default:
                C3109Lnl c3109Lnl = (C3109Lnl) this.A03;
                if (c3109Lnl.A00 >= 7Br.A08(this.A02) - 2 && !((MEK) this.A01).A00() && this.A05 && (str = this.A04) != null && str.length() > 0) {
                    c3109Lnl.A04.invoke(((M4I) this.A00).A00);
                }
                return C6567NMp.A00(83);
        }
        return Unit.INSTANCE;
    }
}
