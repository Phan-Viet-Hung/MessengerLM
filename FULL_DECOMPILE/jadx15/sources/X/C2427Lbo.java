package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2427Lbo extends DataClassSuper {
    public int A00;
    public String A01;
    public List A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2427Lbo) {
                C2427Lbo c2427Lbo = (C2427Lbo) obj;
                if (!csz.areEqual(this.A01, c2427Lbo.A01) || !csz.areEqual(this.A03, c2427Lbo.A03) || this.A00 != c2427Lbo.A00 || !csz.areEqual(this.A02, c2427Lbo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, (002.A05(this.A03, 18k.A0A(this.A01)) + this.A00) * 31);
    }
}
