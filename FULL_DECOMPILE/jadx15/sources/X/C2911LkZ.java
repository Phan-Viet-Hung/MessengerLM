package X;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LkZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2911LkZ extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public emx A02;
    public List A03;
    public Function0 A04;

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    public 1Jx render(2Gk r39) {
        boolean z;
        csz.A0q(r39, 0);
        r39.A09(148904077, 0);
        try {
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A01, r39));
            r39.A09(148904078, 0);
            boolean zA1V = 18m.A1V(AbstractC1604L6x.A0Y(this.A00, r39), true);
            emx emxVar = this.A02;
            if (!this.A03.isEmpty()) {
                z = zA1V ? false : true;
            }
            iDR idr = new iDR(EnumC4215MGl.VISA, emxVar);
            long jA01 = 2J6.A01();
            long jA07 = AbstractC1603L6w.A07();
            return new C3494Lty(emxVar, null, null, idr, 2Qs.A08, 1S9.A06(jA01), null, null, null, null, null, null, null, null, null, C6557NMf.A02(this, 26), null, new NOK(this, iA01, 0), 2132017758, 2132017756, jA07, jA07, zA1V, z, true, false, false, false, false);
        } catch (Throwable th) {
            r39.A07();
            throw th;
        }
    }
}
