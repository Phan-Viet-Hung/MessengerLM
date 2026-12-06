package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2470Lce extends DataClassSuper {
    public final long A00;
    public final long A01;
    public final long A02;

    public C2470Lce(long j, long j2, long j3) {
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2470Lce) {
                C2470Lce c2470Lce = (C2470Lce) obj;
                if (this.A02 != c2470Lce.A02 || this.A01 != c2470Lce.A01 || this.A00 != c2470Lce.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A00, 002.A02(this.A01, 002.A01(this.A02)));
    }
}
