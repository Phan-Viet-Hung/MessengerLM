package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2448LcF extends DataClassSuper {
    public boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2448LcF) {
                C2448LcF c2448LcF = (C2448LcF) obj;
                if (this.A00 != c2448LcF.A00 || this.A01 != c2448LcF.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 4HW.A0A(this.A00));
    }

    public String toString() {
        return 0SF.A1P("VolumeChangedUpdate(isMin=", ", wasIncreased=", ")", this.A00, this.A01);
    }
}
