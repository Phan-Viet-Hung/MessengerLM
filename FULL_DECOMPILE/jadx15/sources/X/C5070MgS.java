package X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5070MgS {
    public final 19I A00 = 19H.A00(82143);

    public static final 02y A00(0YG r4, C5070MgS c5070MgS) {
        02y r0;
        Fragment fragmentA0a = r4.A0a("StatusViewerBottomSheetFragment");
        if ((fragmentA0a instanceof 09m) && fragmentA0a != null) {
            return 02y.A00(fragmentA0a, r4);
        }
        for (Fragment fragment : HqC.A1B(r4)) {
            if (fragment.isAdded() && (r0 = A00(18l.A0E(fragment), c5070MgS)) != null) {
                return r0;
            }
        }
        return null;
    }

    public void A01(0YG r10, 8eU r11, UAF uaf, ThreadKey threadKey, Note note, NoteViewerDataModel noteViewerDataModel, C2470Lce c2470Lce, User user, Function0 function0, Function0 function1, Function1 function2, fum fumVar) {
        MIR m1i;
        18m.A1B(note, user, r11);
        if (noteViewerDataModel != null) {
            M1H m1h = new M1H();
            m1h.A00 = noteViewerDataModel;
            m1h.A01 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            m1i = m1h;
        } else {
            String str = note.A0I;
            if (str.length() == 0) {
                str = null;
            }
            m1i = new M1I(uaf, str, fumVar);
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragmentA03 = StatusViewerBottomSheetFragment.A03(r11, threadKey, null, note, c2470Lce, m1i, user);
        if (function0 != null) {
            statusViewerBottomSheetFragmentA03.A04 = function0;
        }
        if (function1 != null) {
            statusViewerBottomSheetFragmentA03.A03 = function1;
        }
        MSG.A00(r10, statusViewerBottomSheetFragmentA03);
        statusViewerBottomSheetFragmentA03.A24(r10);
    }
}
