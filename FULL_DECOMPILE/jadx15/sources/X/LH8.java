package X;

import android.graphics.drawable.Drawable;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH8 extends AbstractC3495Ltz {
    public ady A00;
    public MEE A01;
    public AbstractC4307MKe A02;
    public String A03;

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r37, MM5 mm5) {
        boolean zA1Q = 18m.A1Q(r37, mm5);
        1PS r5 = r37.A0D;
        2JR r28 = 2JR.A03;
        2JS r27 = 2JS.A04;
        20X r1 = 1Rt.A02;
        Float fA0i = ANR.A0i();
        1Rt r3 = 20Y.A02((Drawable) null, 2QL.A0Q(r1, (1S9) null, fA0i, fA0i, (Float) null));
        MEE mee = this.A01;
        1Rt r7 = AbstractC1601L6u.A0T(2QL.A03(2H1.A0m(r3, Fv7.A0x(mee.horizontalPaddingDip), Fv7.A0x(mee.verticalPaddingDip))), mee.heightDip);
        r37.A09(8612581, 0);
        try {
            long jA07 = AbstractC5343Mmn.A07(mm5, mee.minWidthToken, r37);
            r37.A07();
            1Rt r0 = 20Y.A0f(2H1.A0D(r7, jA07), 4nZ.A00(r5.A0B));
            String str = this.A03;
            1Rt r22 = 2Jv.A07(r0, str);
            ArrayList arrayListA0z = 001.A0z();
            ady adyVar = this.A00;
            if (adyVar != null) {
                arrayListA0z.add(new C1834LHb(adyVar, this.A01.iconSize, EnumC4250MHz.FILLED, this.A02.A00, (L78) AbstractC1610L7d.A09(L78.A00, Fv5.A0r()), false));
            }
            AbstractC4307MKe abstractC4307MKe = this.A02;
            5Hc r6 = abstractC4307MKe.A02;
            1js r4 = abstractC4307MKe.A01;
            C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, null, null, null, null, zA1Q ? 1 : 0, 524223, 0L, false, false);
            Boolean boolValueOf = Boolean.valueOf(zA1Q);
            MXY mxy = new MXY();
            mxy.A00 = boolValueOf;
            mxy.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(new FDSText(r4, null, r6, mxy, MBF.ON_SURFACE, c2496Ld7, str));
            return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r37.A07();
            throw th;
        }
    }
}
