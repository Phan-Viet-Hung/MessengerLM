package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.msys.thread.arena.fragment.ArenaMarketBottomSheetFragment;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAN implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketBottomSheetFragment$subscribeToColorSchemeUpdates$observer$1$1";
    public final /* synthetic */ LifecycleOwner A00;
    public final /* synthetic */ ArenaMarketBottomSheetFragment A01;

    public NAN(LifecycleOwner lifecycleOwner, ArenaMarketBottomSheetFragment arenaMarketBottomSheetFragment) {
        this.A00 = lifecycleOwner;
        this.A01 = arenaMarketBottomSheetFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        if (18l.A0F(this.A00).isAtLeast(Lifecycle.State.STARTED)) {
            ArenaMarketBottomSheetFragment arenaMarketBottomSheetFragment = this.A01;
            C5333Mmd c5333Mmd = ((BaseArenaMarketBottomSheetFragment) arenaMarketBottomSheetFragment).A01;
            if (c5333Mmd != null) {
                BaseArenaMarketBottomSheetFragment.A03(arenaMarketBottomSheetFragment, c5333Mmd);
            }
        }
    }
}
