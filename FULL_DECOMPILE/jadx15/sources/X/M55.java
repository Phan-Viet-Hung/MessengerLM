package X;

import com.meta.metaai.imagine.service.model.ImagineError;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M55 extends AbstractC4268MIr {
    public ImagineError A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M55) && csz.areEqual(this.A00, ((M55) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(error=", this.A00);
    }
}
