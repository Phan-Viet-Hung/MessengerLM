package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2418Lbf extends DataClassSuper {
    public C2438Lbz A00;
    public AbstractC4520MSx A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2418Lbf) {
                C2418Lbf c2418Lbf = (C2418Lbf) obj;
                if (!csz.areEqual(this.A00, c2418Lbf.A00) || !csz.areEqual(this.A03, c2418Lbf.A03) || !csz.areEqual(this.A01, c2418Lbf.A01) || !csz.areEqual(this.A02, c2418Lbf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 002.A05(this.A03, 002.A04(this.A00) * 31)) + 4HW.A07(this.A02);
    }
}
