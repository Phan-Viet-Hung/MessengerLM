package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* JADX INFO: renamed from: X.MZl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4684MZl {
    public final int A00;
    public final boolean A01;

    public AbstractC4684MZl(int i, boolean z) {
        this.A00 = i;
        this.A01 = z;
    }

    public final String A00() {
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (this instanceof C3936M5b) {
            ImagineSuggestion imagineSuggestion = ((C3936M5b) this).A01;
            if (imagineSuggestion != null) {
                return imagineSuggestion.A08;
            }
            return null;
        }
        if (!(this instanceof C3935M5a) || (imagineGeneratedMedia = ((C3935M5a) this).A01.A01) == null) {
            return null;
        }
        return imagineGeneratedMedia.A0G;
    }
}
