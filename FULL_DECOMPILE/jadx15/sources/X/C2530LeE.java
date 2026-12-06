package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2530LeE extends DataClassSuper implements 5Dq {
    public int A00;
    public int A01;
    public int A02;

    public int BSx() {
        return this.A01;
    }

    public int C3v() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2530LeE) && this.A00 == ((C2530LeE) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
