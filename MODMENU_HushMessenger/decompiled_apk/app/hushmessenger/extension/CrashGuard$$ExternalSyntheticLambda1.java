package app.hushmessenger.extension;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final /* synthetic */ class CrashGuard$$ExternalSyntheticLambda1 implements CrashGuard.StagedInput {
    @Override // app.hushmessenger.extension.CrashGuard.StagedInput
    public final FileInputStream open(File file) {
        return new FileInputStream(file);
    }
}
