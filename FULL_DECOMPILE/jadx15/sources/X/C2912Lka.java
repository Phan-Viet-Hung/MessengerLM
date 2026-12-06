package X;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2912Lka extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public emx A02;
    public List A03;
    public Function0 A04;

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    public 1Jx render(2Gk r37) {
        boolean z;
        csz.A0q(r37, 0);
        r37.A09(85397249, 0);
        try {
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A01, r37));
            r37.A09(85397250, 0);
            boolean zA1V = 18m.A1V(AbstractC1604L6x.A0Y(this.A00, r37), true);
            emx emxVar = this.A02;
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 33);
            if (!this.A03.isEmpty()) {
                z = zA1V ? false : true;
            }
            C3504Lu8 c3504Lu8 = new C3504Lu8(emxVar);
            long jA07 = AbstractC1603L6w.A07();
            return new C3494Lty(emxVar, null, null, c3504Lu8, 2Qs.A08, null, null, null, null, null, null, null, null, null, null, c6557NMfA02, null, new NOK(this, iA01, 1), 2132017650, 2132017649, jA07, jA07, false, z, true, zA1V, false, false, false);
        } catch (Throwable th) {
            r37.A07();
            throw th;
        }
    }
}
