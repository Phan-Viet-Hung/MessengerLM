package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.M6p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3971M6p extends AbstractC4276MIz {
    public float A00;
    public ImagineGeneratedMedia A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3971M6p) {
                C3971M6p c3971M6p = (C3971M6p) obj;
                if (!csz.areEqual(this.A01, c3971M6p.A01) || Float.compare(this.A00, c3971M6p.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18k.A07(this.A01), this.A00);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A01;
        float f = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "LaunchNegativeFeedback(media=");
        sbA0t.append(", aspectRatio=");
        sbA0t.append(f);
        return 002.A0P(sbA0t);
    }
}
