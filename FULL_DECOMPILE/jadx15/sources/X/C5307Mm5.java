package X;

import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mm5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5307Mm5 {
    public final InterfaceC6732NTa A00;

    public C5307Mm5(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        this.A00 = interfaceC6732NTa;
    }

    public static InterfaceC6732NTa A00(Iterator it) {
        return ((C5307Mm5) it.next()).A00;
    }

    public static InterfaceC6732NTa A01(C4797Mbo c4797Mbo) {
        csz.A0n(c4797Mbo);
        return c4797Mbo.A01.A00;
    }

    public static C5307Mm5 A02(InterfaceC6732NTa interfaceC6732NTa) {
        return new C5307Mm5(interfaceC6732NTa);
    }

    public static C5307Mm5 A03(InterfaceC6732NTa interfaceC6732NTa) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C5307Mm5(interfaceC6732NTa);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5307Mm5) && this.A00.equals(((C5307Mm5) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("UnifiedResponseSectionModel(content=", this.A00);
    }
}
