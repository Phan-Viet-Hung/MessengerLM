package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6041Mzp implements InterfaceC6997NbQ {
    public adx A00;
    public adx A01;
    public EnumC4247MHw A02;
    public EnumC4249MHy A03;
    public 3IL A04;

    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) {
        boolean zA1S = 18m.A1S(context, ns1);
        int iA01 = AbstractC5250Mkc.A01(this.A04, ns1);
        boolean z = 18l.A09(context).getLayoutDirection() == zA1S;
        ViU viU = this.A01;
        if (viU == null || !z) {
            viU = this.A00;
        }
        Drawable drawableA02 = 2KU.A02(18l.A0A(context), AbstractC1602L6v.A0S().At8(context, viU, this.A02, this.A03), iA01);
        int i = this.A02.mSizeDp;
        MNA mna = new MNA();
        mna.A01 = drawableA02;
        mna.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mna;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6041Mzp) {
                C6041Mzp c6041Mzp = (C6041Mzp) obj;
                if (this.A00 != c6041Mzp.A00 || this.A03 != c6041Mzp.A03 || this.A02 != c6041Mzp.A02 || this.A04 != c6041Mzp.A04 || this.A01 != c6041Mzp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A04, 002.A05(this.A02, 002.A05(this.A03, 18k.A07(this.A00)))) + 002.A04(this.A01);
    }

    public String toString() {
        adx adxVar = this.A00;
        EnumC4249MHy enumC4249MHy = this.A03;
        EnumC4247MHw enumC4247MHw = this.A02;
        3IL r3 = this.A04;
        adx adxVar2 = this.A01;
        StringBuilder sbA0t = 001.A0t(adxVar, "CdsIconVariant(iconName=");
        sbA0t.append(", iconVariant=");
        sbA0t.append(enumC4249MHy);
        sbA0t.append(", iconSize=");
        sbA0t.append(enumC4247MHw);
        sbA0t.append(", iconColor=");
        sbA0t.append(r3);
        return 18n.A0U(adxVar2, ", rtlIconName=", sbA0t);
    }
}
