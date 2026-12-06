package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1K implements NRC {
    public List A00;
    public Function1 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1K) {
                N1K n1k = (N1K) obj;
                if (!csz.areEqual(this.A00, n1k.A00) || !csz.areEqual(this.A01, n1k.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", onReelClicked=", 001.A0t(this.A00, "MetaAIReelsUIState(reelsData="));
    }
}
