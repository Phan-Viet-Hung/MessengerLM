package X;

import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0567Kkk extends Vuw implements Function0 {
    public final /* synthetic */ AddYoursParticipationViewerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0567Kkk(AddYoursParticipationViewerFragment addYoursParticipationViewerFragment) {
        super(0);
        this.this$0 = addYoursParticipationViewerFragment;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = ((Fragment) this.this$0).mArguments;
        if (i >= 33) {
            if (bundle != null) {
                return bundle.getParcelable("REQUEST_LOGGER_DATA", MessengerStoryViewerLoggerData.class);
            }
        } else if (bundle != null) {
            return bundle.getParcelable("REQUEST_LOGGER_DATA");
        }
        return null;
    }
}
