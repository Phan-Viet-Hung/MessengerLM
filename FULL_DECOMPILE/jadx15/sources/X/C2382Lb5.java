package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lb5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2382Lb5 extends DataClassSuper {
    public C2360Laj A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2382Lb5) {
                C2382Lb5 c2382Lb5 = (C2382Lb5) obj;
                if (!csz.areEqual(this.A01, c2382Lb5.A01) || !csz.areEqual(this.A00, c2382Lb5.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }
}
