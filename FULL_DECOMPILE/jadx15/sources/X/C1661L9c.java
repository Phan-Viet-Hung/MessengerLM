package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.L9c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1661L9c extends DataClassSuper {
    public final float A00;
    public final Object A01;

    public C1661L9c(Object obj, float f) {
        this.A01 = obj;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1661L9c) {
                C1661L9c c1661L9c = (C1661L9c) obj;
                if (!csz.areEqual(this.A01, c1661L9c.A01) || Float.compare(this.A00, c1661L9c.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(002.A04(this.A01) * 31, this.A00);
    }
}
