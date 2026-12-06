package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2424Lbl extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2424Lbl) {
                C2424Lbl c2424Lbl = (C2424Lbl) obj;
                if (!csz.areEqual(this.A01, c2424Lbl.A01) || !csz.areEqual(this.A02, c2424Lbl.A02) || !csz.areEqual(this.A00, c2424Lbl.A00) || !csz.areEqual(this.A03, c2424Lbl.A03)) {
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
