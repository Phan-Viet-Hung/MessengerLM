package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N5u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6190N5u implements InterfaceC7007Nbc {
    public final List A00;
    public final boolean A01;

    public C6190N5u(List list) {
        this.A00 = list;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C5307Mm5.A00(it).BqX()) {
                    z = true;
                    break;
                }
            }
        }
        this.A01 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "product_grid";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A01;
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
        return this == obj || ((obj instanceof C6190N5u) && this.A00.equals(((C6190N5u) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ProductGridSectionContent(items=", this.A00);
    }
}
