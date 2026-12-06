package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2396LbJ extends DataClassSuper {
    public 1js A00;
    public 1js A01;
    public 1js A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2396LbJ) {
                C2396LbJ c2396LbJ = (C2396LbJ) obj;
                if (this.A00 != c2396LbJ.A00 || this.A01 != c2396LbJ.A01 || this.A02 != c2396LbJ.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 18k.A07(this.A00)));
    }
}
