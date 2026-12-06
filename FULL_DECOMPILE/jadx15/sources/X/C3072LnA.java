package X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LnA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3072LnA extends 1NX {
    public 1Rt A00;
    public MigColorScheme A01;
    public String A02;
    public List A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x012a  */
    public 1Jx render(2Gk r54) throws 0Up {
        float f;
        boolean z;
        boolean z2;
        csz.A0q(r54, 0);
        r54.A09(-1258358617, 0);
        try {
            Function1 function1A02 = C6614NOl.A02(r54, this, 38);
            r54.A09(-1258358616, 0);
            2np r2 = Fv3.A0Q(r54, C1629L7w.A03(function1A02, 54));
            r54.A09(-1258358615, 0);
            String str = this.A02;
            C1629L7w.A04(r54, r2, new Object[]{str}, 53);
            r54.A07();
            r54.A09(-1258358614, 0);
            boolean z3 = this.A07;
            C6569NMr.A04(r54, r2, this, new Object[]{Boolean.valueOf(z3)}, 64);
            r54.A07();
            r54.A09(-1258358613, 0);
            Function1 function1A03 = C6614NOl.A02(r54, this, 39);
            r54.A09(-1258358612, 0);
            Function1 function1A04 = C6614NOl.A02(r54, this, 40);
            r54.A09(-1258358611, 0);
            List list = this.A03;
            MigColorScheme migColorScheme = this.A01;
            Function1 function1 = this.A06;
            CharSequence charSequence = (CharSequence) 2Gp.A00(r54, C6569NMr.A03(function1A04, this, 65), new Object[]{str, list, migColorScheme, function1A04, Boolean.valueOf(001.A1T(function1))});
            r54.A07();
            String strA0I = 2ZT.A0I(r54, 2132020742);
            r54.A09(-1258358610, 0);
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) 2Gp.A00(r54, new C6508NKh(strA0I, 2), new Object[]{strA0I});
            r54.A07();
            if (str.length() == 0) {
                return null;
            }
            if (!z3) {
                20V r12 = MV1.A00;
                2QF r10 = 2QF.A0C;
                if (!list.isEmpty()) {
                    z2 = function1 != null;
                }
                return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 20Y.A0T(this.A00, function1A03), (2Qs) null, 2QN.A04, r10, (5Dq) null, r12, migColorScheme, (4Yd) null, (4Yc) null, charSequence, spannableStringBuilder, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, z2, false, false, false, false, false);
            }
            1PW r8 = r54.A0D.A0E;
            3su r7 = 3su.A00;
            20V r33 = MV1.A00;
            2RE r9 = r7.G1K(2R4.A06(r33));
            2RC r11 = r9.A02;
            if (r11 instanceof 2RC) {
                f = r11.A00;
            } else {
                if (!(r11 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                f = ((C1662L9d) r11).A00 * r9.A00;
            }
            int iA04 = r8.A04(f * 10.0f);
            2QF r31 = 2QF.A0C;
            if (!list.isEmpty()) {
                z = function1 != null;
            }
            return new 1Ro(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 20Y.A0T(1Rt.A02, function1A03), (2Qs) null, 2QN.A04, r31, (5Dq) null, r33, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, z, false, false, false, false, false), 2H1.A0A(this.A00, Fv5.A06(iA04)), new C5739Mul(r2), (fum) null, (Function3) null, 24572, false, false, false, false, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
