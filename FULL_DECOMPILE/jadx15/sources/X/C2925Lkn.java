package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lkn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2925Lkn extends 1NX {
    public C4311MKi A00;
    public C5773MvJ A01;
    public MigColorScheme A02;
    public Function0 A03;
    public 1X3 A04;

    public 1Jx render(2Gk r53) {
        1Rt r41;
        8g5 r11;
        csz.A0q(r53, 0);
        C4311MKi c4311MKi = this.A00;
        Context context = r53.A0D.A0B;
        boolean z = false;
        csz.A0q(context, 0);
        if (18n.A1W(context, c4311MKi.A01) && !18n.A1W(context, c4311MKi.A02) && 18m.A1b(c4311MKi.A00)) {
            z = true;
        }
        r53.A09(-516791023, 0);
        try {
            2np r12 = L75.A00(r53, 30);
            r53.A09(-516791022, 0);
            2Vu r4 = L75.A01(r53, 31);
            r53.A09(-516791021, 0);
            C5773MvJ c5773MvJ = this.A01;
            Object objA01 = C1629L7w.A01(r53, this, new Object[]{c5773MvJ}, 128);
            r53.A07();
            r53.A09(-516791020, 0);
            Function0 function0A11 = Fv3.A11(r53, C1629L7w.A03(r4, 126));
            r53.A09(-516791019, 0);
            Function0 function0A12 = Fv3.A11(r53, C1629L7w.A03(r4, 127));
            r53.A09(-516791018, 0);
            C6569NMr.A04(r53, objA01, this, new Object[]{c5773MvJ, objA01}, 109);
            r53.A07();
            r53.A09(-516791017, 0);
            Function1 function1A01 = 2Vi.A01(r53, L8U.A00(function0A11, r12, this, function0A12, 19));
            boolean zA1W = Fv8.A1W(r53, r4);
            20X r5 = 1Rt.A02;
            if (zA1W) {
                r41 = 20Y.A0T(2QR.A06(2QR.A07(Fv4.A0V(Fv3.A0U(20Y.A0N(2H1.A02(r5), 1S9.A06(2J6.A0F()))), r53, 2132018074), C6616NOn.A02(objA01, this, 69), 0.0f, 0.0f), C6616NOn.A02(objA01, this, 70), 0.0f, 0.0f), function1A01);
            } else {
                1Rt r7 = 2H1.A02(r5);
                L75 l75A04 = L75.A04(29);
                Object[] objArrA1Y = 001.A1Y(4);
                r41 = Fv8.A0X(r7, 8fz.A04, C5931Mxs.A00, objArrA1Y, l75A04);
            }
            MigColorScheme migColorScheme = this.A02;
            int iFZ9 = migColorScheme.FZ9(2HT.A0K);
            20V r8 = 20V.A0A;
            String strA0I = 2ZT.A0I(r53, 2132018075);
            r53.A09(-516791016, 0);
            Drawable drawableA06 = Fv6.A06(r53, new L7X(r53, iFZ9, 15), new Object[]{Integer.valueOf(iFZ9)});
            csz.A0p(drawableA06);
            2JS r46 = 2JS.A04;
            2JR r47 = 2JR.A03;
            1S9 r42 = 1S9.A06(2J6.A0a());
            ArrayList arrayListA0z = 001.A0z();
            Fv7.A18(drawableA06, 2Jv.A03(Fv4.A0S(r5, 2J6.A0W())), arrayListA0z, true);
            if (z) {
                float fA04 = AbstractC1600L6t.A04(r8);
                r11 = new 8g5(Fv5.A07(context, r8), 2Jv.A03(r5), migColorScheme, strA0I, Integer.valueOf(migColorScheme.FZ9(2QF.A0D)), fA04, AbstractC1601L6u.A04(r53, 57.0f), AbstractC1601L6u.A04(r53, 18.0f), 1, true);
            } else {
                2QF r19 = 2QF.A0D;
                r11 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r19, (5Dq) null, r8, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
            }
            arrayListA0z.add(r11);
            return new 2JV(r41, r42, (1S9) null, (1S9) null, (2JS) null, r46, r47, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
