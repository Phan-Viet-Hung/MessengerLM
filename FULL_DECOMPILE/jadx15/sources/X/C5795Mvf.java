package X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.arena.fragment.ArenaMarketBottomSheetFragment;

/* JADX INFO: renamed from: X.Mvf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5795Mvf implements 53F {
    public final /* synthetic */ LifecycleOwner A00;
    public final /* synthetic */ LithoView A01;
    public final /* synthetic */ ArenaMarketBottomSheetFragment A02;

    public C5795Mvf(LifecycleOwner lifecycleOwner, LithoView lithoView, ArenaMarketBottomSheetFragment arenaMarketBottomSheetFragment) {
        this.A01 = lithoView;
        this.A00 = lifecycleOwner;
        this.A02 = arenaMarketBottomSheetFragment;
    }

    public final void F3M() {
        this.A01.post(new NAN(this.A00, this.A02));
    }
}
