package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.M6g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3962M6g extends AbstractC4275MIy {
    public final ImagineGeneratedMedia A00;

    public C3962M6g(ImagineGeneratedMedia imagineGeneratedMedia) {
        csz.A0n(imagineGeneratedMedia);
        this.A00 = imagineGeneratedMedia;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3962M6g) && csz.areEqual(this.A00, ((C3962M6g) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Success(generatedImage=", this.A00);
    }
}
