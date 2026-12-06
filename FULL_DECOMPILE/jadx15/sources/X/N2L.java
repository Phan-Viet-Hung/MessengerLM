package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2L implements NRK {
    public ImagineGeneratedMedia A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N2L) && csz.areEqual(this.A00, ((N2L) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("TopicalMoreResultsClicked(media=", this.A00);
    }
}
