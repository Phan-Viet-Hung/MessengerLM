package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.messenger.intents.StatusShareIntentHandler;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NBF implements Runnable {
    public static final String __redex_internal_original_name = "StatusShareIntentHandler$$ExternalSyntheticLambda0";
    public final /* synthetic */ StatusShareIntentHandler A00;
    public final /* synthetic */ ArrayList A01;
    public final /* synthetic */ boolean A02;

    public /* synthetic */ NBF(StatusShareIntentHandler statusShareIntentHandler, ArrayList arrayList, boolean z) {
        this.A00 = statusShareIntentHandler;
        this.A01 = arrayList;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatusShareIntentHandler statusShareIntentHandler = this.A00;
        ArrayList arrayList = this.A01;
        boolean z = this.A02;
        if (statusShareIntentHandler.isFinishing() || statusShareIntentHandler.isDestroyed()) {
            return;
        }
        if (statusShareIntentHandler.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (!arrayList.isEmpty()) {
                if (z) {
                    Toast.makeText((Context) statusShareIntentHandler, 2132031434, 0).show();
                }
                View viewA04 = HqA.A04(statusShareIntentHandler);
                viewA04.getClass();
                statusShareIntentHandler.A00 = 1j4.A00((ViewGroup) viewA04, statusShareIntentHandler.DCY(), (4EQ) null);
                C1791LFi.A0E(statusShareIntentHandler.A00, new StatusComposerFragmentConfig(null, null, MsgrNoteEntryPoint.A01, null, null, "PHOTOS_APP_SHARE", null, null, arrayList, false, true, false, false, false));
                return;
            }
            Toast.makeText((Context) statusShareIntentHandler, 2132024443, 0).show();
        }
        statusShareIntentHandler.finish();
    }
}
