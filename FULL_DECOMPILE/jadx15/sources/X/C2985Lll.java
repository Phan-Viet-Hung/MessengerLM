package X;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2985Lll extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public emx A02;
    public List A03;
    public Function0 A04;
    public Function0 A05;

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        r36.A09(-1180324051, 0);
        try {
            boolean zA1a = 4HX.A1a(AbstractC1604L6x.A0Y(this.A00, r36));
            r36.A09(-1180324050, 0);
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A01, r36));
            r36.A09(-1180324049, 0);
            Function1 function1A02 = C6610NOh.A02(r36, this, 18);
            r36.A09(-1180324048, 0);
            2Vu r2 = Fv5.A0H(r36, C6566NMo.A07(12));
            r36.A09(-1180324047, 0);
            Function1 function1A03 = C6610NOh.A02(r36, r2, 17);
            r36.A09(-1180324046, 0);
            Function0 function0A11 = Fv3.A11(r36, C6557NMf.A02(this, 19));
            r36.A09(-1180324045, 0);
            Function0 function0A12 = Fv3.A11(r36, C6557NMf.A02(this, 20));
            return new C3494Lty(this.A02, null, null, null, 2Qs.A08, null, null, null, null, 2132017239, null, null, null, null, null, function0A11, function0A12, new NNP(iA01, 0, this, r2, function1A02, function1A03), 2132017460, 2132017220, 2J6.A0H(), AbstractC1603L6w.A07(), zA1a, true, true, false, false, false, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
