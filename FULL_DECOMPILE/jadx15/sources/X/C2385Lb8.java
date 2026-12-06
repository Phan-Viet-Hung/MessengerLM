package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lb8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2385Lb8 extends DataClassSuper {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2385Lb8) {
                C2385Lb8 c2385Lb8 = (C2385Lb8) obj;
                if (!csz.areEqual(this.A00, c2385Lb8.A00) || !csz.areEqual(this.A01, c2385Lb8.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 18o.A03(this.A01);
    }
}
