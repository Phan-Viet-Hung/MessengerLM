package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mqf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5486Mqf implements LifecycleEventObserver {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ String A03;

    public C5486Mqf(Context context, FbUserSession fbUserSession, 2np r3, String str) {
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        csz.A0o(event);
        if (event == Lifecycle.Event.ON_RESUME && Fv7.A1a(this.A02)) {
            C3511LuG.A03(this.A00, this.A01, this.A03);
        }
    }
}
