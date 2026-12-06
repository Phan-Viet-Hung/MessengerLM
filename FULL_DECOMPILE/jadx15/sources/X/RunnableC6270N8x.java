package X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;
import java.io.Serializable;

/* JADX INFO: renamed from: X.N8x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6270N8x implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$openMusicPicker$1";
    public final /* synthetic */ C1791LFi A00;

    public RunnableC6270N8x(C1791LFi c1791LFi) {
        this.A00 = c1791LFi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        C1791LFi c1791LFi = this.A00;
        CallerContext callerContext = C1791LFi.A0x;
        19I.A0H(c1791LFi.A0d);
        if (c1791LFi.A06 == null) {
            18k.A1I();
        } else {
            StatusComposerFragmentConfig statusComposerFragmentConfig = c1791LFi.A0C;
            if (statusComposerFragmentConfig != null) {
                Serializable serializable = statusComposerFragmentConfig.A01;
                Serializable serializable2 = statusComposerFragmentConfig.A00;
                1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                6Do r7 = new 6Do(4);
                L75 l75A04 = L75.A04(137);
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = new MusicPickerBottomSheetFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putLong("arg_snippet_duration_ms", 30000L);
                bundleA06.putSerializable("arg_original_entrypoint", serializable);
                bundleA06.putSerializable("arg_action_context_button_entrypoint", serializable2);
                bundleA06.putInt("arg_product", 5);
                musicPickerBottomSheetFragment.setArguments(bundleA06);
                musicPickerBottomSheetFragment.A08 = r7;
                musicPickerBottomSheetFragment.A07 = l75A04;
                musicPickerBottomSheetFragment.A23(18l.A0E(c1791LFi));
                return;
            }
            csz.A0x("config");
        }
        throw 0S4.createAndThrow();
    }
}
