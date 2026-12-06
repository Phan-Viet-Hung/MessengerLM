package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2546LeU extends DataClassSuper implements NSN {
    public C2426Lbn A00;

    @Override // X.NSN
    public C2426Lbn BXI() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2546LeU) && csz.areEqual(this.A00, ((C2546LeU) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
