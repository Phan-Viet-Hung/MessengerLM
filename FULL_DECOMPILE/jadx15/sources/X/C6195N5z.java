package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N5z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6195N5z implements InterfaceC7007Nbc {
    public final H8i A00;
    public final List A01;
    public final boolean A02;

    public C6195N5z(H8i h8i, List list) {
        this.A01 = list;
        this.A00 = h8i;
        boolean z = false;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C4855Mcm) it.next()).A00()) {
                    z = true;
                    break;
                }
            }
        }
        this.A02 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "multiple_response";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A02;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6195N5z) {
                C6195N5z c6195N5z = (C6195N5z) obj;
                if (!csz.areEqual(this.A01, c6195N5z.A01) || !this.A00.equals(c6195N5z.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 002.A04(this.A01) * 31);
    }

    public String toString() {
        List list = this.A01;
        return 18n.A0U(this.A00, Fv2.A00(157), 001.A0t(list, "MultipleResponseSectionContent(responses="));
    }
}
