package X;

import android.graphics.Bitmap;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOG {
    public int A00;
    public Bitmap A01;
    public ImagineGeneratedMedia A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOG) {
                MOG mog = (MOG) obj;
                if (!csz.areEqual(this.A02, mog.A02) || !csz.areEqual(this.A01, mog.A01) || this.A00 != mog.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A02)) + this.A00;
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A02;
        Bitmap bitmap = this.A01;
        int i = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "EmuFlashGeneratedImage(generatedMedia=");
        sbA0t.append(", bitmap=");
        sbA0t.append(bitmap);
        return AbstractC1604L6x.A0j(000.A00(100), sbA0t, i);
    }
}
