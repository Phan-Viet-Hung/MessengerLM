package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L6v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1602L6v {
    public static double A00(long j) {
        return Math.ceil(j / 1000.0d);
    }

    @NeverInline
    public static float A01(int i) {
        return i != 0 ? 0.0f : 1.0f;
    }

    public static float A02(View view) {
        return view.getResources().getDisplayMetrics().density;
    }

    public static float A03(2Gk r2, float f) {
        return r2.Fzs(Double.doubleToRawLongBits(f));
    }

    public static float A04(2Gk r0, long j) {
        1PW r1 = r0.A0D.A0E;
        csz.A0o(r1);
        return 2J6.A00(r1, j);
    }

    @NeverInline
    public static float A05(1PX r0) {
        return ((Number) r0.A00).floatValue();
    }

    public static float A06(2np r0) {
        1Pm.A00();
        return ((Number) r0.A00).floatValue();
    }

    public static int A07(float f) {
        return Color.argb((int) (f * 255.0f), 0, 0, 0);
    }

    public static int A08(int i, int i2) {
        return ((i + i2) * 31) + 2n6.A00();
    }

    public static int A09(Parcel parcel, Parcelable.Creator creator, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(creator.createFromParcel(parcel));
        return i + 1;
    }

    public static int A0A(0OP r2) {
        return r2.A00.A0E(2).A00;
    }

    public static int A0B(1PS r1, long j) {
        1PW r2 = r1.A0E;
        csz.A0q(r2, 1);
        return 2J6.A00(r2, j);
    }

    public static int A0C(2np r0) {
        1Pm.A00();
        return ((Number) r0.A00).intValue();
    }

    public static int A0D(02y r0) {
        return ((Number) r0.second).intValue();
    }

    public static int A0E(02y r0) {
        return ((Number) r0.first).intValue();
    }

    public static long A0F(4MF r0, 4MH r1) {
        return Double.doubleToRawLongBits(r0.A08(r1));
    }

    public static long A0G(4MF r0, 69D r1) {
        return Double.doubleToRawLongBits(r0.A04(r1));
    }

    public static long A0H(GDF gdf) {
        String str = gdf.A08.A18;
        csz.A0a(str);
        return Long.parseLong(str);
    }

    public static AnimatorSet A0I(Animator animator, Animator animator2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animator, animator2);
        return animatorSet;
    }

    public static ValueAnimator A0J(float[] fArr, float f) {
        fArr[1] = f;
        return ValueAnimator.ofFloat(fArr);
    }

    public static Application A0K(Fragment fragment) {
        Application application = fragment.requireActivity().getApplication();
        csz.A0a(application);
        return application;
    }

    public static ColorStateList A0L(int[][] iArr, int i, int i2) {
        return new ColorStateList(iArr, new int[]{i, i2});
    }

    public static Typeface A0M(Context context, 4MF r1, MEL mel) {
        Typeface typefaceA04 = 6jp.A04(context, r1, mel);
        if (typefaceA04 != null) {
            return typefaceA04;
        }
        Typeface typeface = Typeface.DEFAULT;
        csz.A0b(typeface);
        return typeface;
    }

    public static Typeface A0N(Context context, 4MF r1, MEL mel) {
        Typeface typefaceA04 = 6jp.A04(context, r1, mel);
        if (typefaceA04 != null) {
            return typefaceA04;
        }
        Typeface typeface = Typeface.DEFAULT_BOLD;
        csz.A0b(typeface);
        return typeface;
    }

    public static ShapeDrawable A0O() {
        return new ShapeDrawable(new RectShape());
    }

    public static Parcelable.Creator A0P(Field field) throws IllegalAccessException {
        Object obj = field.get(null);
        if (obj instanceof Parcelable.Creator) {
            return (Parcelable.Creator) obj;
        }
        return null;
    }

    public static FrameLayout.LayoutParams A0Q() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public static ViewModelLazy A0R(0V3 r2, Function0 function0, Function0 function1, 5wd r5, int i) {
        return new ViewModelLazy(r5, function0, function1, new C0570Kkn(r2, i));
    }

    @NeverInline
    public static InterfaceC6752NTz A0S() {
        return (InterfaceC6752NTz) 195.A02(229458);
    }

    public static 2Qr A0T() {
        2Qr r1 = new 2Qr(2Qp.A0i);
        r1.A08(2Qt.A05);
        return r1;
    }

    public static Fqo A0U(2Gk r1, Function0 function0, Object[] objArr) {
        Fqo fqo = (Fqo) 2Gp.A00(r1, function0, objArr);
        r1.A07();
        return fqo;
    }

    public static GraphQlQueryParamSet A0V(GraphQlCallInput graphQlCallInput) {
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(graphQlCallInput, "params");
        return graphQlQueryParamSet;
    }

    public static Rmz A0W(19I r0) {
        return (Rmz) r0.A00.get();
    }

    public static 2Vu A0X(2Gk r1, Function0 function0) {
        2Vu r0 = 2Vk.A01(r1, function0, 1OA.A00);
        r1.A07();
        return r0;
    }

    public static 2of A0Y(Object obj) {
        return new 2of(new Object[]{obj}, Integer.MIN_VALUE);
    }

    public static 1Rt A0Z(Drawable drawable, 1Rt r2, long j) {
        return 20Y.A02(drawable, 2H1.A09(2H1.A0E(r2, j), j));
    }

    public static 1Rt A0a(9BM r0, 1Rt r1, float f) {
        r0.A02(f);
        return 2QL.A00(r0.A01(), r1);
    }

    public static 1Rt A0b(1Rt r3) {
        long jA0H = 2J6.A0H();
        return 2H1.A09(2H1.A0E(r3, jA0H), jA0H);
    }

    public static 1Rt A0c(1Rt r1, long j) {
        return 20Y.A0O(r1, new 1S9(j));
    }

    public static 1Rt A0d(1Rt r1, 1S9 r2, long j) {
        return 2H1.A0j(r1, r2, new 1S9(j));
    }

    public static 1Rt A0e(1Rt r2, Float f, long j) {
        return 2QL.A0Q(r2, new 1S9(j), f, f, (Float) null);
    }

    public static Xz7 A0f(long j) {
        C5013MfM c5013MfM = Yh4.A00;
        return new Xz7(C5013MfM.A02, j, 0L);
    }

    public static 9A6 A0g(2Gk r1, Function0 function0, Object[] objArr) {
        9A6 r0 = (9A6) 2Gp.A00(r1, function0, objArr);
        r1.A07();
        return r0;
    }

    public static 5yS A0h() {
        return ((1kI) 195.A02(131084)).A00();
    }

    public static C2518LdT A0i(C1791LFi c1791LFi) {
        return (C2518LdT) C1791LFi.A06(c1791LFi).A0y.getValue();
    }

    public static C2519LdU A0j(C1791LFi c1791LFi) {
        return (C2519LdU) C1791LFi.A06(c1791LFi).A0z.getValue();
    }

    public static C2523Ldq A0k(C1791LFi c1791LFi) {
        return (C2523Ldq) C1791LFi.A06(c1791LFi).A0v.getValue();
    }

    @NeverInline
    public static StatusVoiceRecorderViewModel A0l(Object obj) {
        4OV r0 = StatusVoiceRecorderSheetFragment.A03;
        return (StatusVoiceRecorderViewModel) ((StatusVoiceRecorderSheetFragment) obj).A02.getValue();
    }

    public static 2OW A0m() {
        return (2OW) 190.A03(98874);
    }

    @NeverInline
    public static QuickPerformanceLogger A0n(0Jy r0) {
        Object objDRE = r0.DRE();
        csz.A0a(objDRE);
        return (QuickPerformanceLogger) objDRE;
    }

    public static 1RG A0o(2Ks r2, 50E r3, Function1 function1) {
        return new 1RG(r3, function1, r2.A0B());
    }

    public static 1Rc A0p(4Hf r5, Function1 function1, boolean z) {
        return new 1Rc(1SN.A00, r5, function1, 3, z);
    }

    public static 1ww A0q(LFW lfw) {
        return (1ww) ((3Da) LFW.A02(lfw)).A0B.getValue();
    }

    public static 5zE A0r(C5985Mym c5985Mym) {
        return (5zE) c5985Mym.A09.A00.get();
    }

    public static C5249Mkb A0s(Object obj) {
        int i = C5984Myl.A0a;
        return (C5249Mkb) ((C5984Myl) obj).A0M.getValue();
    }

    public static AiStudioHomeParams A0t(Fragment fragment) {
        return (AiStudioHomeParams) C4004M8b.A01(fragment).A03.getValue();
    }

    public static N13 A0u(5uL r6, Integer num, Pattern pattern) {
        return new N13(r6, N13.A08, num, pattern, true, true, true, true);
    }

    public static ImagineVideoParams A0v(Fragment fragment) {
        return (ImagineVideoParams) C3965M6j.A01(fragment).A02.getValue();
    }

    public static G2i A0w(2Gk r0, long j) {
        return new G2i(r0.Fzs(j));
    }

    public static 6wt A0x(1PS r0) {
        csz.A0n(r0.A0B);
        return new 6wt();
    }

    public static Enum A0y(Enum r1, String str, JSONObject jSONObject) {
        Enum enumA01 = EnumHelper.A01(jSONObject.optString(str), r1);
        csz.A0a(enumA01);
        return enumA01;
    }

    public static Number A0z(2Vu r0) {
        csz.A0n(r0);
        return (Number) r0.getValue();
    }

    public static Number A10(6wt r2) {
        return (Number) 6wt.A00(r2).FZH(r2.A00);
    }

    public static Object A11(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        csz.A0t(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return animatedValue;
    }

    public static Object A12(Context context) {
        Object systemService = context.getSystemService("audio");
        csz.A0t(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return systemService;
    }

    public static Object A13(Class cls) {
        return cls.getMethod("create", null).invoke(null, null);
    }

    public static Object A14(List list, int i) {
        return list.get(i % list.size());
    }

    public static String A15(2Gk r1, Function0 function0, Object[] objArr) {
        String str = (String) 2Gp.A00(r1, function0, objArr);
        r1.A07();
        return str;
    }

    public static String A16(String str, StringBuilder sb) {
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public static String A17(String str, Date date, Locale locale) {
        return new SimpleDateFormat(str, locale).format(date);
    }

    public static 5Jf A18(5Jf r1) {
        if (r1 == null) {
            return null;
        }
        r1.AUe((CancellationException) null);
        return null;
    }

    public static void A19(int i, int i2, Object obj, Object obj2, Object obj3) {
        csz.A0q(obj, i);
        csz.A0q(obj2, i2);
        csz.A0i(obj3);
    }

    public static void A1A(Drawable drawable, int i) {
        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public static void A1B(Drawable drawable, ImageView.ScaleType scaleType, 2Ib r4, boolean z) {
        r4.A24(new 2Km(drawable, scaleType, 1Rt.A02, z));
    }

    public static void A1C(GradientDrawable gradientDrawable, int i) {
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
    }

    @NeverInline
    public static void A1D(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public static void A1E(07b r1, 0K2 r2) {
        r2.A7o(r1, "event");
        r2.A7o(MHX.STATUS_COMPOSER, "surface");
    }

    public static void A1F(07b r1, 0K2 r2, String str) {
        r2.A9w("creation_session_id", str);
        r2.A7o(r1, "action");
    }

    public static void A1G(emx emxVar, 1Rz r3, String str, int i) {
        r3.A00(new C3307Lqx(emxVar, 2Qs.A08, str, i));
    }

    public static void A1H(19I r0) {
        ((5ly) r0.A00.get()).A02();
    }

    public static void A1I(3DF r0, AbstractCollection abstractCollection) {
        1Jx r1 = r0.A22();
        if (r1 != null) {
            abstractCollection.add(r1);
        }
    }

    public static void A1J(1Jx r2, 1PS r3, 1Nv r4) {
        r2.measure(r3, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), r4);
    }

    public static void A1K(1PX r1, Object obj) {
        csz.A0q(obj, 0);
        r1.A01.remove(obj);
    }

    public static void A1L(AbstractC1735LCe abstractC1735LCe) {
        csz.A0n(abstractC1735LCe.A0F());
        195.A02(81950);
    }

    public static void A1M(AoM aoM, C4713MaP c4713MaP, String str, String str2) {
        aoM.A09(str, str2);
        aoM.A05(c4713MaP);
        aoM.A03();
    }

    public static void A1N(Object obj, int i, Object obj2) {
        csz.A0q(obj, i);
        csz.A0q(obj2, 14);
    }

    public static void A1O(Object obj, int i, Object obj2) {
        csz.A0q(obj, i);
        csz.A0q(obj2, 15);
    }

    public static void A1P(Object obj, Object obj2) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        3Bf.A00((Object) null, obj2, (3Bf) obj);
    }

    public static void A1Q(Object obj, Object obj2, Object obj3) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        3Bf.A00(obj2, obj3, (3Bf) obj);
    }

    public static void A1R(Object obj, Object obj2, Object obj3) {
        csz.A0m(obj);
        csz.A0d(obj2);
        csz.A0e(obj3);
    }

    public static void A1S(Object obj, Object obj2, Object obj3) {
        csz.A0n(obj);
        csz.A0o(obj2);
        csz.A0k(obj3);
    }

    @NeverInline
    public static void A1T(Object obj, Object obj2, String str, AbstractCollection abstractCollection) {
        if (str.equals(obj)) {
            return;
        }
        abstractCollection.add(obj2);
    }

    public static void A1U(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (next instanceof StatusElementModel.StatusActivityElementModel) {
            abstractCollection.add(next);
        }
    }

    public static void A1V(Calendar calendar, int i, int i2) {
        calendar.set(11, i);
        calendar.set(12, i2);
    }

    public static boolean A1W(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A1X(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A1Y(2Vu r0, Object obj) {
        return ((Set) r0.getValue()).contains(obj);
    }

    public static boolean A1Z(Object obj) {
        return ((Boolean) ((2Vu) obj).getValue()).booleanValue();
    }

    public static boolean A1a(Yoq yoq) {
        return yoq.AYl(yoq.getValue(), N7H.A00);
    }

    public static boolean A1b(Yoq yoq, boolean z) {
        return yoq.AYl(yoq.getValue(), Boolean.valueOf(z));
    }
}
