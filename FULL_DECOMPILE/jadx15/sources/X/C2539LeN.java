package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LeN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2539LeN extends DataClassSuper implements NQZ {
    public String A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2539LeN) {
                C2539LeN c2539LeN = (C2539LeN) obj;
                if (!csz.areEqual(this.A00, c2539LeN.A00) || this.A02 != c2539LeN.A02 || !csz.areEqual(this.A01, c2539LeN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 2n6.A03(this.A02, 18k.A0A(this.A00)));
    }
}
