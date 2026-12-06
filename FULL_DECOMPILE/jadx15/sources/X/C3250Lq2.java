package X;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3250Lq2 extends 1NX {
    public static final Handler A02 = 001.A07();
    public 09m A00;
    public FtS A01;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        FtS ftS = this.A01;
        1PS r1 = r38.A0D;
        Context context = r1.A0B;
        Drawable drawableCVM = ftS.CVM(context);
        drawableCVM.setColorFilter(2KU.A00(Fv5.A01(1js.A1e, r1)));
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        csz.A0n(context);
        int iA04 = new 1k7(context, (SparseIntArray) null).A04(1js.A12);
        csz.A0n(context);
        gradientDrawableA09.setColor(AbstractC1602L6v.A0L(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new 1k7(context, (SparseIntArray) null).A04(1js.A1B), iA04));
        20X r9 = 1Rt.A02;
        1Rt r24 = C6610NOh.A00(20Y.A02(ERM.A00(context) ? gradientDrawableA09 : null, Fv6.A0O(2H1.A02(Fv5.A0R(r9, 56.0f)), 2J6.A0W())), this, 66);
        2JS r29 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        Fv7.A18(drawableCVM, AbstractC1601L6u.A0W(Fv6.A0X(Fv4.A0S(r9, 2J6.A0N()), 2J6.A0V()), r38, 2132541598), arrayListA0z, true);
        String strBXe = ftS.BXe(context);
        arrayListA0z.add(new FDSText(1js.A1h, (L78) L78.A02(L78.A00, null, null, Fv6.A0r(), null, null, null).A0K(), 5Hc.A0H, null, new C2496Ld7(TextUtils.TruncateAt.END, null, null, null, null, null, 1, 524215, 0L, false, false), strBXe));
        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
