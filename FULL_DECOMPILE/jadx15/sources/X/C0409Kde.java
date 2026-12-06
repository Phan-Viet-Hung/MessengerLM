package X;

import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kde, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0409Kde implements YeL {
    public final /* synthetic */ FragmentActivity A00;
    public final /* synthetic */ JmV A01;
    public final /* synthetic */ AtomicBoolean A02;
    public final /* synthetic */ Function1 A03;

    public C0409Kde(FragmentActivity fragmentActivity, JmV jmV, AtomicBoolean atomicBoolean, Function1 function1) {
        this.A02 = atomicBoolean;
        this.A01 = jmV;
        this.A00 = fragmentActivity;
        this.A03 = function1;
    }

    public void EV5() {
        if (this.A02.compareAndSet(false, true)) {
            18l.A1V(false, this.A03);
        }
    }

    public void EV6() {
        if (this.A02.compareAndSet(false, true)) {
            JmV jmV = this.A01;
            ANR.A17(this.A00, ((6F0) 19I.A0F(jmV.A00)).A01() ? 2132021962 : 2132021961, 0);
            ((5dX) 19I.A0F(jmV.A01)).A01(JmV.A04, new YA0(Km1.A04(this.A03, 160), 0), "fb_fx_growth_upsell_linking_cache");
        }
    }
}
