package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4531MTi {
    public static final N50 A00(InterfaceC6707NSb interfaceC6707NSb, MetaAILoggingParams metaAILoggingParams) {
        csz.A0n(interfaceC6707NSb);
        N50 n50 = new N50();
        n50.A01 = metaAILoggingParams;
        n50.A00 = 4ac.A00(interfaceC6707NSb);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n50;
    }
}
