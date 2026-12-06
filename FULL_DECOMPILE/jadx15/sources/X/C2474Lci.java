package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2474Lci extends DataClassSuper {
    public static final C2474Lci A03;
    public static final C2474Lci A04;
    public float A00;
    public float A01;
    public float A02;

    static {
        C2474Lci c2474Lci = new C2474Lci();
        c2474Lci.A02 = 35.0f;
        c2474Lci.A01 = 2.5f;
        c2474Lci.A00 = 6.0f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c2474Lci;
        C2474Lci c2474Lci2 = new C2474Lci();
        c2474Lci2.A02 = 42.0f;
        c2474Lci2.A01 = 2.0f;
        c2474Lci2.A00 = 12.0f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c2474Lci2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2474Lci) {
                C2474Lci c2474Lci = (C2474Lci) obj;
                if (Float.compare(this.A02, c2474Lci.A02) != 0 || Float.compare(this.A01, c2474Lci.A01) != 0 || Float.compare(this.A00, c2474Lci.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(Dhg.A01(this.A02), this.A01), this.A00);
    }
}
