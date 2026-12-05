package app.hushmessenger.extension;

import android.util.AtomicFile;
import java.io.File;
import java.util.function.Function;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final /* synthetic */ class CrashGuard$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return new AtomicFile((File) obj);
    }
}
