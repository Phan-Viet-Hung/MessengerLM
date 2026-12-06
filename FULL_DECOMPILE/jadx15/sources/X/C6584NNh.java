package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6584NNh extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6584NNh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A01 = obj2;
        this.A05 = obj3;
        this.A00 = i;
        this.A06 = obj;
        this.A03 = obj6;
        this.A02 = obj4;
        this.A04 = obj5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.$t;
        boolean zA1V = 001.A1V(obj);
        if (i != 0) {
            Zyc zyc = (Zyc) this.A01;
            String str = zyc.A0C;
            List list = zyc.A0I;
            C2480Lco c2480Lco = (C2480Lco) this.A05;
            int i2 = this.A00;
            Tkc tkc = (Tkc) this.A06;
            2Qp r0 = Tkc.A1i;
            MigColorScheme migColorScheme = tkc.A0Q;
            Function1 function1 = (Function1) this.A03;
            C5228Mk7 c5228Mk7 = (C5228Mk7) this.A02;
            C4681MZi c4681MZi = (C4681MZi) this.A04;
            Fv6.A1Z(list, c2480Lco, migColorScheme);
            C3556Luz c3556Luz = new C3556Luz();
            c3556Luz.A05 = str;
            c3556Luz.A06 = list;
            c3556Luz.A01 = c2480Lco;
            c3556Luz.A00 = i2;
            c3556Luz.A04 = migColorScheme;
            c3556Luz.A08 = zA1V;
            c3556Luz.A07 = function1;
            c3556Luz.A02 = c5228Mk7;
            c3556Luz.A03 = c4681MZi;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3556Luz;
        }
        ToU toU = (ToU) this.A02;
        String str2 = toU.A0N;
        List list2 = toU.A0Z;
        C2480Lco c2480Lco2 = (C2480Lco) this.A05;
        int i3 = this.A00;
        Tkc tkc2 = (Tkc) this.A06;
        2Qp r1 = Tkc.A1i;
        MigColorScheme migColorScheme2 = tkc2.A0Q;
        Function1 function2 = (Function1) this.A01;
        C5228Mk7 c5228Mk8 = (C5228Mk7) this.A03;
        C4681MZi c4681MZi2 = (C4681MZi) this.A04;
        Fv6.A1Z(list2, c2480Lco2, migColorScheme2);
        C3556Luz c3556Luz2 = new C3556Luz();
        c3556Luz2.A05 = str2;
        c3556Luz2.A06 = list2;
        c3556Luz2.A01 = c2480Lco2;
        c3556Luz2.A00 = i3;
        c3556Luz2.A04 = migColorScheme2;
        c3556Luz2.A08 = zA1V;
        c3556Luz2.A07 = function2;
        c3556Luz2.A02 = c5228Mk8;
        c3556Luz2.A03 = c4681MZi2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3556Luz2;
    }
}
