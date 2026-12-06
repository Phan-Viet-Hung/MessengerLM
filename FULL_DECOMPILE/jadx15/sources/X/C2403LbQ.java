package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LbQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2403LbQ extends DataClassSuper {
    public int A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2403LbQ) {
                C2403LbQ c2403LbQ = (C2403LbQ) obj;
                if (!csz.areEqual(this.A01, c2403LbQ.A01) || !csz.areEqual(this.A02, c2403LbQ.A02) || this.A00 != c2403LbQ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 18k.A0A(this.A01)) + this.A00;
    }
}
