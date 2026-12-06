package X;

import android.graphics.Color;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2956LlI extends 1NX {
    public C4647MXv A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r35) {
        2JS r16 = Fv3.A0r(r35, 0);
        2JR r17 = 2JR.A03;
        1Rt r11 = 20Y.A0S(1Rt.A02, "reg_btn");
        C4647MXv c4647MXv = this.A00;
        if (c4647MXv != null) {
            1S9 r0 = c4647MXv.A00;
            r11 = r0 != null ? 2H1.A0C(r11, r0.A00) : 2H1.A03(r11, 10.0f);
        }
        ArrayList arrayListA0z = 001.A0z();
        r35.A08(189264133);
        try {
            2Vu r32 = C6567NMp.A03(r35, 21);
            1PS r5 = r35.A0D;
            Object objA0L = r5.A0L(C5090Mgp.class);
            if (objA0L == null) {
                throw 001.A0Q("Required value was null.");
            }
            Object objA0L2 = r5.A0L(C5283MlA.class);
            if (objA0L2 == null) {
                throw 001.A0Q("Required value was null.");
            }
            String strA0I = 2ZT.A0I(r35, 2132021833);
            C4647MXv c4647MXv2 = this.A00;
            Integer num = c4647MXv2 != null ? c4647MXv2.A01 : 0Rv.A01;
            Integer num2 = 0Rv.A01;
            Integer num3 = 0Rv.A00;
            boolean z = this.A04;
            3IL r7 = 3IL.A09;
            int iRgb = Color.rgb(0, 100, 224);
            int iRgb2 = Color.rgb(69, 153, 254);
            M3L m3l = new M3L();
            m3l.A01 = iRgb;
            m3l.A00 = iRgb2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C4745Max c4745Max = new C4745Max();
            c4745Max.A01 = m3l;
            c4745Max.A00 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(new C3442Lt8(EnumC4249MHy.FILLED, null, c4745Max, 4HX.A1X(r32) ? new M3M(2ZT.A0I(r35, 2132020094)) : M3N.A00, strA0I, num, num2, num3, new C6554NMc(17, objA0L, objA0L2, this, r32, r35), z));
            return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
