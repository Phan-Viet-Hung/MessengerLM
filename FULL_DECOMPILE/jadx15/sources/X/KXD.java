package X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.base.Function;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXD implements Function {
    public static final KXD A00 = new KXD();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            throw 001.A0X("!");
        }
        FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A08();
        if (fetchThreadResult == null) {
            throw 001.A0X("!");
        }
        ThreadSummary threadSummary = fetchThreadResult.A05;
        if (threadSummary != null) {
            return threadSummary;
        }
        throw 001.A0X("!");
    }
}
