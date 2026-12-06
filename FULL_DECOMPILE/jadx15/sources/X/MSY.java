package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSY {
    public static final void A00(Exception exc) {
        String strA0e = 001.A0e(exc);
        StackTraceElement[] stackTrace = exc.getStackTrace();
        csz.A0a(stackTrace);
        0od.A0G("QuizStatePersistence", "Quiz storage failure [%s]\n%s", new Object[]{strA0e, 18r.A07("\n", "", "", (Function1) null, stackTrace)});
    }
}
