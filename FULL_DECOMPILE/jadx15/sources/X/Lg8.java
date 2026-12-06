package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lg8 extends 1NX {
    public AbstractC1742LCp A00;

    public 1Jx render(2Gk r11) {
        C6150N3y c6150N3y;
        csz.A0q(r11, 0);
        r11.A09(-13143156, 0);
        try {
            NRR nrr = (NRR) 4a9.A01(r11, this.A00.A08());
            r11.A07();
            r11.A09(-13143155, 0);
            2Vu r5 = C6564NMm.A01(r11, 33);
            Boolean bool = (Boolean) r5.getValue();
            boolean zBooleanValue = bool.booleanValue();
            r11.A09(-13143154, 0);
            2Vw.A00(r11, new C6524NKy(21, nrr, this, zBooleanValue), new Object[]{bool, nrr});
            r11.A07();
            boolean z = nrr instanceof C6150N3y;
            List list = null;
            if (z && (c6150N3y = (C6150N3y) nrr) != null) {
                list = c6150N3y.A00;
            }
            r11.A09(-13143153, 0);
            2Vw.A00(r11, new C6524NKy(22, list, this, zBooleanValue), new Object[]{list, bool});
            r11.A07();
            if (!z) {
                return AbstractC1600L6t.A0P();
            }
            1Rt r2 = 2QR.A06(2QR.A07(1Rt.A02, C6613NOk.A04(r5, 131), 0.0f, 0.0f), C6613NOk.A04(r5, 132), 0.0f, 0.0f);
            List list2 = ((C6150N3y) nrr).A00;
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 130);
            C2803Lip c2803Lip = new C2803Lip();
            c2803Lip.A01 = list2;
            c2803Lip.A02 = c6613NOkA04;
            c2803Lip.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2803Lip;
        } catch (Throwable th) {
            r11.A07();
            throw th;
        }
    }
}
