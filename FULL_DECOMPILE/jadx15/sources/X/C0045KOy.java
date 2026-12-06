package X;

import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* JADX INFO: renamed from: X.KOy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0045KOy implements InterfaceC0685Kny {
    public final int $t;
    public final Object A00;

    public C0045KOy(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0685Kny
    public final ImmutableList CCh() {
        switch (this.$t) {
            case 0:
                return HqA.A0c(((K38) this.A00).A00);
            case TonePalette.NEUTRAL /* 1 */:
                return ImmutableList.copyOf((Collection) this.A00);
            default:
                return (ImmutableList) this.A00;
        }
    }
}
