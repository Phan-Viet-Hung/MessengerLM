package X;

import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* JADX INFO: renamed from: X.M5k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3945M5k extends AbstractC4272MIv {
    public ImagineSuggestion A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3945M5k) && csz.areEqual(this.A00, ((C3945M5k) obj).A00));
    }

    public int hashCode() {
        ImagineSuggestion imagineSuggestion = this.A00;
        if (imagineSuggestion == null) {
            return 0;
        }
        return imagineSuggestion.hashCode();
    }

    public String toString() {
        return 18n.A0V("CameraRoll(imagineSuggestion=", this.A00);
    }
}
