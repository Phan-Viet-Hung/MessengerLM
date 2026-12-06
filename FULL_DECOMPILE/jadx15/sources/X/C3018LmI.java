package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3018LmI extends 1NX {
    public float A00;
    public 1Rt A01;
    public C4731Maj A02;
    public C1737LCi A03;
    public String A04;
    public Function1 A05;

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        r30.A09(1425676926, 0);
        try {
            C4808Mc0 c4808Mc0 = (C4808Mc0) 4a9.A01(r30, this.A03.A05);
            r30.A07();
            r30.A09(1425676927, 0);
            2Vw.A00(r30, C6567NMp.A08(103), new Object[]{Unit.INSTANCE});
            r30.A07();
            1Rt r19 = 2QR.A06(AbstractC5346Mmq.A0H(r30, this.A01, MGY.A3K, null), C1612L7f.A03(this, 97), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            float f = this.A00;
            Yod yod = c4808Mc0.A04;
            Yod yod2 = c4808Mc0.A03;
            int i = c4808Mc0.A00;
            boolean z = c4808Mc0.A05;
            String str = this.A04;
            1Rt r6 = Fv7.A0W(1Rt.A02);
            1Rt r5 = c4808Mc0.A01;
            C1612L7f c1612L7fA03 = C1612L7f.A03(this, 98);
            C1612L7f c1612L7fA04 = C1612L7f.A03(this, 99);
            C4731Maj c4731Maj = this.A02;
            L7H l7hA02 = L7H.A02(this, 85);
            C1612L7f c1612L7fA05 = C1612L7f.A03(this, 100);
            csz.A0q(yod, 1);
            csz.A0f(yod2);
            csz.A0k(r5);
            csz.A0d(c4731Maj);
            C3156LoW c3156LoW = new C3156LoW();
            c3156LoW.A00 = f;
            c3156LoW.A0B = yod;
            c3156LoW.A0A = yod2;
            c3156LoW.A01 = i;
            c3156LoW.A0C = z;
            c3156LoW.A05 = str;
            c3156LoW.A03 = r6;
            c3156LoW.A02 = r5;
            c3156LoW.A07 = c1612L7fA03;
            c3156LoW.A06 = c1612L7fA04;
            c3156LoW.A04 = c4731Maj;
            c3156LoW.A09 = l7hA02;
            c3156LoW.A08 = c1612L7fA05;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3156LoW);
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
