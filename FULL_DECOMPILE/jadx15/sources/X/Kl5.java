package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl5 extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl5(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i2;
        this.A01 = obj3;
        this.A04 = obj2;
        this.A03 = obj4;
        this.A02 = obj;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        JkV jkV;
        switch (this.$t) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.A01;
                if (atomicBoolean != null && atomicBoolean.get() && (jkV = (JkV) this.A04) != null) {
                    boolean zA1b = 18m.A1b((Function0) this.A03);
                    62i r2 = (62i) this.A02;
                    int i = this.A00;
                    jkV.A00 = true;
                    if (zA1b && !jkV.A01) {
                        jkV.A01 = true;
                        if (r2 != null) {
                            r2.A02(i, 0);
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Ixk ixk = (Ixk) this.A04;
                CallerContext callerContext = Ixk.A01;
                IpL ipL = (IpL) QJb.A13(ixk.A00.A04, this.A00);
                Function0 function0 = (Function0) this.A03;
                HqM hqMA01 = HqM.A01(this.A01, this.A02, 89);
                csz.A0q(function0, 1);
                HwK hwK = new HwK();
                hwK.A00 = ipL;
                hwK.A03 = function0;
                hwK.A02 = hqMA01;
                hwK.A01 = 4HW.A18();
                hwK.A05 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return hwK;
            default:
                Runnable runnable = (Runnable) this.A03;
                if (runnable != null) {
                    ((HtP) this.A04).A01.removeCallbacks(runnable);
                }
                HtP htP = (HtP) this.A04;
                if (18m.A1b(htP.A08)) {
                    Function1 function1 = htP.A0A;
                    Integer numValueOf = Integer.valueOf(this.A00);
                    if (18n.A1W(numValueOf, function1)) {
                        htP.A0C.invoke(numValueOf, this.A02, this.A01);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
