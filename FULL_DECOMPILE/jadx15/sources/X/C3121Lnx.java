package X;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3121Lnx extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public 5nA A05;
    public 1Rt A06;
    public NTT A07;
    public List A08;
    public int[] A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r18) throws 0S4 {
        csz.A0q(r18, 0);
        List list = this.A08;
        ArrayList arrayListA02 = 39B.A02(list);
        int iA0B = 0;
        for (Object obj : list) {
            int i = iA0B + 1;
            if (iA0B < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            CharSequence charSequence = (CharSequence) obj;
            int[] iArr = this.A09;
            int i2 = iArr != null ? iArr[iA0B] : 0;
            boolean zA0q = 002.A0q(iA0B, this.A00);
            Rect rect = C3448LtE.A0A;
            NTT ntt = this.A07;
            Context context = r18.A0D.A0B;
            int iCov = ntt.Cov(context, zA0q);
            int i3 = this.A02;
            int iCou = ntt.Cou(context);
            5nA r3 = this.A05;
            1Rt r2 = 2H1.A0U(1Rt.A02, Fv7.A0x(this.A03));
            int size = list.size();
            csz.A0h(charSequence);
            C3448LtE c3448LtE = new C3448LtE();
            c3448LtE.A00 = iA0B;
            c3448LtE.A03 = iCov;
            c3448LtE.A05 = i2;
            c3448LtE.A04 = i3;
            c3448LtE.A08 = charSequence;
            c3448LtE.A09 = zA0q;
            c3448LtE.A01 = iCou;
            c3448LtE.A06 = r3;
            c3448LtE.A07 = r2;
            c3448LtE.A02 = size;
            iA0B = AbstractC1600L6t.A0B(c3448LtE, arrayListA02, i);
        }
        int iA02 = Fv5.A02(r18, this.A01);
        1Rt r0 = Fv7.A0b(2H1.A0U(1Rt.A02, 1S9.A06(2J6.A0Y())), C1612L7f.A03(this, 27));
        1P0 c3280LqW = new C3280LqW();
        c3280LqW.A02 = arrayListA02;
        c3280LqW.A00 = iA02;
        c3280LqW.A01 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        02y[] r4 = Fv9.A1b();
        1Rt r1 = this.A06;
        if (r1 != null) {
            c3280LqW = Fv7.A0c(c3280LqW, r1, 2IW.A00(r18.A0D));
        }
        return Fv3.A0Y(c3280LqW, (02y[]) null, r4);
    }
}
