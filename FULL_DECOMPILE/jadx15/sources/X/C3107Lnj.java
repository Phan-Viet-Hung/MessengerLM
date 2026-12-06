package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lnj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3107Lnj extends 1NX {
    public L9P A00;
    public L9P A01;
    public MBS A02;
    public Boolean A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        r26.A09(944925792, 0);
        try {
            2Vu r3 = C6567NMp.A03(r26, 22);
            1Rt r15 = 20Y.A0S(2H1.A0N(1Rt.A02, Fv5.A0l()), "login_form_login_btn");
            2JS r19 = 2JS.A0C;
            2JR r20 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r26, 2132027262);
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            boolean z = this.A08;
            arrayListA0z.add(new C3442Lt8(EnumC4249MHy.FILLED, null, null, this.A06 ? new M3M(2ZT.A0I(r26, 2132020094)) : M3N.A00, strA0I, num, num2, num2, C6571NMt.A02(r3, r26, this, 82), z));
            return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
