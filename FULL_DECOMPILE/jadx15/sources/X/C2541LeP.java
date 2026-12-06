package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2541LeP extends DataClassSuper implements Sba {
    public int A00;
    public int A01;

    public String D6J() {
        return 0SF.A0A(this.A01, this.A00, "month_", "_");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2541LeP) {
                C2541LeP c2541LeP = (C2541LeP) obj;
                if (this.A00 != c2541LeP.A00 || this.A01 != c2541LeP.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }
}
