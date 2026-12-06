package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2O implements NRK {
    public int A00;
    public ImagineGeneratedMedia A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2O) {
                N2O n2o = (N2O) obj;
                if (!csz.areEqual(this.A01, n2o.A01) || this.A00 != n2o.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A01;
        return AbstractC1604L6x.A0j(", itemIndex=", 001.A0t(imagineGeneratedMedia, "GeneratedVisible(image="), this.A00);
    }
}
