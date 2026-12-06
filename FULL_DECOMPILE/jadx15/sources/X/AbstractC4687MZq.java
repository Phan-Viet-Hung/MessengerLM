package X;

import android.view.View;
import com.facebook.android.maps.model.LatLng;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: X.MZq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4687MZq {
    public final WeakHashMap A00 = new WeakHashMap();
    public final 0V3 A02 = 0Uz.A01(C1655L8w.A01(42));
    public final 0V3 A01 = 0Uz.A01(C1655L8w.A01(41));

    public void A00(View view, C4843Mca c4843Mca) {
        Float f;
        csz.A0q(c4843Mca, 1);
        C4331MLc c4331MLc = (C4331MLc) this.A00.get(view);
        if (c4331MLc == null || (f = c4843Mca.A03) == null) {
            return;
        }
        double dFloatValue = f.floatValue();
        Float f2 = c4843Mca.A04;
        if (f2 != null) {
            double dFloatValue2 = f2.floatValue();
            fqa fqaVar = c4331MLc.A00;
            if (fqaVar != null) {
                LatLng latLng = new LatLng(dFloatValue, dFloatValue2);
                eMU emu = new eMU();
                emu.A01 = 1;
                emu.A05 = latLng;
                fqaVar.AAw(emu, (fhN) null, 300);
            }
        }
    }
}
