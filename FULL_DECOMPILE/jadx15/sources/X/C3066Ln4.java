package X;

import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ln4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3066Ln4 extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public emx A03;
    public CardDetails A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;

    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    public 1Jx render(2Gk r52) {
        boolean z;
        csz.A0q(r52, 0);
        r52.A09(-88969711, 0);
        try {
            String strA0f = AbstractC1604L6x.A0f(this.A00, r52);
            if (strA0f == null) {
                strA0f = "";
            }
            r52.A09(-88969710, 0);
            Boolean bool = true;
            boolean zEquals = bool.equals(AbstractC1604L6x.A0Y(this.A02, r52));
            r52.A09(-88969709, 0);
            boolean zEquals2 = bool.equals(AbstractC1604L6x.A0Y(this.A01, r52));
            CardDetails cardDetails = this.A04;
            int iA00 = emu.A00(cardDetails);
            boolean zA0D = emu.A0D(cardDetails, strA0f);
            if (zA0D) {
                z = zEquals ? false : true;
            }
            r52.A09(-88969708, 0);
            1Pz r39 = C6566NMo.A01(r52, new Object[0], 43);
            r52.A09(-88969707, 0);
            Function1 function1A02 = C6610NOh.A02(r52, this, 40);
            r52.A09(-88969706, 0);
            C6566NMo c6566NMoA07 = C6566NMo.A07(44);
            Object[] objArr = 1OA.A00;
            2Vu r7 = ANR.A0U(r52, c6566NMoA07, objArr);
            r52.A09(-88969705, 0);
            Function1 function1A03 = C6610NOh.A02(r52, r7, 41);
            r52.A09(-88969704, 0);
            2Vu r6 = C6566NMo.A03(r52, objArr, 45);
            r52.A09(-88969703, 0);
            return new C3494Lty(this.A03, null, null, null, 2Qs.A08, null, null, null, null, 2132017239, null, null, null, null, null, C6557NMf.A02(this, 39), C6557NMf.A02(this, 40), new NO4(this, r52, r39, r7, r6, C6610NOh.A02(r52, r6, 42), function1A03, function1A02, strA0f, iA00, 1, zEquals, zEquals2, zA0D), 2132017738, 2132017221, 2J6.A0H(), AbstractC1603L6w.A07(), zEquals, z, true, false, false, false, false);
        } catch (Throwable th) {
            r52.A07();
            throw th;
        }
    }
}
