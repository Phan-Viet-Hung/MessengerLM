package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Locale;

/* JADX INFO: renamed from: X.Mfy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5047Mfy {
    public static int A00(Object obj, C6610NOh c6610NOh) {
        return ((Number) c6610NOh.invoke(obj)).intValue();
    }

    public void A01(Activity activity, Runnable runnable, Runnable runnable2, Runnable runnable3, String str, String str2, String str3, String str4) {
        csz.A0g(str3);
        csz.A0h(str4);
        HvU hvUA05 = Fv7.A0p().A05(activity);
        Context context = ((Vv3) hvUA05).A00.A0Q;
        C6610NOh c6610NOhA03 = C6610NOh.A03(context, 0);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        int iChL = migColorSchemeA0H.ChL();
        int iCyd = migColorSchemeA0H.Cyd();
        int iBdp = migColorSchemeA0H.Bdp();
        int iC4J = migColorSchemeA0H.C4J();
        Vwa vwa = new Vwa(0);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        TextView textView = new TextView(context);
        Locale locale = Locale.ROOT;
        textView.setText(str3.toUpperCase(locale));
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(iBdp);
        AbstractC1600L6t.A1P(textView, 1);
        textView.setGravity(16);
        textView.setPadding(A00(16, c6610NOhA03), 0, A00(16, c6610NOhA03), 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = A00(16, c6610NOhA03);
        textView.setLayoutParams(layoutParams2);
        textView.setMinHeight(A00(48, c6610NOhA03));
        textView.setBackgroundResource(typedValue.resourceId);
        064.A0F(textView, vwa);
        TextView textView2 = new TextView(context);
        textView2.setText(str4.toUpperCase(locale));
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(iC4J);
        AbstractC1600L6t.A1P(textView2, 1);
        textView2.setGravity(16);
        textView2.setPadding(A00(16, c6610NOhA03), 0, A00(16, c6610NOhA03), 0);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(layoutParams));
        textView2.setMinHeight(A00(48, c6610NOhA03));
        textView2.setBackgroundResource(typedValue.resourceId);
        064.A0F(textView2, vwa);
        LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(context, 1);
        linearLayoutA0G.setPadding(A00(24, c6610NOhA03), A00(24, c6610NOhA03), A00(24, c6610NOhA03), A00(16, c6610NOhA03));
        TextView textView3 = new TextView(context);
        textView3.setText(str);
        textView3.setTextSize(2, 24.0f);
        textView3.setTextColor(iChL);
        AbstractC1600L6t.A1P(textView3, 1);
        linearLayoutA0G.addView(textView3);
        TextView textView4 = new TextView(context);
        textView4.setText(str2);
        textView4.setTextSize(2, 16.0f);
        textView4.setTextColor(iCyd);
        textView4.setPadding(0, A00(16, c6610NOhA03), 0, 0);
        linearLayoutA0G.addView(textView4);
        linearLayoutA0G.addView(textView);
        linearLayoutA0G.addView(textView2);
        hvUA05.A0B(linearLayoutA0G);
        hvUA05.A0A(new DialogInterfaceOnDismissListenerC5391Mnb(runnable3, 0));
        Vw9 vw9A0K = hvUA05.A0K();
        textView.setOnClickListener(new ViewOnClickListenerC5437Mps(vw9A0K, runnable, 0));
        textView2.setOnClickListener(new ViewOnClickListenerC5437Mps(vw9A0K, runnable2, 1));
        vw9A0K.show();
    }
}
