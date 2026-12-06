package X;

import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.Mhf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5140Mhf {
    public final NRX A00;
    public final ImagineError A01;
    public final ImagineGeneratedMedia A02;
    public final ImagineGeneratedMedia A03;
    public final String A04;
    public final boolean A05;

    public C5140Mhf(NRX nrx, ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, String str, boolean z) {
        this.A02 = imagineGeneratedMedia;
        this.A05 = z;
        this.A04 = str;
        this.A03 = imagineGeneratedMedia2;
        this.A01 = imagineError;
        this.A00 = nrx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5140Mhf) {
                C5140Mhf c5140Mhf = (C5140Mhf) obj;
                if (!csz.areEqual(this.A02, c5140Mhf.A02) || this.A05 != c5140Mhf.A05 || !csz.areEqual(this.A04, c5140Mhf.A04) || !csz.areEqual(this.A03, c5140Mhf.A03) || !csz.areEqual(this.A01, c5140Mhf.A01) || !this.A00.equals(c5140Mhf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, (((((2n6.A03(this.A05, 002.A04(this.A02) * 31) + 18o.A03(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A01)) * 31);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A02;
        boolean z = this.A05;
        String str = this.A04;
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A03;
        ImagineError imagineError = this.A01;
        NRX nrx = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "EditHistoryNode(media=");
        AbstractC1604L6x.A1F(", isEdited=", str, sbA0t, z);
        sbA0t.append(", parentMedia=");
        sbA0t.append(imagineGeneratedMedia2);
        sbA0t.append(", generationError=");
        sbA0t.append(imagineError);
        return 18n.A0U(nrx, ", editCanvasApiResponse=", sbA0t);
    }

    public C5140Mhf() {
        this(N4R.A00, null, null, null, null, false);
    }
}
