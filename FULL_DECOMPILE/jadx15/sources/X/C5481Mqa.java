package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Mqa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5481Mqa implements DefaultLifecycleObserver {
    public boolean A00;
    public final 0V3 A02 = C6566NMo.A06(99);
    public final 19I A01 = 19H.A00(16417);

    @NeverInline
    public C5481Mqa() {
    }

    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.A00 = false;
        ((3ET) this.A02.getValue()).A09();
    }

    public void onPause(LifecycleOwner lifecycleOwner) {
        ((3ET) this.A02.getValue()).A00 = true;
    }

    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.A00) {
            ((3ET) this.A02.getValue()).A0A();
        }
    }

    public void onStart(LifecycleOwner lifecycleOwner) {
        this.A00 = true;
    }

    public void onStop(LifecycleOwner lifecycleOwner) {
        this.A00 = false;
        ((3ET) this.A02.getValue()).A0C("CloseFriendsListSizeFetcher");
    }
}
