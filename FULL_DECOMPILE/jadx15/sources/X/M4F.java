package X;

import com.meta.metaai.imagine.service.model.ImagineError;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4F extends afs {
    public final Object A00;

    public M4F(Object obj) {
        this.A00 = obj;
    }

    public static M4F A00(Object obj) {
        return new M4F(obj);
    }

    public static ImagineError.GraphQLFailure A01(Object obj) {
        return AbstractC5342Mmm.A03((Throwable) ((M4F) obj).A00);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M4F) && csz.areEqual(this.A00, ((M4F) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(error=", this.A00);
    }
}
