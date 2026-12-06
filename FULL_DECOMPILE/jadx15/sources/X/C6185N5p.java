package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N5p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6185N5p implements InterfaceC7007Nbc {
    public final List A00;

    public C6185N5p(List list) {
        this.A00 = list;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "media_grid";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC6732NTa) it.next()).BqX()) {
                    return true;
                }
            }
        }
        return false;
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
        return this == obj || ((obj instanceof C6185N5p) && csz.areEqual(this.A00, ((C6185N5p) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("MediaGridSectionContent(items=", this.A00);
    }
}
