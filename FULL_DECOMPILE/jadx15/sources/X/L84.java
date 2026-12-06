package X;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L84 extends Vuw implements 1X3 {
    public final /* synthetic */ InterfaceC6707NSb $foaUserSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L84(InterfaceC6707NSb interfaceC6707NSb) {
        super(4);
        this.$foaUserSession = interfaceC6707NSb;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws Exception {
        long jA04 = 001.A04(obj);
        Executor executor = (Executor) obj4;
        csz.A0o(obj2);
        csz.A0f(obj3);
        8F7 r6 = (8F7) 1DJ.A06(this.$foaUserSession, 82006);
        try {
            Object objA0p = 7Bt.A0p(8F8.class);
            if (objA0p == null) {
                csz.A0t(objA0p, "null cannot be cast to non-null type com.facebook.browser.common.clickidconfig.graphql.IABClickIDConfigQuery.Builder");
                throw 0S4.createAndThrow();
            }
            5Mf r5 = ((8F9) objA0p).ASe();
            r5.setFreshCacheAgeMs(jA04);
            fvS fvs = new fvS(obj2, obj3, 0);
            5tF r3 = r6.A00;
            if (executor == null) {
                r3.Ank(new KGf(obj3, 1), fvs, r5, 1Ip.A01);
            } else {
                r3.Ank(new KGf(obj3, 1), fvs, r5, executor);
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }
}
