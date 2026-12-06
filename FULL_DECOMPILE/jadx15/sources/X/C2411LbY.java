package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LbY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2411LbY extends DataClassSuper {
    public fth A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2411LbY) {
                C2411LbY c2411LbY = (C2411LbY) obj;
                if (!csz.areEqual(this.A00, c2411LbY.A00) || !csz.areEqual(this.A01, c2411LbY.A01) || this.A02 != c2411LbY.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A01, 18k.A07(this.A00)));
    }
}
