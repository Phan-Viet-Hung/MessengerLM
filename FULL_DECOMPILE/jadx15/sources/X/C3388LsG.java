package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3388LsG extends 1NX {
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public 7HS A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;

    static {
        long jA0d = 2J6.A0d(72);
        A07 = jA0d;
        A08 = jA0d;
        A06 = 2J6.A0J();
    }

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        2IP gZk = null;
        int iA06 = AbstractC5346Mmq.A06(r43, MGY.A3K, null);
        r43.A09(-861535843, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r43, new NMB(iA06, 19), new Object[]{Integer.valueOf(iA06)});
            int iA07 = AbstractC5346Mmq.A06(r43, MGY.A07, null);
            int iA08 = AbstractC5346Mmq.A06(r43, MGY.A02, null);
            r43.A09(-861535842, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r43, new NMB(iA07, 18), new Object[]{Integer.valueOf(iA07)});
            int iA00 = (int) (Fv8.A00(r43) * 2.0f);
            r43.A09(-861535841, 0);
            GradientDrawable gradientDrawableA010 = Fv6.A09(r43, new Hhm(iA00, iA08, 6), new Object[]{Integer.valueOf(iA08)});
            Function0 function0 = this.A04 ? this.A03 : null;
            7HS r5 = this.A00;
            if (r5 != null) {
                2JS r18 = 2JS.A04;
                2JR r19 = 2JR.A03;
                20X r9 = 1Rt.A02;
                1Rt r14 = AbstractC1602L6v.A0Z(gradientDrawableA09, r9, A07);
                ArrayList arrayListA0z = 001.A0z();
                AbstractC1601L6u.A1R(Fv4.A0S(r9, A06), r5, AbstractC5346Mmq.A0N(r43, MGY.A2p, null), arrayListA0z);
                gZk = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                String str = this.A01;
                if (str != null) {
                    gZk = new GZk((ColorFilter) null, drawableA00, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str, (java.util.Map) null), (1Jx) null, Fv4.A0S(1Rt.A02, A07), MC9.PROFILE_PIC, (CharSequence) null, (Object) null, "MEmuProfileItemComponent", (Function1) null, 0, true, false, true, false, false);
                }
            }
            2JS r36 = 2JS.A04;
            20X r6 = 1Rt.A02;
            1Rt r32 = 20Y.A0T(r6, new FfV(function0, 104));
            ArrayList arrayListA0z2 = 001.A0z();
            if (gZk != null) {
                1Rt r110 = 2QL.A0U(Fv4.A0S(r6, A07), 2ZX.A03);
                ArrayList arrayListA0w = 18l.A0w(gZk);
                if (this.A05) {
                    arrayListA0w.add(new 2IP(20Y.A02(gradientDrawableA010, Fv7.A0W(Fv8.A0V(2QL.A06(r6), ANS.A07()))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                arrayListA0z2.add(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
            }
            String str2 = this.A02;
            MGV mgv = MGV.A0y;
            arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0B(AbstractC1603L6w.A0G(r6), A08), 1QN.A01, null, 1RT.A03, this.A05 ? MGY.A2d : MGY.A2p, mgv, GqK.A00, str2, null, null, null, null, null, 2, 2, 0, false, false, false, false));
            return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r36, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
