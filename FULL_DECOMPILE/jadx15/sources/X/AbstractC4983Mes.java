package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mes, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4983Mes {
    public static final ThreadLocal A00 = new ThreadLocal();

    public static final void A00(Function0 function0) {
        csz.A0o(function0);
        ThreadLocal threadLocal = A00;
        Object obj = threadLocal.get();
        threadLocal.set(null);
        try {
            function0.invoke();
        } finally {
            if (obj == null) {
                threadLocal.remove();
            }
            threadLocal.set(obj);
        }
    }
}
