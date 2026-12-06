package X;

import com.meta.metaai.imagine.model.ImagineSource;

/* JADX INFO: renamed from: X.M7k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3987M7k extends MJ9 {
    public ImagineSource A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3987M7k) && this.A00 == ((C3987M7k) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ImagineFeedbackSurface(imagineSurface=", this.A00);
    }
}
