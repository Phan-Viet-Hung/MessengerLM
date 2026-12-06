package X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LuP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3520LuP extends 1NX {
    public static final CallerContext A05 = CallerContext.A0A("StatusBubbleGifElementComponent");
    public final float A00;
    public final float A01;
    public final float A02;
    public final StatusElementModel.StatusGifElementModel A03;
    public final C5326MmW A04;

    public C3520LuP(StatusElementModel.StatusGifElementModel statusGifElementModel, C5326MmW c5326MmW, float f, float f2, float f3) {
        csz.A0n(statusGifElementModel);
        this.A03 = statusGifElementModel;
        this.A02 = f;
        this.A01 = f2;
        this.A00 = f3;
        this.A04 = c5326MmW;
    }

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        Uri uri = Uri.parse(this.A03.A05);
        float f = this.A01;
        float fA03 = AbstractC1602L6v.A03(r27, f);
        9A6 r6 = 9A6.A00();
        r6.setColor(0);
        r6.setCornerRadius(fA03);
        1PS r9 = r27.A0D;
        8f2 r4 = 8f0.A05(r9);
        r4.A28(A05);
        float f2 = this.A02;
        r4.A0S(f2);
        r4.A0f(f2);
        2IP r14 = null;
        Fv4.A0y(uri, r4, (java.util.Map) null);
        2Qr r0 = HqC.A0K();
        r0.A0W = true;
        ANS.A1A(r4, r0);
        C5326MmW c5326MmW = this.A04;
        if (c5326MmW != null) {
            r4.A25(new LIB(c5326MmW, this, 4));
        }
        8f0 r11 = Fv5.A0C(r4);
        float f3 = this.A00;
        if (f3 > 0.0f) {
            1Rt r5 = Fv7.A0X(2QL.A0E(AbstractC1600L6t.A0S(), Fv7.A0w(-f3)), (2.0f * f3) + f2);
            9BM r3 = 1Oi.A01(r9);
            2J8 r1 = 2J8.A02;
            r3.A06(r1, f3);
            r3.A07(r1, Fv5.A01(1js.A0M, r9));
            r14 = new 2IP(AbstractC1602L6v.A0a(r3, r5, f), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        20X r7 = 1Rt.A02;
        1Rt r8 = 20Y.A0B(20Y.A0S(r7, "StatusBubbleGifElement"));
        ArrayList arrayListA0z = 001.A0z();
        Fv6.A1a(new 2IP(20Y.A0B(20Y.A0d(20Y.A02(r6, Fv7.A0X(r7, f2)), true)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r11), false), r14, arrayListA0z);
        return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
