package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2419Lbg extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2419Lbg) {
                C2419Lbg c2419Lbg = (C2419Lbg) obj;
                if (!csz.areEqual(this.A01, c2419Lbg.A01) || !csz.areEqual(this.A02, c2419Lbg.A02) || !csz.areEqual(this.A00, c2419Lbg.A00) || !csz.areEqual(this.A03, c2419Lbg.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A06(this.A00, 002.A06(this.A02, 18k.A0A(this.A01))));
    }
}
