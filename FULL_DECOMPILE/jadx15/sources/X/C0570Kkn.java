package X;

import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0570Kkn extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0570Kkn(0V3 r2, int i) {
        super(0);
        this.$t = i;
        this.A00 = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = (ViewModelStoreOwner) ((0V3) this.A00).getValue();
        return (!(hasDefaultViewModelProviderFactory2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2) == null) ? 1fl.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
    }
}
