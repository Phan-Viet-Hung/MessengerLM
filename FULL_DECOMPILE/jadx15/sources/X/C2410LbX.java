package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2410LbX extends DataClassSuper {
    public float A00;
    public float A01;
    public float A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2410LbX) {
                C2410LbX c2410LbX = (C2410LbX) obj;
                if (Float.compare(this.A02, c2410LbX.A02) != 0 || Float.compare(this.A00, c2410LbX.A00) != 0 || Float.compare(this.A01, c2410LbX.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(Dhg.A01(this.A02), this.A00), this.A01);
    }
}
