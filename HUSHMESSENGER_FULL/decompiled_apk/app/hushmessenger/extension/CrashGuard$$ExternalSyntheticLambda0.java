package app.hushmessenger.extension;

import android.util.AtomicFile;
import java.io.File;
import java.util.function.Function;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class CrashGuard$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return new AtomicFile((File) obj);
    }
}
