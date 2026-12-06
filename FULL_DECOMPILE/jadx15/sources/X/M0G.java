package X;

import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0G extends 4zs {
    public int A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;

    public 1Jx A03(1PS r20, int i, int i2) {
        20X r3 = Fv3.A0S(r20, 0);
        1Rt r2 = 2QL.A0Q(Fv7.A0X(r3, i2), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        if (this.A03 != null) {
            r2 = 20Y.A0W(r2, C6614NOl.A03(this, 128));
        }
        2JR r14 = 2JR.A03;
        2JS r13 = 2JS.A04;
        1Rt r8 = r3.A00(r2);
        ArrayList arrayListA0z = 001.A0z();
        2KG r4 = 2KB.A04(r20);
        r4.A25(this.A00);
        r4.A23(i);
        r4.A27(ImageView.ScaleType.CENTER_INSIDE);
        r4.A0f(32.0f);
        r4.A0S(i2);
        r4.A0p(4.0f);
        r4.A0q(12.0f);
        r4.A1I(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 129)));
        r4.A1T(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 130)));
        r4.A1m(this.A01);
        Fv3.A1N(r4);
        r4.A1q(this.A02);
        r4.A0R(0.0f);
        Fv7.A1H(r4, arrayListA0z);
        return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
    }

    public String A04() {
        return "NarrowStaticMetaAiTitleBarButton";
    }
}
