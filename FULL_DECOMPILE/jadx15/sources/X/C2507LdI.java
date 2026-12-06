package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2507LdI extends DataClassSuper {
    public static final C2507LdI A04 = new C2507LdI(0.0f, 0.0f, 0.0f, 0.0f);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public C2507LdI(float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2507LdI) {
                C2507LdI c2507LdI = (C2507LdI) obj;
                if (Float.compare(this.A00, c2507LdI.A00) != 0 || Float.compare(this.A01, c2507LdI.A01) != 0 || Float.compare(this.A02, c2507LdI.A02) != 0 || Float.compare(this.A03, c2507LdI.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(Dhg.A01(this.A00), this.A01), this.A02), this.A03);
    }
}
