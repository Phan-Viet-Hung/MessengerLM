package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L6u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1601L6u {
    public static float A00(1PW r0, long j) {
        csz.A0o(r0);
        return 2J6.A00(r0, j);
    }

    @NeverInline
    public static int A01(Context context) {
        return ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public static int A02(Drawable drawable) {
        return drawable.getBounds().width();
    }

    public static int A03(1PS r0, int i, long j) {
        1PW r1 = r0.A0E;
        csz.A0q(r1, i);
        return 2J6.A00(r1, j);
    }

    public static int A04(2Gk r2, float f) {
        return r2.Fzs(Double.doubleToRawLongBits(f));
    }

    public static int A05(1PO r0) {
        return r0.A00().getAction();
    }

    public static int A06(Number number) {
        csz.A0n(number);
        return number.intValue();
    }

    public static Animator A07(2np r0) {
        1Pm.A00();
        return (Animator) r0.A00;
    }

    public static ValueAnimator A08(int i, int i2) {
        return ValueAnimator.ofInt(i, i2);
    }

    public static ValueAnimator A09(float[] fArr, float f, float f2, int i) {
        fArr[0] = f;
        fArr[i] = f2;
        return ValueAnimator.ofFloat(fArr);
    }

    public static Paint A0A() {
        return new Paint(1);
    }

    public static Paint A0B(Paint.Style style, int i) {
        Paint paint = new Paint(i);
        paint.setStyle(style);
        return paint;
    }

    public static Drawable A0C(5aO r0, int i) {
        return 2ZT.A0F(r0, i).mutate();
    }

    public static MediaPlayer A0D(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        return (MediaPlayer) immersiveVideoPlayerView.A0H.getValue();
    }

    public static DisplayMetrics A0E() {
        return Resources.getSystem().getDisplayMetrics();
    }

    public static LayoutInflater A0F(View view) {
        return LayoutInflater.from(view.getContext());
    }

    public static LinearLayout A0G(Context context, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static 0YG A0H(Fragment fragment) {
        return fragment.requireActivity().DCY();
    }

    public static 2KG A0I(Drawable drawable, 1PS r2) {
        2KG r0 = 2KB.A04(r2);
        r0.A26(drawable);
        return r0;
    }

    public static 8f2 A0J(65P r0) {
        return 8f0.A05(r0.BMg());
    }

    public static 2Qr A0K() {
        2Qr r1 = new 2Qr(2Qp.A0i);
        r1.A0M = 8f6.A05;
        return r1;
    }

    public static 2Qp A0L(2Qt r0, 2Qr r1) {
        r1.A08(r0);
        return new 2Qp(r1);
    }

    public static 1bk A0M() {
        return new 1bk(224);
    }

    public static 5tF A0N(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(interfaceC6707NSb);
        return 1dJ.A00(interfaceC6707NSb);
    }

    public static 18v A0O() {
        return new 18v(16479);
    }

    public static 4bJ A0P(1PS r0, Class cls, String str, int i, boolean z) {
        return new 4bJ(r0.A0B(cls, str, i), z);
    }

    public static 1Qc A0Q(2mN r0, 2mN r1) {
        return 1QY.A01(new 2mN[]{r0, r1});
    }

    public static 1Rt A0R(ViewOutlineProvider viewOutlineProvider, 1Rt r3) {
        return 20Y.A0d(20Y.A05(viewOutlineProvider, r3), true);
    }

    public static 1Rt A0S(1PX r2, 1Rt r3) {
        return 20Y.A0b(5H5.A00(r2, r3), false);
    }

    public static 1Rt A0T(1Rt r2, double d) {
        return 2H1.A0C(r2, Double.doubleToRawLongBits(d));
    }

    public static 1Rt A0U(1Rt r2, long j) {
        return 2H1.A08(2H1.A09(r2, j), 100.0f);
    }

    public static 1Rt A0V(1Rt r0, 1Rt r1, 1Rt r2) {
        return r0.A00(r1).A00(r2);
    }

    public static 1Rt A0W(1Rt r1, 5aO r2, int i) {
        return 20Y.A02(2ZT.A0F(r2, i), r1);
    }

    public static 1Rt A0X(1Rt r0, Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        return 2QL.A06(r0);
    }

    public static 2r2 A0Y(1Jx r2, 02y[] r3) {
        return new 2r2(r2, (02y[]) null, r3);
    }

    public static 2r2 A0Z(1Jx r2, 02y[] r3) {
        return new 2r2(r2, r3, (02y[]) null);
    }

    public static 1Rz A0a(1Jx r1) {
        1Rz r0 = new 1Rz();
        r0.A00(r1);
        return r0;
    }

    public static 62i A0b(2Gk r1) {
        62i r0 = 8ef.A00(r1);
        r1.A07();
        return r0;
    }

    public static LDK A0c(LFO lfo) {
        return (LDK) lfo.A0J.getValue();
    }

    @NeverInline
    public static LDP A0d(MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet) {
        return (LDP) metaAiThreadSummaryBottomSheet.A09.getValue();
    }

    public static 4aA A0e(NotesCreationFragment notesCreationFragment) {
        return (4aA) notesCreationFragment.A1A.getValue();
    }

    public static C5332Mmc A0f(C1791LFi c1791LFi) {
        return (C5332Mmc) c1791LFi.A0t.getValue();
    }

    @NeverInline
    public static 6Ca A0g(fum fumVar, Scg scg) {
        return new 6Ca(fumVar, scg, 4);
    }

    public static fvE A0h(Object obj, Object obj2) {
        return new fvE(obj, obj2, 77);
    }

    public static 1S9 A0i(Object obj, AbstractCollection abstractCollection, long j) {
        abstractCollection.add(obj);
        return new 1S9(j);
    }

    public static 1RE A0j(Object obj) {
        1RE r1 = (1RE) obj;
        csz.A0q(r1, 0);
        return r1;
    }

    public static C5235MkF A0k(LDP ldp) {
        return (C5235MkF) ldp.A06.DRE();
    }

    public static C1747LDa A0l(BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment) {
        return (C1747LDa) baseArenaMarketBottomSheetFragment.A07.getValue();
    }

    public static Y8J A0m() {
        Integer num = 0Rv.A01;
        return new Y8J(num, num, num);
    }

    public static InterfaceC6707NSb A0n(AbstractC1735LCe abstractC1735LCe) {
        return (InterfaceC6707NSb) abstractC1735LCe.A09.getValue();
    }

    public static InterfaceC6707NSb A0o(AbstractC1734LCd abstractC1734LCd) {
        return (InterfaceC6707NSb) abstractC1734LCd.A03.getValue();
    }

    public static ImagineCreateParams A0p(C4006M8d c4006M8d) {
        return (ImagineCreateParams) c4006M8d.A0G.getValue();
    }

    public static C1744LCw A0q(M8J m8j) {
        return (C1744LCw) m8j.A03.getValue();
    }

    public static AbstractC1742LCp A0r(M89 m89) {
        return (AbstractC1742LCp) m89.A06.getValue();
    }

    public static C1743LCt A0s(M8M m8m) {
        return (C1743LCt) m8m.A04.getValue();
    }

    public static DeterministicThreadAIViewModel A0t(C4015M8m c4015M8m) {
        return (DeterministicThreadAIViewModel) c4015M8m.A05.getValue();
    }

    public static AoM A0u(Integer num) {
        return AoL.A05(num, false);
    }

    public static C5341Mml A0v(AbstractC1734LCd abstractC1734LCd) {
        return (C5341Mml) abstractC1734LCd.A01.getValue();
    }

    public static TaskViewModel A0w(M42 m42) {
        return (TaskViewModel) m42.A01.getValue();
    }

    public static Integer A0x(String str) {
        return Integer.valueOf(str.length());
    }

    public static Object A0y(65P r0, 4z0 r1) {
        return r0.BMg().A0J(r1);
    }

    public static Object A0z(Class cls) {
        return cls.getDeclaredField("CREATOR").get(null);
    }

    public static Object A10(Function1 function1, int i) {
        return function1.invoke(Integer.valueOf(i));
    }

    public static String A11(Context context) {
        return context.getString(2132029409);
    }

    public static String A12(CharSequence charSequence, int i, int i2) {
        return charSequence.subSequence(i, i2).toString();
    }

    public static StringBuilder A13(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        return sb;
    }

    public static Iterator A14(int i) {
        return 1Cs.A03(i).iterator();
    }

    public static Matcher A15(CharSequence charSequence, Pattern pattern, int i, int i2) {
        return pattern.matcher(charSequence.subSequence(i, i2));
    }

    public static Pattern A16(C5303Mly c5303Mly, String str) {
        return C5303Mly.A01(c5303Mly, str, 0);
    }

    public static Pattern A17(C5303Mly c5303Mly, String str) {
        return C5303Mly.A01(c5303Mly, str, 8);
    }

    public static 0UG A18(int i) {
        return 0Uz.A01(new ctM(i));
    }

    public static Scg A19(Object obj, int i) {
        return 1wY.A02(new hrL(obj, i));
    }

    public static void A1A(int i, Paint paint) {
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
    }

    public static void A1B(Animator animator) {
        animator.setInterpolator(new DecelerateInterpolator());
    }

    public static void A1C(Animator animator) {
        animator.setInterpolator(new LinearInterpolator());
    }

    public static void A1D(Context context, InterfaceC6707NSb interfaceC6707NSb, C5219Mjx c5219Mjx, Object obj, String str) {
        c5219Mjx.A01(context, interfaceC6707NSb, 0Rv.A0Y, str, (C5309Mm7) obj);
    }

    public static void A1E(Drawable drawable, ImageView.ScaleType scaleType, 1Rt r3, AbstractCollection abstractCollection) {
        abstractCollection.add(new C3678Lwy(drawable, scaleType, r3));
    }

    public static void A1F(GradientDrawable gradientDrawable, 4MF r2, 4MH r3, 1PS r4) {
        gradientDrawable.setCornerRadius(r2.A09(r3, r4));
    }

    public static void A1G(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4) {
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), i2, i3, i4);
    }

    @NeverInline
    public static void A1H(View view, int i) {
        view.setLayoutParams(new FrameLayout.LayoutParams(i, i));
    }

    public static void A1I(View view, int i, int i2) {
        view.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
    }

    public static void A1J(View view, int i, int i2) {
        view.setLayoutParams(new LinearLayout.LayoutParams(i, i2, 1.0f));
    }

    public static void A1K(ViewGroup viewGroup, View view, int i) {
        viewGroup.addView(view, new FrameLayout.LayoutParams(i, i));
    }

    @NeverInline
    public static void A1L(TextView textView, MigColorScheme migColorScheme) {
        textView.setTextColor(migColorScheme.ChL());
    }

    public static void A1M(07b r1, 0K2 r2) {
        r2.A7o(r1, "entry_point");
        r2.EAs();
    }

    public static void A1N(07b r1, 0K2 r2) {
        r2.A7o(r1, "ghost_charm_trigger");
        r2.EAs();
    }

    public static void A1O(emx emxVar, 1Rz r2) {
        r2.A00(new C3204LpI(emxVar));
    }

    public static void A1P(0sG r1, GraphQlCallInput graphQlCallInput, String str) {
        graphQlCallInput.A06().A0H(r1, str);
    }

    public static void A1Q(2np r1, boolean z) {
        r1.A03(Boolean.valueOf(z));
    }

    public static void A1R(1Rt r1, 7HS r2, Integer num, AbstractCollection abstractCollection) {
        abstractCollection.add(new C3288Lqe(r1, r2, num));
    }

    @NeverInline
    public static void A1S(2mN r2, int i) {
        ((3DM) r2).A02 = new 2mZ(1QY.A00, i);
    }

    public static void A1T(1S9 r5, 1S9 r6, Float f, AbstractCollection abstractCollection, float[] fArr) {
        abstractCollection.add(new C3522LuR(r5, r6, f, f, fArr));
    }

    public static void A1U(Float f, AbstractCollection abstractCollection, float[] fArr) {
        abstractCollection.add(new C3522LuR(null, null, f, f, fArr));
    }

    public static void A1V(Object obj) {
        ((AbstractC3907M3x) obj).A0O(null);
    }

    public static void A1W(Object obj, Object obj2, Object obj3, java.util.Map map) {
        map.put(obj, obj2);
        map.put("content_id", obj3);
    }

    @NeverInline
    public static void A1X(Function1 function1, Object obj) {
        function1.invoke(new 04J(obj));
    }

    public static boolean A1Y(Fragment fragment) {
        return fragment.getChildFragmentManager().A1W();
    }

    public static boolean A1Z(ImagineGeneratedMedia imagineGeneratedMedia) {
        return !QJX.A19(imagineGeneratedMedia.A08);
    }

    public static boolean A1a(Enum r0, Object obj) {
        return r0.name().equals(obj);
    }

    public static boolean A1b(Object obj, Yoq yoq) {
        return yoq.AYl(yoq.getValue(), obj);
    }
}
