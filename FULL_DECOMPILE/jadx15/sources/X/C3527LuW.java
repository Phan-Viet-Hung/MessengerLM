package X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LuW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3527LuW extends 1NX {
    public static final 20V A06 = 20V.A02;
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public Function1 A05;

    private final 2QO A03(65P r39, 2Vu r40) {
        CharSequence charSequence = this.A04;
        20V r18 = A06;
        2QF r16 = 2QF.A0I;
        MigColorScheme migColorScheme = this.A03;
        int i = 4HX.A1X(r40) ? Integer.MAX_VALUE : this.A00;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.A03.Cyd());
        String strA0I = 2ZT.A0I(r39, 2132036221);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strA0I);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, spannableStringBuilder.length(), 33);
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, truncateAt, 1VA.A03, new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r40, this, 98)), (1Rt) null, 2Qs.A08, 2QN.A04, r16, (5Dq) null, r18, migColorScheme, (4Yd) null, (4Yc) null, charSequence, spannableStringBuilder, charSequence, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, true, true, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r22) throws 0Up {
        float f;
        csz.A0q(r22, 0);
        CharSequence charSequence = this.A04;
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        r22.A09(-1550859596, 0);
        try {
            2Vu r3 = 2Vk.A01(r22, L75.A04(118), 1OA.A00);
            if (!Fv8.A1W(r22, r3)) {
                return A03(r22, r3);
            }
            1PW r6 = r22.A0D.A0E;
            2RE r2 = 3su.A00.G1K(2R4.A06(A06));
            2RC r1 = r2.A02;
            if (r1 instanceof 2RC) {
                f = r1.A00;
            } else {
                if (!(r1 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                f = ((C1662L9d) r1).A00 * r2.A00;
            }
            return new 1Ro(A03(r22, r3), 2H1.A0A(1Rt.A02, ((long) (r6.A04(f) * (this.A01 - 1))) | 9221401712017801216L), (9B0) null, (XLx) null, (Integer) null, NPT.A01(16), (Function3) null, 1, 2J6.A0U(), 9221401712017801216L, false, false, true, false, true, true);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
