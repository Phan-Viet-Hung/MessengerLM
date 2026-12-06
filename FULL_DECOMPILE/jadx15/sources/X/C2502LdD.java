package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2502LdD extends DataClassSuper {
    public NQU A00;
    public String A01;
    public List A02;

    public C2502LdD(NQU nqu, String str, List list) {
        csz.A0o(list);
        this.A00 = nqu;
        this.A02 = list;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2502LdD) {
                C2502LdD c2502LdD = (C2502LdD) obj;
                if (!csz.areEqual(this.A00, c2502LdD.A00) || !csz.areEqual(this.A02, c2502LdD.A02) || !csz.areEqual(this.A01, c2502LdD.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 18k.A07(this.A00)) + 18o.A03(this.A01);
    }

    public C2502LdD() {
        this(C5755Mv1.A00, null, QJa.A00);
    }
}
