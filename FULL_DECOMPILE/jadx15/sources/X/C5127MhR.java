package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: renamed from: X.MhR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5127MhR {
    public final ImagineError A00;
    public final ImagineGeneratedMedia A01;
    public final Integer A02;
    public final String A03;

    public C5127MhR(ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, Integer num, String str) {
        this.A02 = num;
        this.A01 = imagineGeneratedMedia;
        this.A03 = str;
        this.A00 = imagineError;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5127MhR) {
                C5127MhR c5127MhR = (C5127MhR) obj;
                if (this.A02 != c5127MhR.A02 || !csz.areEqual(this.A01, c5127MhR.A01) || !csz.areEqual(this.A03, c5127MhR.A03) || !csz.areEqual(this.A00, c5127MhR.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 0:
                str = "LOADING";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "SUCCESS";
                break;
            default:
                str = "FAILED";
                break;
        }
        return ((((Dhk.A08(str, iIntValue) + 002.A04(this.A01)) * 31) + 18o.A03(this.A03)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str;
        Integer num = this.A02;
        ImagineGeneratedMedia imagineGeneratedMedia = this.A01;
        String str2 = this.A03;
        ImagineError imagineError = this.A00;
        StringBuilder sbA0v = 001.A0v("ImagineGeneratedImageWithStatus(imageStatus=");
        switch (num.intValue()) {
            case 0:
                str = "LOADING";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "SUCCESS";
                break;
            default:
                str = "FAILED";
                break;
        }
        sbA0v.append(str);
        sbA0v.append(", image=");
        sbA0v.append(imagineGeneratedMedia);
        AbstractC1604L6x.A1N(sbA0v, str2);
        return 18n.A0U(imagineError, ", imagineError=", sbA0v);
    }

    public C5127MhR() {
        this(null, null, 0Rv.A00, null);
    }
}
