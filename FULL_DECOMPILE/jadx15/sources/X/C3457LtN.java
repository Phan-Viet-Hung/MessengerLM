package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* JADX INFO: renamed from: X.LtN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3457LtN extends 1NX {
    public static final CallerContext A0B = CallerContext.A0A("ADSFacepile");
    public int A00;
    public int A01;
    public CallerContext A02;
    public 1Rt A03;
    public EnumC4077MAx A04;
    public MGS A05;
    public Integer A06;
    public Integer A07;
    public List A08;
    public List A09;
    public boolean A0A;

    public 1Jx render(2Gk r20) {
        int i;
        csz.A0q(r20, 0);
        r20.A09(977538759, 0);
        try {
            int i2 = 2;
            int iA00 = AbstractC4939Me9.A00(r20, this.A05);
            r20.A09(977538760, 0);
            int iA01 = AbstractC4939Me9.A00(r20, MGS.A0L);
            r20.A09(977538761, 0);
            int iA02 = AbstractC4939Me9.A00(r20, MGS.A0I);
            r20.A09(977538762, 0);
            int iA03 = AbstractC4939Me9.A00(r20, MGS.A0D);
            r20.A09(977538763, 0);
            Drawable drawableA07 = Fv6.A07(r20, L7X.A00(this, iA00, 25), new Object[]{Integer.valueOf(iA00), this.A06});
            r20.A09(977538764, 0);
            Drawable drawableA06 = Fv6.A06(r20, new NMB(iA02, 16), new Object[]{Integer.valueOf(iA02)});
            r20.A09(977538765, 0);
            2Qp r11 = (2Qp) NMB.A00(r20, new Object[]{Integer.valueOf(iA01)}, iA01, 15);
            r20.A07();
            r20.A09(977538766, 0);
            List list = this.A09;
            Integer numValueOf = Integer.valueOf(this.A00);
            int i3 = this.A01;
            Integer numValueOf2 = Integer.valueOf(i3);
            EnumC4077MAx enumC4077MAx = this.A04;
            List listA15 = Fv6.A15(r20, L7G.A03(this, 86), new Object[]{list, numValueOf, numValueOf2, enumC4077MAx});
            if (listA15.isEmpty() || i3 <= 0) {
                return null;
            }
            switch (this.A07.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i = 24;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 32;
                    break;
                default:
                    i = 16;
                    break;
            }
            boolean z = true;
            int i4 = 12;
            if (enumC4077MAx != EnumC4077MAx.DIAGONAL) {
                z = false;
                i4 = i - 4;
                i2 = 0;
            }
            int iA0C = (AbstractC1600L6t.A0C(listA15, 1) * i4) + i + (i2 * 2);
            int i5 = i;
            if (z) {
                i5 = iA0C;
            }
            return new 2IM(this.A03.A00(2Jv.A01(20Y.A0c(2QL.A0Q(Fv6.A0K(Fv5.A0P(1Rt.A02, iA0C), i5), (1S9) null, (Float) null, ANR.A0i(), (Float) null), false))), (2JS) null, (2JR) null, new C6590NNn(drawableA07, drawableA06, r11, this, listA15, i, i2, i4, iA03, z));
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
