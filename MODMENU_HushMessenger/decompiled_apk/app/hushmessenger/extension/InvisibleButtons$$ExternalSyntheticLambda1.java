package app.hushmessenger.extension;

import android.os.SystemClock;
import java.util.function.LongSupplier;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final /* synthetic */ class InvisibleButtons$$ExternalSyntheticLambda1 implements LongSupplier {
    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        return SystemClock.uptimeMillis();
    }
}
