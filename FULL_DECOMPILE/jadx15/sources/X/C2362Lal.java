package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lal, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2362Lal extends DataClassSuper {
    public 1js A00;
    public 1js A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2362Lal) {
                C2362Lal c2362Lal = (C2362Lal) obj;
                if (this.A01 != c2362Lal.A01 || this.A00 != c2362Lal.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }
}
