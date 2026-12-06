package X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ5 {
    public final MetaAiThreadSummarySingletonRepository A00(Application application, FbUserSession fbUserSession, ThreadKey threadKey, C5235MkF c5235MkF, String str, String str2, long j) {
        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = MetaAiThreadSummarySingletonRepository.A0K;
        if (metaAiThreadSummarySingletonRepository == null || !csz.areEqual(metaAiThreadSummarySingletonRepository.A06, threadKey)) {
            synchronized (this) {
                metaAiThreadSummarySingletonRepository = MetaAiThreadSummarySingletonRepository.A0K;
                if (metaAiThreadSummarySingletonRepository == null || !csz.areEqual(metaAiThreadSummarySingletonRepository.A06, threadKey)) {
                    metaAiThreadSummarySingletonRepository = new MetaAiThreadSummarySingletonRepository();
                    metaAiThreadSummarySingletonRepository.A01 = application;
                    metaAiThreadSummarySingletonRepository.A02 = fbUserSession;
                    metaAiThreadSummarySingletonRepository.A08 = c5235MkF;
                    metaAiThreadSummarySingletonRepository.A06 = threadKey;
                    metaAiThreadSummarySingletonRepository.A0A = str;
                    metaAiThreadSummarySingletonRepository.A09 = str2;
                    metaAiThreadSummarySingletonRepository.A00 = j;
                    metaAiThreadSummarySingletonRepository.A05 = HqD.A0S();
                    metaAiThreadSummarySingletonRepository.A04 = 1DJ.A01(fbUserSession, 98770);
                    metaAiThreadSummarySingletonRepository.A03 = 1DJ.A01(fbUserSession, 65536);
                    metaAiThreadSummarySingletonRepository.A07 = USr.A00();
                    Integer num = 0Rv.A0C;
                    metaAiThreadSummarySingletonRepository.A0B = C1617L7k.A02(num, metaAiThreadSummarySingletonRepository, 92);
                    metaAiThreadSummarySingletonRepository.A0C = C1617L7k.A02(num, metaAiThreadSummarySingletonRepository, 93);
                    metaAiThreadSummarySingletonRepository.A0D = C1617L7k.A02(num, metaAiThreadSummarySingletonRepository, 94);
                    metaAiThreadSummarySingletonRepository.A0I = new 1w6();
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MetaAiThreadSummarySingletonRepository.A0K = metaAiThreadSummarySingletonRepository;
                }
            }
        }
        return metaAiThreadSummarySingletonRepository;
    }
}
