package X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.google.common.base.Predicate;
import java.util.HashSet;

/* JADX INFO: renamed from: X.KXn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0263KXn implements Predicate {
    public final int $t;
    public final Object A00;

    public C0263KXn(FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams, int i) {
        this.$t = i;
        this.A00 = fetchThreadKeyByParticipantsParams;
    }

    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (this.$t != 0) {
            return FetchThreadKeyByParticipantsParams.A00(threadSummary, (FetchThreadKeyByParticipantsParams) this.A00);
        }
        FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = (FetchThreadKeyByParticipantsParams) this.A00;
        if (!FetchThreadKeyByParticipantsParams.A00(threadSummary, fetchThreadKeyByParticipantsParams)) {
            return false;
        }
        HashSet hashSetA13 = 001.A13();
        DPY it = threadSummary.A16.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipantA0c = 7Br.A0c(it);
            csz.A0q(threadParticipantA0c, 0);
            hashSetA13.add(threadParticipantA0c.A05.A0F);
        }
        return hashSetA13.equals(fetchThreadKeyByParticipantsParams.A03);
    }
}
