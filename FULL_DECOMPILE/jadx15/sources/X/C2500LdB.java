package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2500LdB extends DataClassSuper {
    public final String A00;
    public final List A01;
    public final List A02;

    public C2500LdB(String str, List list, List list2) {
        this.A02 = list;
        this.A01 = list2;
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2500LdB) {
                C2500LdB c2500LdB = (C2500LdB) obj;
                if (!csz.areEqual(this.A02, c2500LdB.A02) || !csz.areEqual(this.A01, c2500LdB.A01) || !csz.areEqual(this.A00, c2500LdB.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08(((002.A04(this.A02) * 31) + 002.A04(this.A01)) * 31, 4HW.A07(this.A00));
    }

    public C2500LdB() {
        this(null, null, null);
    }
}
