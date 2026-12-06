package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2550LeZ extends DataClassSuper implements Hpu {
    public long A00;
    public Avf A01;
    public String A02;

    public Avf Aue() {
        return this.A01;
    }

    public /* synthetic */ int Csz() {
        return JcY.A00(this);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2550LeZ) {
                C2550LeZ c2550LeZ = (C2550LeZ) obj;
                if (!csz.areEqual(this.A02, c2550LeZ.A02) || this.A00 != c2550LeZ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A02;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 18k.A0A(this.A02));
    }
}
