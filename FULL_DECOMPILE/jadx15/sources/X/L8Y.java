package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.ui.emoji.model.BasicEmoji;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8Y extends 1NX {
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public L8Y(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = z2;
        this.A03 = z3;
        this.A02 = z4;
        this.A04 = z;
    }

    public 1Jx render(2Gk r17) {
        int iA06;
        4O7 r8;
        1PS r6;
        Context context;
        String str;
        Drawable drawableEHL;
        csz.A0q(r17, 0);
        boolean z = this.A01;
        1KF r0 = 1KD.A00;
        if (z) {
            long jA0c = 2J6.A0c(22.0f);
            iA06 = 1KD.A01.A06(-r17.Fzs(jA0c), r17.Fzs(jA0c));
        } else {
            iA06 = 1KD.A01.A06(0, AbstractC1601L6u.A04(r17, 44.0f));
        }
        float f = iA06;
        r17.A09(2031848875, 0);
        try {
            1PX r13 = Fv7.A0Q(r17, f);
            r17.A09(2031848876, 0);
            1PX r15 = Fv7.A0Q(r17, this.A04 ? -20.0f : -80.0f);
            r17.A09(2031848877, 0);
            1PX r9 = Fv7.A0Q(r17, 1.0f);
            r17.A09(2031848878, 0);
            1PX r10 = Fv7.A0Q(r17, 0.0f);
            r17.A09(2031848879, 0);
            1PX r11 = Fv7.A0Q(r17, 0.2f);
            r17.A09(2031848880, 0);
            2np r12 = L75.A00(r17, 154);
            r17.A09(2031848881, 0);
            2Vw.A00(r17, new C1633L8a(5, r9, r11, r10, r12, r17, r13, this, r15), new Object[]{Unit.INSTANCE});
            20X r7 = Fv3.A0R(r17);
            1Rt r14 = 20Y.A0b(Fv4.A0N(r11, 5H5.A02(r10, 5H5.A00(r9, 5H5.A06(r15, 5H5.A05(r13, 2QL.A06(r7)))))), false);
            ArrayList arrayListA0z = 001.A0z();
            if (this.A03) {
                str = this.A00;
                int iA00 = Njh.A00(str);
                if (iA00 != -1) {
                    drawableEHL = r17.A0D.A0B.getDrawable(iA00);
                } else {
                    r8 = Fv7.A0y();
                    r6 = r17.A0D;
                    context = r6.A0B;
                }
                Fv7.A18(drawableEHL, r7, arrayListA0z, true);
                return Fv5.A0d(r14, arrayListA0z, false);
            }
            r8 = Fv7.A0y();
            r6 = r17.A0D;
            context = r6.A0B;
            str = this.A00;
            drawableEHL = r8.EHL(context, new BasicEmoji(str), AbstractC1601L6u.A03(r6, 1, 2J6.A0H()));
            Fv7.A18(drawableEHL, r7, arrayListA0z, true);
            return Fv5.A0d(r14, arrayListA0z, false);
        } catch (Throwable th) {
            r17.A07();
            throw th;
        }
    }
}
