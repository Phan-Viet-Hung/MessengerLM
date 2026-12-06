package X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;

/* JADX INFO: renamed from: X.KNo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0009KNo implements 4Zj {
    public final int $t;
    public final Object A00;

    public C0009KNo(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void EfZ(boolean z) throws 0S4 {
        if (this.$t == 0) {
            ((IyT) this.A00).A01.A01(z);
            return;
        }
        if (z) {
            return;
        }
        MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this.A00;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        InputMethodManager inputMethodManager = musicPickerBottomSheetFragment.A00;
        if (inputMethodManager == null) {
            csz.A0x("inputMethodManager");
        } else {
            LithoView lithoView = musicPickerBottomSheetFragment.A01;
            if (lithoView != null) {
                Fv7.A19(lithoView, inputMethodManager);
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }
}
