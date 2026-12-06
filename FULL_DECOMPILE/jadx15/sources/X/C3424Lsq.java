package X;

import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3424Lsq extends 1NX {
    public static final 5lx A08;
    public 1Rt A00;
    public MQA A01;
    public MPK A02;
    public MB0 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    static {
        Interpolator interpolator = 1QY.A00;
        A08 = new 2mZ(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f), 160);
    }

    public 1Jx render(2Gk r30) {
        1QY r7;
        csz.A0q(r30, 0);
        MPK mpk = this.A02;
        boolean zA1W = 001.A1W(mpk.A00, 0Rv.A00);
        String strA0b = 0SF.A0b(mpk.A01, "_bubble_size");
        r30.A09(-454468242, 0);
        if (zA1W) {
            try {
                r7 = 1QY.A05(2mH.A03, strA0b);
                r7.A07(new 61W[]{2ae.A08, 2ae.A01, 2ae.A09});
                r7.A03(A08);
            } catch (Throwable th) {
                r30.A07();
                throw th;
            }
        } else {
            r7 = null;
        }
        2mc.A00(r30, r7);
        r30.A07();
        r30.A09(-454468241, 0);
        MQA mqa = this.A01;
        List list = mqa.A0B;
        Integer numValueOf = Integer.valueOf(mqa.A01);
        Drawable drawableA07 = Fv6.A07(r30, C1664L9f.A03(r30, this, 143), new Object[]{list, numValueOf, mqa.A09});
        r30.A09(-454468240, 0);
        1Rt r19 = 4bK.A01(r30.A0D, 2H1.A0m(20Y.A0c(20Y.A0L(20Y.A02(drawableA07, 2H1.A0Y(2H1.A05(Fv3.A0R(r30), mqa.A00), Fv7.A0x(mqa.A05), Fv7.A0x(mqa.A02))), (AU3) C1618L7l.A01(r30, this, new Object[]{numValueOf}, 11)), true), Fv7.A0x(mqa.A03), Fv7.A0x(mqa.A07)), strA0b);
        2JR r17 = zA1W ? 2JR.A05 : 2JR.A06;
        1Rt r11 = 20Y.A0b(2H1.A02(this.A00), false);
        ArrayList arrayListA0z = 001.A0z();
        2JS r23 = 2JS.A07;
        2JR r24 = 2JR.A03;
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C3248Lq0(mqa.A08, C6565NMn.A00(this, 34, zA1W)));
        arrayListA0z.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, r23, r24, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r17, (5tT) null, (String) null, arrayListA0z, false);
    }
}
