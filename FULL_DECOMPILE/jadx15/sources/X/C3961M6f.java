package X;

import com.meta.metaai.imagine.service.model.ImagineError;

/* JADX INFO: renamed from: X.M6f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3961M6f extends AbstractC4275MIy {
    public ImagineError A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3961M6f) && csz.areEqual(this.A00, ((C3961M6f) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(error=", this.A00);
    }
}
