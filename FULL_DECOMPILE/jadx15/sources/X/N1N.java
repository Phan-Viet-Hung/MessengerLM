package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1N implements NRC {
    public String A00 = null;
    public boolean A04 = false;
    public fum A03 = null;
    public List A01 = null;
    public List A02 = null;

    public N1N() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1N) {
                N1N n1n = (N1N) obj;
                if (!csz.areEqual(this.A00, n1n.A00) || this.A04 != n1n.A04 || !csz.areEqual(this.A03, n1n.A03) || !csz.areEqual(this.A01, n1n.A01) || !csz.areEqual(this.A02, n1n.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A04, 18o.A03(this.A00) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A00;
        boolean z = this.A04;
        fum fumVar = this.A03;
        List list = this.A01;
        List list2 = this.A02;
        StringBuilder sbA0w = 001.A0w("MetaAISearchLinkUIState(sourcesUrl=", str);
        sbA0w.append(", isSourceVisible=");
        sbA0w.append(z);
        sbA0w.append(", onSourcesFooterTextClicked=");
        sbA0w.append(fumVar);
        sbA0w.append(", sourceIconUrls=");
        sbA0w.append(list);
        return 18n.A0U(list2, ", sources=", sbA0w);
    }
}
