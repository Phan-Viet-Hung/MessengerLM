package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LG1 extends 1nz {
    public WeakReference A00;
    public WeakReference A01;
    public WeakReference A02;
    public final SimpleDateFormat A07 = new SimpleDateFormat("mm:ss.SSS", Locale.US);
    public final Date A08 = new Date();
    public final AtomicBoolean A09 = 7Bs.A13();
    public final 0MK A03 = 18v.A00(65598);
    public final fo4 A04 = (fo4) 195.A02(99337);
    public final cto A05 = new dSg(this, 1);
    public final Runnable A0A = new N81(this);
    public final Runnable A06 = new N80(this);

    public static final void A00(LG1 lg1) {
        WeakReference weakReference;
        WeakReference weakReference2 = lg1.A00;
        if (weakReference2 == null || weakReference2.get() == null || (weakReference = lg1.A02) == null || weakReference.get() == null) {
            return;
        }
        csz.A0p(weakReference2);
        Object obj = weakReference2.get();
        csz.A0p(obj);
        ((TextView) obj).setText(" ");
        WeakReference weakReference3 = lg1.A00;
        csz.A0p(weakReference3);
        Object obj2 = weakReference3.get();
        csz.A0p(obj2);
        ((View) obj2).setVisibility(8);
        WindowManager windowManager = ((1nz) lg1).A08;
        WeakReference weakReference4 = lg1.A02;
        csz.A0p(weakReference4);
        windowManager.removeView((View) weakReference4.get());
        WeakReference weakReference5 = lg1.A02;
        csz.A0p(weakReference5);
        View view = (View) weakReference5.get();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 24, -3);
        layoutParams.gravity = 51;
        windowManager.addView(view, layoutParams);
    }

    public LCM A01() {
        Context context = ((1nz) this).A07;
        LinearLayout linearLayout = new LinearLayout(context);
        AbstractC1601L6u.A1I(linearLayout, -1, -2);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setTextSize(8.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.MONOSPACE);
        AbstractC1600L6t.A1P(textView, 1);
        textView.setGravity(5);
        this.A00 = 18k.A10(textView);
        LCM lcm = new LCM(context);
        lcm.setVisibility(8);
        Dhh.A14(lcm, Color.argb(128, 0, 0, 0));
        AbstractC1600L6t.A1P(lcm, 1);
        lcm.setTextSize(8.0f);
        this.A01 = 18k.A10(lcm);
        linearLayout.addView(textView);
        linearLayout.addView(lcm);
        this.A02 = 18k.A10(linearLayout);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 24, -3);
        layoutParams.gravity = 51;
        ((1nz) this).A08.addView(linearLayout, layoutParams);
        return lcm;
    }

    public void A03(FbUserSession fbUserSession, MY1 my1, String str) {
        csz.A0n(fbUserSession);
        this.A04.FM7(this.A05);
        super.A03(fbUserSession, my1, str);
    }

    public final void A07(boolean z) {
        this.A09.set(z);
        ((1nz) this).A02.post(this.A0A);
    }
}
