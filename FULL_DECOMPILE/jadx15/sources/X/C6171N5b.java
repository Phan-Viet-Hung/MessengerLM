package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N5b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6171N5b implements InterfaceC7007Nbc {
    public C4391MNs A00;
    public String A01;
    public String A02;
    public List A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A01;
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        List list = this.A03;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((N6L) it.next()).BqX()) {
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
        if (this != obj) {
            if (obj instanceof C6171N5b) {
                C6171N5b c6171N5b = (C6171N5b) obj;
                if (!csz.areEqual(this.A03, c6171N5b.A03) || !csz.areEqual(this.A02, c6171N5b.A02) || !csz.areEqual(this.A00, c6171N5b.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A03) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        List list = this.A03;
        String str = this.A02;
        C4391MNs c4391MNs = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "PostGridSectionContent(posts=");
        sbA0t.append(", searchQuery=");
        sbA0t.append(str);
        return 18n.A0U(c4391MNs, ", gridAd=", sbA0t);
    }
}
