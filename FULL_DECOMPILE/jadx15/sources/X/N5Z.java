package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5Z implements InterfaceC7007Nbc {
    public N6B A00;
    public N6B A01;
    public List A02;
    public List A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "chain_of_thought_step";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        N6B n6b;
        if (!this.A00.A01 && ((n6b = this.A01) == null || !n6b.A01)) {
            List list = this.A02;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((N6F) it.next()).BqX()) {
                    }
                }
            }
            return false;
        }
        return true;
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
            if (obj instanceof N5Z) {
                N5Z n5z = (N5Z) obj;
                if (!this.A00.equals(n5z.A00) || !csz.areEqual(this.A01, n5z.A01) || !this.A02.equals(n5z.A02) || !this.A03.equals(n5z.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A02, AbstractC1600L6t.A06(18k.A07(this.A00), 002.A04(this.A01))));
    }

    public String toString() {
        N6B n6b = this.A00;
        N6B n6b2 = this.A01;
        List list = this.A02;
        List list2 = this.A03;
        StringBuilder sbA0t = 001.A0t(n6b, "ChainOfThoughtStepSectionContent(header=");
        sbA0t.append(", subtitle=");
        sbA0t.append(n6b2);
        sbA0t.append(", plannerState=");
        sbA0t.append((Object) null);
        sbA0t.append(", imageArtifacts=");
        sbA0t.append(list);
        return 18n.A0U(list2, ", sources=", sbA0t);
    }
}
