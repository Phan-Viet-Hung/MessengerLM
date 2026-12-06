package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LeL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2537LeL extends DataClassSuper implements NQY {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2537LeL) && csz.areEqual(this.A00, ((C2537LeL) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
