package X;

import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.Mhe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5139Mhe {
    public final ImagineError A00;
    public final ImagineGeneratedMedia A01;
    public final ImagineGeneratedMedia A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C5139Mhe(ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, String str, boolean z, boolean z2) {
        this.A01 = imagineGeneratedMedia;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = str;
        this.A02 = imagineGeneratedMedia2;
        this.A00 = imagineError;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5139Mhe) {
                C5139Mhe c5139Mhe = (C5139Mhe) obj;
                if (!csz.areEqual(this.A01, c5139Mhe.A01) || this.A04 != c5139Mhe.A04 || this.A05 != c5139Mhe.A05 || !csz.areEqual(this.A03, c5139Mhe.A03) || !csz.areEqual(this.A02, c5139Mhe.A02) || !csz.areEqual(this.A00, c5139Mhe.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A05, 2n6.A03(this.A04, 002.A04(this.A01) * 31)) + 18o.A03(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A01;
        boolean z = this.A04;
        boolean z2 = this.A05;
        String str = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A02;
        ImagineError imagineError = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "EditHistoryNode(media=");
        sbA0t.append(", isEdited=");
        sbA0t.append(z);
        AbstractC1604L6x.A1F(", isRegenerated=", str, sbA0t, z2);
        sbA0t.append(", parentMedia=");
        sbA0t.append(imagineGeneratedMedia2);
        return 18n.A0U(imagineError, ", generationError=", sbA0t);
    }

    public C5139Mhe() {
        this(null, null, null, null, false, false);
    }
}
