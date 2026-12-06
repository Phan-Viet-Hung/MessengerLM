package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2504LdF extends DataClassSuper {
    public final float A00;
    public final boolean A01;
    public final boolean A02;

    public C2504LdF(float f, boolean z, boolean z2) {
        this.A02 = z;
        this.A00 = f;
        this.A01 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2504LdF) {
                C2504LdF c2504LdF = (C2504LdF) obj;
                if (this.A02 != c2504LdF.A02 || Float.compare(this.A00, c2504LdF.A00) != 0 || this.A01 != c2504LdF.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18o.A01(4HW.A0A(this.A02), this.A00));
    }

    public C2504LdF() {
        this(0.0f, false, false);
    }
}
