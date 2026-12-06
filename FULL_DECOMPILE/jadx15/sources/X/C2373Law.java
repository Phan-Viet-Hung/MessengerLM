package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Law, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2373Law extends DataClassSuper {
    public String A00;
    public Function0 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2373Law) {
                C2373Law c2373Law = (C2373Law) obj;
                if (!csz.areEqual(this.A00, c2373Law.A00) || !csz.areEqual(this.A01, c2373Law.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }
}
