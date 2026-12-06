package X;

import android.os.SystemClock;
import com.meta.metaai.imagine.model.ImageAspectRatio;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMH {
    public long A00;
    public InterfaceC6707NSb A01;
    public C4778MbV A02;
    public ImageAspectRatio A03;
    public NRW A04;
    public NRW A05;
    public EnumC4081MBb A06;
    public String A07;
    public String A08;
    public String A09;

    public final boolean A00(ImageAspectRatio imageAspectRatio, String str) {
        csz.A0q(str, 0);
        return this.A05 != null && str.equals(this.A09) && this.A03 == imageAspectRatio && SystemClock.elapsedRealtime() - this.A00 < 86400000;
    }
}
