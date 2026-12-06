package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2379Lb2 extends DataClassSuper {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2379Lb2) {
                C2379Lb2 c2379Lb2 = (C2379Lb2) obj;
                if (!csz.areEqual(this.A01, c2379Lb2.A01) || !csz.areEqual(this.A00, c2379Lb2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A01) * 31) + 4HW.A07(this.A00);
    }
}
