package X;

import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLL extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLL(String str, String str2, Set set, C3161Lob c3161Lob, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A00 = set;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = c3161Lob;
        this.A04 = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.$t;
        Set set = (Set) this.A00;
        String str = this.A03;
        String str2 = this.A02;
        C3161Lob c3161Lob = (C3161Lob) this.A01;
        boolean z = this.A04;
        Iterator it = set.iterator();
        if (i != 0) {
            while (it.hasNext()) {
                C4671MYt c4671MYt = (C4671MYt) it.next();
                02y r6 = 02y.A00("response_id", str);
                02y r7 = 02y.A00("chunk_id", str2);
                MGN mgn = c3161Lob.A09;
                String str3 = mgn.surface.stringValue;
                Locale locale = Locale.ROOT;
                AbstractC4554MUf.A00(r6, r7, 02y.A00("surface", str3.toLowerCase(locale)), AbstractC1603L6w.A0t(locale, mgn), 02y.A00("thread_type", c3161Lob.A03), ANS.A10("is_forwarded", z));
                C4671MYt.A00("rendered", c4671MYt, 665785026, (short) 2);
            }
            return null;
        }
        while (it.hasNext()) {
            C4671MYt c4671MYt2 = (C4671MYt) it.next();
            02y r17 = 02y.A00("response_id", str);
            02y r18 = 02y.A00("chunk_id", str2);
            MGN mgn2 = c3161Lob.A09;
            String str4 = mgn2.surface.stringValue;
            Locale locale2 = Locale.ROOT;
            java.util.Map mapA00 = AbstractC4554MUf.A00(r17, r18, 02y.A00("surface", str4.toLowerCase(locale2)), AbstractC1603L6w.A0t(locale2, mgn2), 02y.A00("thread_type", c3161Lob.A03), ANS.A10("is_forwarded", z));
            String strA0h = 001.A0h("response_id", mapA00);
            if (strA0h != null) {
                c4671MYt2.A06 = strA0h;
                35e.A00(c4671MYt2.A02, new 35d(strA0h, true), TimeUnit.NANOSECONDS, 665785026, 0, -1L, true);
                c4671MYt2.A05 = strA0h;
                c4671MYt2.A02.markerAnnotate(665785026, "response_id", strA0h);
                String strA0h2 = 001.A0h("chunk_id", mapA00);
                if (strA0h2 != null) {
                    c4671MYt2.A03 = strA0h2;
                    c4671MYt2.A02.markerAnnotate(665785026, "chunk_id", strA0h2);
                }
                AbstractC1603L6w.A1T("surface", mapA00, c4671MYt2, 665785026);
                AbstractC1603L6w.A1T("product", mapA00, c4671MYt2, 665785026);
                String strA0h3 = 001.A0h("thread_type", mapA00);
                if (strA0h3 != null) {
                    c4671MYt2.A07 = strA0h3;
                    c4671MYt2.A02.markerAnnotate(665785026, "thread_type", strA0h3);
                }
                AbstractC1603L6w.A1T("is_forwarded", mapA00, c4671MYt2, 665785026);
                String strA0h4 = 001.A0h("is_optimistic", mapA00);
                if (strA0h4 != null) {
                    c4671MYt2.A04 = strA0h4;
                    c4671MYt2.A02.markerAnnotate(665785026, "is_optimistic", strA0h4);
                }
            }
        }
        return null;
    }
}
