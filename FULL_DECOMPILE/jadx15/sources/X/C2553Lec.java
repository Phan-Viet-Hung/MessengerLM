package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Lec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2553Lec extends DataClassSuper implements HlE {
    public final Integer A00;
    public final String A01;

    @NeverInline
    public C2553Lec(String str, Integer num) {
        this.A01 = str;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2553Lec) {
                C2553Lec c2553Lec = (C2553Lec) obj;
                if (!csz.areEqual(this.A01, c2553Lec.A01) || this.A00 != c2553Lec.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 18o.A03(this.A01) * 31;
        Integer num = this.A00;
        return iA03 + (num != null ? AbstractC4502MSd.A00(num) : 0);
    }
}
