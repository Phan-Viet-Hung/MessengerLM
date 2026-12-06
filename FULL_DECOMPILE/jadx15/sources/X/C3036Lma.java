package X;

import android.text.SpannedString;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3036Lma extends 1NX {
    public C6404NEc A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;
    public MGV A03;
    public String A04;
    public boolean A05;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        r34.A09(-1840983719, 0);
        try {
            InterfaceC6690NRk interfaceC6690NRk = (InterfaceC6690NRk) C6568NMq.A00(r34, this, new Object[]{this.A00}, 98);
            r34.A07();
            csz.A0p(interfaceC6690NRk);
            r34.A09(-1840983718, 0);
            MGV mgv = this.A03;
            2o3 r5 = (2o3) C6568NMq.A00(r34, this, new Object[]{mgv}, 99);
            r34.A07();
            r34.A09(-1840983717, 0);
            SpannedString spannedString = (SpannedString) 2Gp.A00(r34, new NMJ(18, r5, this, interfaceC6690NRk), new Object[]{this.A04});
            20X r23 = Fv3.A0R(r34);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new C3487Ltr(null, null, null, null, 1QN.A07, new C5963MyO(), 1RT.A03, new C6046Mzu(this.A05 ? MGY.A2g : MGY.A2d, mgv, null, this.A02.A0S, false, false), C3893M3c.A00, spannedString, null, 0, null, 0, 0, 0, false, false));
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
