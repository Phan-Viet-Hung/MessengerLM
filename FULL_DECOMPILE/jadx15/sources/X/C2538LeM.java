package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LeM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2538LeM extends DataClassSuper implements NQY {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2538LeM) && csz.areEqual(this.A00, ((C2538LeM) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
