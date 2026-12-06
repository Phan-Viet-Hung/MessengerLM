package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;
import java.util.Iterator;

/* JADX INFO: renamed from: X.NAd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6302NAd implements Runnable {
    public static final String __redex_internal_original_name = "FriendStatusViewerDelegate$launchSingleMusicReshare$1";
    public final /* synthetic */ FragmentActivity A00;
    public final /* synthetic */ Note A01;

    public RunnableC6302NAd(FragmentActivity fragmentActivity, Note note) {
        this.A00 = fragmentActivity;
        this.A01 = note;
    }

    @Override // java.lang.Runnable
    public final void run() {
        190.A03(131450);
        Iterator it = this.A00.DCY().A0U.A0B().iterator();
        while (it.hasNext()) {
            View view = ((Fragment) it.next()).mView;
            if (view != null) {
                try {
                    C1791LFi.A0E(2C2.A00(view), new StatusComposerFragmentConfig(null, null, MsgrNoteEntryPoint.A08, this.A01, null, null, null, null, null, false, false, false, false, false));
                    break;
                } catch (IllegalStateException unused) {
                    continue;
                }
            }
        }
        return;
    }
}
