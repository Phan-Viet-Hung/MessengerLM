package X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: X.LaR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2342LaR extends 4sI {
    public int A00;
    public int A01;
    public 5vS A02;

    public void A01(Bitmap bitmap) {
        csz.A0n(bitmap);
        NativeBlurFilter.iterativeBoxBlur(bitmap, this.A01, this.A00);
    }

    public 5vS CfF() {
        5vS r0 = this.A02;
        if (r0 != null) {
            return r0;
        }
        5Dd r1 = new 5Dd(String.format(null, "i%dr%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00)}, 2)));
        this.A02 = r1;
        return r1;
    }
}
