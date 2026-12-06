package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N5x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6193N5x implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01;
    public final boolean A02;

    public C6193N5x(List list, String str) {
        this.A01 = list;
        this.A00 = str;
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
        this.A02 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "h_scroll";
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
            if (obj instanceof C6193N5x) {
                C6193N5x c6193N5x = (C6193N5x) obj;
                if (!csz.areEqual(this.A01, c6193N5x.A01) || !csz.areEqual(this.A00, c6193N5x.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return 4HX.A0l(", header=", this.A00, 001.A0t(this.A01, "HScrollSectionContent(items="));
    }
}
