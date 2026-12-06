package X;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.litho.LithoView;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5234MkE {
    public static WeakReference A00;
    public static boolean A01;
    public static final C5234MkE A02 = new C5234MkE();

    public static final void A00(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 31) {
            viewGroup.setRenderEffect(null);
        }
    }

    public final void A01(Activity activity) {
        View view;
        csz.A0q(activity, 0);
        WeakReference weakReference = A00;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !view.isAttachedToWindow()) {
            float fA00 = 18m.A00(activity);
            WindowManager windowManager = activity.getWindowManager();
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.colorBackground});
            csz.A0a(typedArrayObtainStyledAttributes);
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = activity.obtainStyledAttributes(new int[]{R.attr.textColorPrimary});
            csz.A0a(typedArrayObtainStyledAttributes2);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(activity, 0);
            linearLayoutA0G.setGravity(16);
            int i = (int) (16.0f * fA00);
            int i2 = (int) (14.0f * fA00);
            linearLayoutA0G.setPadding(i, i2, i, i2);
            GradientDrawable gradientDrawableA07 = Fv4.A07(color);
            gradientDrawableA07.setCornerRadius(26.0f * fA00);
            linearLayoutA0G.setBackground(gradientDrawableA07);
            float f = 8.0f * fA00;
            linearLayoutA0G.setElevation(f);
            TextView textView = new TextView(activity);
            textView.setText(activity.getString(2132021985));
            textView.setTextColor(color2);
            textView.setTextSize(15.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayoutA0G.addView(textView);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(7Bs.A0D(activity).widthPixels - (((int) f) * 2), -2, 1000, 40, -3);
            layoutParams.gravity = 49;
            layoutParams.y = (int) (57.0f * fA00);
            layoutParams.token = activity.getWindow().getDecorView().getWindowToken();
            windowManager.addView(linearLayoutA0G, layoutParams);
            A00 = 18k.A10(linearLayoutA0G);
            linearLayoutA0G.postDelayed(new NA8(windowManager, linearLayoutA0G), 2500L);
        }
    }

    public final void A02(Activity activity, View view, 0YG r46, C2479Lcn c2479Lcn) {
        csz.A0q(r46, 2);
        if (A01) {
            return;
        }
        Resources resources = activity.getResources();
        ViewGroup viewGroup = (ViewGroup) HqA.A04(activity);
        View decorView = activity.getWindow().getDecorView();
        csz.A0t(decorView, 7Bq.A00(0));
        ViewGroup viewGroup2 = (ViewGroup) decorView;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        if (bitmapCreateBitmap != null) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            A01 = true;
            csz.A0p(viewGroup);
            if (Build.VERSION.SDK_INT >= 31) {
                viewGroup.setRenderEffect(RenderEffect.createBlurEffect(20.0f, 20.0f, Shader.TileMode.CLAMP));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            18l.A11(frameLayout, -1);
            ImageView imageView = new ImageView(activity);
            imageView.setImageBitmap(bitmapCreateBitmap);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iArr[0];
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iArr[1];
            imageView.setLayoutParams(layoutParams);
            frameLayout.addView(imageView);
            viewGroup2.addView(frameLayout);
            C6554NMc c6554NMc = new C6554NMc(4, new 1xf(), viewGroup, frameLayout, viewGroup2, bitmapCreateBitmap);
            frameLayout.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5436Mpr(c6554NMc, 0));
            if (c2479Lcn != null) {
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
                csz.A0a(privacyContextNewPrivacyContextWithTransportKeyNative);
                String str = c2479Lcn.A03;
                long j = c2479Lcn.A02;
                long j2 = c2479Lcn.A00;
                String str2 = c2479Lcn.A04;
                long j3 = c2479Lcn.A01;
                Integer numA0l = 4HW.A0l();
                Long lA0b = 18m.A0b();
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, 0, false, 5, new Object[]{numA0l, lA0b, (byte) 0, str, 0, lA0b, (byte) 1, Long.valueOf(j), 0, lA0b, (byte) 1, Long.valueOf(j2), numA0l, lA0b, (byte) 1, str2, 0, lA0b, (byte) 1, Long.valueOf(j3)}, MVL.A00);
            }
            List listAsList = Arrays.asList(new C2463LcX(ady.ABc, 18l.A0i(resources, 2132021979), C6571NMt.A02(c6554NMc, activity, c2479Lcn, 27)), new C2463LcX(ady.ABb, 18l.A0i(resources, 2132021978), L7M.A00(activity, r46, c2479Lcn, c6554NMc, 12)));
            View lithoView = new LithoView(new 1PS(activity, (1uG) null, (1Pk) null), (AttributeSet) null);
            C1629L7w c1629L7wA03 = C1629L7w.A03(c6554NMc, 32);
            QJZ qjz = QJZ.A00;
            LH7 lh7 = new LH7("FDSContextMenu");
            lh7.A00 = listAsList;
            lh7.A02 = c1629L7wA03;
            lh7.A01 = qjz;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(lh7);
            Integer num = 0Rv.A00;
            N8O n8o = new N8O(c6554NMc);
            Integer num2 = 0Rv.A01;
            EnumC4111MCg enumC4111MCg = EnumC4111MCg.A02;
            C1726LBt c1726LBt = new C1726LBt(activity);
            c1726LBt.A03 = view;
            c1726LBt.A02 = lithoView;
            c1726LBt.A05 = num;
            c1726LBt.A07 = num2;
            c1726LBt.A04 = enumC4111MCg;
            c1726LBt.A01 = new Rect();
            ViewOnClickListenerC5443Mpy.A00(c1726LBt, n8o, 4);
            AbstractC1601L6u.A1H(lithoView, -2);
            c1726LBt.addView(lithoView);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            frameLayout.addView(c1726LBt, new ViewGroup.LayoutParams(-1, -1));
        }
    }
}
