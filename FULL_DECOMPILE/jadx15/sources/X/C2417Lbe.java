package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2417Lbe extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2417Lbe) {
                C2417Lbe c2417Lbe = (C2417Lbe) obj;
                if (!csz.areEqual(this.A02, c2417Lbe.A02) || !csz.areEqual(this.A03, c2417Lbe.A03) || !csz.areEqual(this.A00, c2417Lbe.A00) || !csz.areEqual(this.A01, c2417Lbe.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A00, 002.A06(this.A03, 18k.A0A(this.A02))));
    }
}
