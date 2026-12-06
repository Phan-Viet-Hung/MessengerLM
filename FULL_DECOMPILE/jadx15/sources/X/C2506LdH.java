package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LdH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2506LdH extends DataClassSuper {
    public List A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public C2506LdH() {
        QJa qJa = QJa.A00;
        this.A02 = false;
        this.A01 = false;
        this.A03 = false;
        this.A00 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C2506LdH A00(List list, boolean z, boolean z2, boolean z3) {
        csz.A0g(list);
        C2506LdH c2506LdH = new C2506LdH();
        c2506LdH.A02 = z;
        c2506LdH.A01 = z2;
        c2506LdH.A03 = z3;
        c2506LdH.A00 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2506LdH;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2506LdH) {
                C2506LdH c2506LdH = (C2506LdH) obj;
                if (this.A02 != c2506LdH.A02 || this.A01 != c2506LdH.A01 || this.A03 != c2506LdH.A03 || !csz.areEqual(this.A00, c2506LdH.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 2n6.A03(this.A03, 2n6.A03(this.A01, 4HW.A0A(this.A02))));
    }
}
