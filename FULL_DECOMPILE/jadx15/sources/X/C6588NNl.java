package X;

import android.os.Handler;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6588NNl extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6588NNl(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, int i, boolean z) {
        super(1);
        this.$t = i;
        this.A04 = obj;
        this.A02 = obj5;
        this.A07 = z;
        this.A06 = str;
        this.A05 = str2;
        this.A03 = obj2;
        this.A01 = obj3;
        this.A00 = obj4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Handler handlerA07;
        Runnable runnableC6288N9p;
        if (this.$t != 0) {
            MXN mxn = (MXN) obj;
            csz.A0n(mxn);
            IzS izS = (IzS) this.A04;
            boolean z = mxn.A01;
            String str = this.A05;
            VtS vtS = (VtS) this.A00;
            Ujp ujp = izS.A02;
            boolean z2 = this.A07;
            String str2 = this.A06;
            Iterable iterable = (Iterable) this.A03;
            List list = (List) Fv3.A0w(this.A01);
            if (list != null) {
                boolean zContains = list.contains(str);
                if (z) {
                    if (!zContains) {
                        list.add(str);
                    }
                } else if (zContains) {
                    list.remove(str);
                }
            }
            ArrayList arrayListA11 = 001.A11(QJb.A1L(iterable));
            boolean zContains2 = arrayListA11.contains(str);
            if (z) {
                if (!zContains2) {
                    arrayListA11.add(str);
                }
            } else if (zContains2) {
                arrayListA11.remove(str);
            }
            ujp.A00(vtS, str2, arrayListA11, z2);
        } else {
            Uic uic = (Uic) obj;
            csz.A0n(uic);
            C3187Lp1 c3187Lp1 = (C3187Lp1) this.A04;
            c3187Lp1.A06.setValue(uic.A00());
            boolean zA0E = emu.A0E((CardDetails) this.A02, uic.A00());
            c3187Lp1.A04.setValue(Fv3.A0t(zA0E));
            if (zA0E) {
                if (this.A07 && this.A06.length() == 0) {
                    handlerA07 = 001.A07();
                    runnableC6288N9p = new RunnableC6287N9o((2Gk) this.A03, (1Pz) this.A01);
                } else if (this.A05.length() == 0) {
                    handlerA07 = 001.A07();
                    runnableC6288N9p = new RunnableC6288N9p((2Gk) this.A03, (1Pz) this.A00);
                }
                handlerA07.post(runnableC6288N9p);
            }
        }
        return Unit.INSTANCE;
    }
}
