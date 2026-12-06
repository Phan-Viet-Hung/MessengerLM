package X;

import com.facebook.fds.FDSButton;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MZy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4691MZy {
    public final Integer A00;
    public final String A01;
    public final Function1 A02;
    public final boolean A03;
    public final boolean A04;

    public C4691MZy(Integer num, String str, Function1 function1, boolean z, boolean z2) {
        csz.A0n(str);
        this.A01 = str;
        this.A00 = num;
        this.A02 = function1;
        this.A04 = z;
        this.A03 = z2;
    }

    public final LGL A00(1PS r7, Integer num, Integer num2) {
        MDy mDy;
        LGL lgl = new LGL(r7);
        String str = this.A01;
        lgl.A0a(str);
        lgl.A0A = this.A03;
        lgl.A0X(FDSButton.A03(this.A00));
        lgl.A07 = new 2LP((1PS) null, (Function0) null, this.A02);
        lgl.A0P(str);
        lgl.A0B = this.A04;
        ((AbstractC1833LGz) lgl).A03 = null;
        ((AbstractC1833LGz) lgl).A00 = lgl.A0A(null);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            mDy = iIntValue != 1 ? MDy.A04 : MDy.A03;
        } else {
            mDy = MDy.A02;
        }
        lgl.A04 = mDy;
        lgl.A06 = num2.intValue() != 0 ? EnumC4139MDi.A02 : EnumC4139MDi.A03;
        return lgl;
    }
}
