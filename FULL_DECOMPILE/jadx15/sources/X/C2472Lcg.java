package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2472Lcg extends DataClassSuper {
    public final Integer A00;
    public final java.util.Map A01;
    public final int A02;

    public C2472Lcg(Integer num, java.util.Map map, int i) {
        csz.A0n(map);
        this.A01 = map;
        this.A00 = num;
        this.A02 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2472Lcg) {
                C2472Lcg c2472Lcg = (C2472Lcg) obj;
                if (!csz.areEqual(this.A01, c2472Lcg.A01) || this.A00 != c2472Lcg.A00 || this.A02 != c2472Lcg.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A01) + AbstractC4501MSc.A00(this.A00)) * 31) + this.A02;
    }
}
