package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LeJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2535LeJ extends DataClassSuper implements NQW {
    public C2400LbN A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2535LeJ) {
                C2535LeJ c2535LeJ = (C2535LeJ) obj;
                if (!csz.areEqual(this.A00, c2535LeJ.A00) || !csz.areEqual(this.A01, c2535LeJ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }
}
