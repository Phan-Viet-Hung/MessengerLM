package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.MLr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4346MLr {
    public final ImagineGeneratedMedia A01() {
        MOG mog;
        if (!(this instanceof C3940M5f)) {
            if (this instanceof C3944M5j) {
                return ((C3944M5j) this).A04;
            }
            return null;
        }
        NRL nrl = ((C3940M5f) this).A00;
        if (!(nrl instanceof C6124N2y) || (mog = ((C6124N2y) nrl).A00) == null) {
            return null;
        }
        return mog.A02;
    }
}
