package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;

/* JADX INFO: renamed from: X.M6q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3972M6q extends AbstractC4276MIz {
    public ImagineGeneratedMedia A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3972M6q) {
                C3972M6q c3972M6q = (C3972M6q) obj;
                if (!csz.areEqual(this.A02, c3972M6q.A02) || !csz.areEqual(this.A00, c3972M6q.A00) || !csz.areEqual(this.A03, c3972M6q.A03) || !csz.areEqual(this.A04, c3972M6q.A04) || !csz.areEqual(this.A01, c3972M6q.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A05(this.A04, (((18k.A0A(this.A02) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A03)) * 31));
    }

    public String toString() {
        String str = this.A02;
        ImagineGeneratedMedia imagineGeneratedMedia = this.A00;
        String str2 = this.A03;
        List list = this.A04;
        String str3 = this.A01;
        StringBuilder sbA0w = 001.A0w("OpenShareSheet(mediaUri=", str);
        sbA0w.append(QJC.A00(112));
        sbA0w.append(imagineGeneratedMedia);
        sbA0w.append(", sourcePhotoId=");
        sbA0w.append(str2);
        sbA0w.append(", likenessParticipantIds=");
        sbA0w.append(list);
        return 4HX.A0l(", buttonName=", str3, sbA0w);
    }
}
