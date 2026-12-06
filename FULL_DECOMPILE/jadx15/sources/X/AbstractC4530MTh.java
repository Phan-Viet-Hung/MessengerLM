package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4530MTh {
    @NeverInline
    public static final C4756Mb8 A00(InterfaceC6707NSb interfaceC6707NSb, MetaAILoggingParams metaAILoggingParams) {
        csz.A0n(interfaceC6707NSb);
        C4756Mb8 c4756Mb8 = new C4756Mb8();
        c4756Mb8.A01 = metaAILoggingParams;
        c4756Mb8.A00 = 4ac.A00(interfaceC6707NSb);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4756Mb8;
    }
}
