package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8D extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "StudyQuizContentFragment";

    public static final LDU A02(M8D m8d) {
        Fragment fragment = ((Fragment) m8d).mParentFragment;
        csz.A0t(fragment, "null cannot be cast to non-null type com.facebook.xapp.messaging.message.quizstate.host.StudyQuizLauncherFragment");
        return (LDU) ((M8S) fragment).A03.getValue();
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        NIA.A02(view, this, Fv4.A09(this), 11);
    }
}
