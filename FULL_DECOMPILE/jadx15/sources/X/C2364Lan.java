package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lan, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2364Lan extends DataClassSuper {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2364Lan) {
                C2364Lan c2364Lan = (C2364Lan) obj;
                if (!csz.areEqual(this.A01, c2364Lan.A01) || !csz.areEqual(this.A00, c2364Lan.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 18k.A0A(this.A01));
    }
}
