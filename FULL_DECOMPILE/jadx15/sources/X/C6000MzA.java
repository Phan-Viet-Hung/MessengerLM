package X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6000MzA implements InterfaceC6749NTt {
    public MigColorScheme A00;

    @Override // X.InterfaceC6749NTt
    public int G5N(2Gk r3, MCS mcs) {
        csz.A0o(mcs);
        return this.A00.FZ9(AbstractC4925Mdv.A00(mcs));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6749NTt
    public C4407MOi G5m(2Gk r6, Integer num) throws 0Up {
        20V r2 = AbstractC4925Mdv.A01(num);
        Typeface typefaceA00 = 2R4.A05(r2).A00(r6.A0D.A0B);
        float fA04 = AbstractC1600L6t.A04(r2);
        csz.A0n(typefaceA00);
        C4407MOi c4407MOi = new C4407MOi();
        c4407MOi.A02 = typefaceA00;
        c4407MOi.A01 = fA04;
        c4407MOi.A03 = null;
        c4407MOi.A00 = 0.0f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4407MOi;
    }
}
