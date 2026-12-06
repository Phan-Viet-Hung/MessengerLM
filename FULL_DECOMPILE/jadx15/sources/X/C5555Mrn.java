package X;

import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;

/* JADX INFO: renamed from: X.Mrn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5555Mrn implements cLo {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5555Mrn(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public void Edb(String str) {
        int i = this.$t;
        csz.A0n(str);
        5xQ r2 = (5xQ) this.A00;
        boolean zDta = r2.Dta();
        if (i != 0) {
            if (zDta) {
                C5235MkF.A00(((MetaAiThreadSummarySingletonRepository) this.A01).A08, "acs_token_end");
                r2.resumeWith(4HW.A1C(new Throwable(str)));
                return;
            }
            return;
        }
        if (zDta) {
            C5235MkF.A00(((MetaAiThreadSummaryRepository) this.A01).A08, "acs_token_end");
            r2.resumeWith(4HW.A1C(new Throwable(str)));
        }
    }

    public void F9C(JLZ jlz) {
        C5235MkF c5235MkF;
        int i = this.$t;
        csz.A0n(jlz);
        5xQ r2 = (5xQ) this.A00;
        boolean zDta = r2.Dta();
        if (i != 0) {
            if (!zDta) {
                return;
            } else {
                c5235MkF = ((MetaAiThreadSummarySingletonRepository) this.A01).A08;
            }
        } else if (!zDta) {
            return;
        } else {
            c5235MkF = ((MetaAiThreadSummaryRepository) this.A01).A08;
        }
        C5235MkF.A00(c5235MkF, "acs_token_end");
        C5235MkF.A00(c5235MkF, "acs_token_retrieved");
        r2.resumeWith(jlz);
    }
}
