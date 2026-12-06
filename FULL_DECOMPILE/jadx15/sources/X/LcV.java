package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LcV extends DataClassSuper {
    public final String A00;
    public final String A01;

    public LcV(String str, String str2) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LcV) {
                LcV lcV = (LcV) obj;
                if (!csz.areEqual(this.A00, lcV.A00) || !csz.areEqual(this.A01, lcV.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 18o.A03(this.A01);
    }
}
