package X;

import android.graphics.Bitmap;
import android.net.Uri;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6027Mzb implements InterfaceC7003NbW {
    public final NR2 A00;
    public final Integer A01;
    public final Integer A02;

    public C6027Mzb(Bitmap bitmap, Integer num, Integer num2) {
        csz.A0n(bitmap);
        N02 n02 = new N02();
        n02.A00 = bitmap;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = n02;
        this.A02 = num;
        this.A01 = num2;
    }

    @Override // X.NT2
    public String Atf() {
        return null;
    }

    @Override // X.NT2
    public 1Jx DYd() {
        NR2 nr2 = this.A00;
        Integer num = this.A02;
        Integer num2 = this.A01;
        C3053Lmr c3053Lmr = new C3053Lmr();
        c3053Lmr.A01 = nr2;
        c3053Lmr.A03 = num;
        c3053Lmr.A02 = num2;
        c3053Lmr.A04 = null;
        c3053Lmr.A05 = false;
        c3053Lmr.A00 = null;
        c3053Lmr.A06 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3053Lmr;
    }

    public C6027Mzb(Uri uri, Integer num, Integer num2) {
        csz.A0f(num2);
        N03 n03 = new N03();
        n03.A00 = uri;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = n03;
        this.A02 = num;
        this.A01 = num2;
    }
}
