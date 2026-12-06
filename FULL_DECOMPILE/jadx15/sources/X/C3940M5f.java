package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M5f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3940M5f extends AbstractC4346MLr {
    public NRL A00 = C6125N2z.A00;
    public String A01 = null;

    public C3940M5f() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3940M5f) {
                C3940M5f c3940M5f = (C3940M5f) obj;
                if (!csz.areEqual(this.A00, c3940M5f.A00) || !csz.areEqual(this.A01, c3940M5f.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18k.A07(this.A00) + 18o.A03(this.A01)) * 31;
    }

    public String toString() {
        NRL nrl = this.A00;
        String str = this.A01;
        StringBuilder sbA0t = 001.A0t(nrl, "SuggestionsSearchScreen(typeaheadContent=");
        sbA0t.append(", eyebrowText=");
        sbA0t.append(str);
        return 4HX.A0l(", emphasizedText=", (String) null, sbA0t);
    }
}
