package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lcf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2471Lcf extends DataClassSuper {
    public final String A00;
    public final String A01;
    public final List A02;

    public C2471Lcf(String str, String str2, List list) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2471Lcf) {
                C2471Lcf c2471Lcf = (C2471Lcf) obj;
                if (!csz.areEqual(this.A01, c2471Lcf.A01) || !csz.areEqual(this.A00, c2471Lcf.A00) || !csz.areEqual(this.A02, c2471Lcf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, ((18o.A03(this.A01) * 31) + 4HW.A07(this.A00)) * 31);
    }
}
