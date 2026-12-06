package X;

import androidx.lifecycle.MutableLiveData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lnp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3113Lnp extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public emx A07;
    public Function0 A08;
    public Function0 A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r41) throws 0S4 {
        csz.A0q(r41, 0);
        boolean z = false;
        r41.A09(1306703365, 0);
        try {
            String strA0f = AbstractC1604L6x.A0f(this.A05, r41);
            if (strA0f == null) {
                strA0f = "";
            }
            r41.A09(1306703366, 0);
            QJa qJa = (List) K22.A00(this.A06, r41);
            r41.A07();
            if (qJa == null) {
                qJa = QJa.A00;
            }
            r41.A09(1306703367, 0);
            Boolean boolA0Y = AbstractC1604L6x.A0Y(this.A02, r41);
            Boolean boolA0M = 001.A0M();
            boolean zEquals = boolA0M.equals(boolA0Y);
            r41.A09(1306703368, 0);
            boolean zEquals2 = boolA0M.equals(AbstractC1604L6x.A0Y(this.A01, r41));
            r41.A09(1306703369, 0);
            Integer numA0d = AbstractC1604L6x.A0d(this.A00, r41);
            r41.A09(1306703370, 0);
            boolean zEquals3 = boolA0M.equals(AbstractC1604L6x.A0Y(this.A03, r41));
            r41.A09(1306703371, 0);
            boolean zEquals4 = boolA0M.equals(AbstractC1604L6x.A0Y(this.A04, r41));
            if (!(qJa instanceof Collection) || !qJa.isEmpty()) {
                Iterator it = qJa.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (001.A0n(it).length() > 0 && (i = i + 1) < 0) {
                        3Bc.A0K();
                        throw 0S4.createAndThrow();
                    }
                }
                if (i >= 6 && !zEquals && !zEquals3) {
                    z = true;
                }
            }
            emx emxVar = this.A07;
            int i2 = 2132017641;
            if (zEquals3) {
                i2 = 2132017631;
                z = true;
            }
            long jA07 = AbstractC1603L6w.A07();
            return new C3494Lty(emxVar, null, null, new C3504Lu8(emxVar), 2Qs.A08, null, null, null, null, zEquals3 ? null : 2132017640, null, null, null, null, null, C6557NMf.A02(this, 30), C6557NMf.A02(this, 31), new NNS(this, r41, numA0d, strA0f, zEquals2, zEquals, zEquals3), 2132017646, i2, jA07, jA07, false, z, !zEquals4, zEquals, false, false, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
