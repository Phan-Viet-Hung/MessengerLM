package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LkL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2897LkL extends 1NX {
    public int A00;
    public Uri A01;
    public 1Rt A02;
    public C6403NEb A03;

    public 1Jx render(2Gk r40) {
        csz.A0q(r40, 0);
        MGY mgy = MGY.A3N;
        C6403NEb c6403NEb = this.A03;
        String str = c6403NEb.A0S;
        int iA06 = AbstractC5346Mmq.A06(r40, mgy, str);
        r40.A09(-893393631, 0);
        try {
            9A6 r0 = AbstractC1602L6v.A0g(r40, new NMB(iA06, 22), new Object[]{Integer.valueOf(iA06)});
            20X r5 = 1Rt.A02;
            int i = this.A00;
            long jA04 = Fv3.A04(i);
            1Rt r25 = AbstractC1602L6v.A0Z(r0, r5, jA04);
            2JS r30 = 2JS.A04;
            2JR r31 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1601L6u.A1R(Fv7.A0X(r5, i * 0.6f), 7HS.A2C, AbstractC5346Mmq.A0N(r40, MGY.A2p, str), arrayListA0z);
            GZk gZk = new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z, false);
            1Rt r28 = Fv4.A0S(this.A02, jA04);
            ArrayList arrayListA0z2 = 001.A0z();
            Uri uri = this.A01;
            if (uri != null) {
                gZk = new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A03(uri, c6403NEb.A0V), gZk, Fv4.A0S(r5, jA04), MC9.PROFILE_PIC, (CharSequence) null, uri, "MetaAIListAvatar", (Function1) null, 0, true, false, true, true, false);
            }
            arrayListA0z2.add(gZk);
            return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
