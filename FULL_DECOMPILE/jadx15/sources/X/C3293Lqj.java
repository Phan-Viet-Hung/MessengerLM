package X;

import android.graphics.drawable.GradientDrawable;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: renamed from: X.Lqj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3293Lqj extends 1NX {
    public static final DecelerateInterpolator A03 = new DecelerateInterpolator();
    public FbUserSession A00;
    public P3X A01;
    public MontageCard A02;

    public 1Jx render(2Gk r31) {
        int dimensionPixelOffset;
        csz.A0q(r31, 0);
        r31.A09(641997059, 0);
        try {
            2Vu r5 = L75.A01(r31, 44);
            r31.A09(641997060, 0);
            2mc.A01(r31, C6608NOf.A01(106), new Object[]{r5.getValue()});
            r31.A07();
            SlB slB = (SlB) 195.A02(99193);
            4Xp r8 = (4Xp) 195.A02(65605);
            1PS r2 = r31.A0D;
            int iA08 = ((int) (slB.A08() - (2.0f * r2.A04().getDimension(2132410376)))) / 3;
            int i = (int) (iA08 * 1.7777778f);
            1PW r6 = r2.A0E;
            1PU r3 = r6.A03;
            Number number = (Number) r3.A01.get(2132410383);
            if (number != null) {
                dimensionPixelOffset = number.intValue();
            } else {
                dimensionPixelOffset = r6.A02.getDimensionPixelOffset(2132410383);
                r3.A00(2132410383, Integer.valueOf(dimensionPixelOffset));
            }
            Integer num = 0Rv.A0K;
            MontageCard montageCard = this.A02;
            String strArk = r8.Ark(num, montageCard.A06);
            8YA r1 = new 8YA();
            r1.A00(0.0f);
            9A6 r4 = new 9A6(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 855638016});
            20X r9 = 1Rt.A02;
            1Rt r20 = 4bK.A02(r2, 20Y.A0E(20Y.A0W(20Y.A0T(r9, new NcS(this, 57)), C6614NOl.A03(r5, 144)), 4HX.A1X(r5) ? 0.9f : 1.0f), "press");
            ArrayList arrayListA0z = 001.A0z();
            8Y9 r14 = new 8Y9(r2, new 8Y8());
            FbUserSession fbUserSession = this.A00;
            8Y8 r13 = r14.A01;
            r13.A00 = fbUserSession;
            BitSet bitSet = r14.A02;
            bitSet.set(0);
            r13.A02 = montageCard;
            bitSet.set(1);
            r13.A03 = false;
            r14.A18(iA08);
            r14.A0z(i);
            r13.A01 = r1;
            arrayListA0z.add(r14.A23());
            1Rt r0 = Fv4.A0R(Fv3.A0W(r9, iA08), dimensionPixelOffset);
            2ZX r10 = 2ZX.A02;
            1Rt r11 = 20Y.A02(r4, 2QL.A08(2QL.A0U(r0, r10), 1S9.A06(9221401712017801216L)));
            ArrayList arrayListA0z2 = 001.A0z();
            2RU r7 = 1Rq.A04(r2, 2132869652);
            r7.A1k(r10);
            r7.A2K(strArk);
            r7.A18(iA08);
            r7.A0z(dimensionPixelOffset);
            r7.A1g(2J8.A02, 2132410395);
            r7.A2J(2QN.A02);
            Fv3.A1S(r7, arrayListA0z2);
            arrayListA0z.add(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
