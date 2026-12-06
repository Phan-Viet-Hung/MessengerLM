package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Parcel;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L6t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1600L6t {
    public static float A00(float f, float f2) {
        return (f - f2) / 2.0f;
    }

    @NeverInline
    public static float A01(int i) {
        return i / 2.0f;
    }

    public static float A02(View view) {
        return view.getWidth();
    }

    @NeverInline
    public static float A03(View view) {
        return view.getHeight();
    }

    public static float A04(20V r0) {
        return 2R4.A04(r0).textSizeSp;
    }

    public static int A05(float f) {
        return (int) Math.ceil(f);
    }

    public static int A06(int i, int i2) {
        return (i + i2) * 31 * 31;
    }

    public static int A07(Parcel parcel) {
        csz.A0n(parcel);
        return parcel.readInt();
    }

    public static int A08(1PW r0, int i, long j) {
        csz.A0q(r0, i);
        return 2J6.A00(r0, j);
    }

    public static int A09(Number number) {
        csz.A0q(number, 0);
        return number.intValue();
    }

    public static int A0A(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        return abstractCollection.size();
    }

    public static int A0B(Object obj, AbstractCollection abstractCollection, int i) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(obj);
        return i;
    }

    @NeverInline
    public static int A0C(List list, int i) {
        return list.size() - i;
    }

    public static long A0D() {
        return 2J6.A0d(-1);
    }

    public static Paint A0E() {
        return new Paint();
    }

    public static Paint A0F(int i) {
        return new Paint(i);
    }

    public static Path A0G() {
        return new Path();
    }

    public static RectF A0H() {
        return new RectF();
    }

    public static SpannableString A0I(CharSequence charSequence) {
        return new SpannableString(charSequence);
    }

    public static StyleSpan A0J(int i) {
        return new StyleSpan(i);
    }

    @NeverInline
    public static TextView A0K(View view, int i) {
        return (TextView) view.findViewById(i);
    }

    @NeverInline
    public static Lifecycle A0L(Fragment fragment) {
        Lifecycle lifecycle = fragment.getLifecycle();
        csz.A0a(lifecycle);
        return lifecycle;
    }

    public static L99 A0M(Object obj) {
        csz.A0n(obj);
        return L99.A00;
    }

    public static 1bk A0N(int i) {
        return new 1bk(i);
    }

    public static 1PX A0O(List list, int i) {
        return (1PX) list.get(i);
    }

    public static 2QA A0P() {
        return new 2QA();
    }

    public static 2L5 A0Q(1Rt r1, 4He r2, 1RG r3) {
        return new 2L5(r1, r2, r3);
    }

    public static 54R A0R() {
        return new 54R();
    }

    public static 1Rt A0S() {
        return 2QL.A06(1Rt.A02);
    }

    public static 2tA A0T(fum fumVar) {
        return new 2tA(1Rt.A02, fumVar);
    }

    public static 5yS A0U(0Jy r0) {
        r0.DRE();
        return 1B2.A06();
    }

    public static 5yS A0V(Object obj) {
        csz.A0n(obj);
        C3916M4g c3916M4g = C3916M4g.A00;
        return 1B2.A06();
    }

    public static 5k2 A0W(Object obj) {
        csz.A0n(obj);
        C3916M4g c3916M4g = C3916M4g.A00;
        return 1B2.A09();
    }

    public static StatusElementModel A0X(Iterator it) {
        return (StatusElementModel) it.next();
    }

    public static QuickPerformanceLogger A0Y(0V3 r0) {
        return (QuickPerformanceLogger) r0.getValue();
    }

    public static 1S9 A0Z(long j) {
        return new 1S9(j | 9221401712017801216L);
    }

    public static 2bA A0a(Function0 function0) {
        return new 2bA(function0);
    }

    public static C5333Mmd A0b(Yoq yoq) {
        return (C5333Mmd) yoq.getValue();
    }

    public static WYh A0c(1Jx r1, 1Rt r2, InterfaceC6999NbS interfaceC6999NbS, Function1 function1, Function1 function2) {
        return new WYh(r1, r2, interfaceC6999NbS, function1, function2);
    }

    public static NR7 A0d(Object obj) {
        return ((AbstractC1735LCe) obj).A0D();
    }

    public static 8Jm A0e(Object obj) {
        return new 8Jm(obj);
    }

    public static C5338Mmi A0f(Yoq yoq) {
        return (C5338Mmi) yoq.getValue();
    }

    public static C5127MhR A0g(Iterator it) {
        return (C5127MhR) it.next();
    }

    public static ImagineCanvasParams A0h(0V3 r0) {
        return (ImagineCanvasParams) r0.getValue();
    }

    public static ImagineCreateParams A0i(0V3 r0) {
        return (ImagineCreateParams) r0.getValue();
    }

    public static ImagineEditCanvasParams A0j(0V3 r0) {
        return (ImagineEditCanvasParams) r0.getValue();
    }

    public static Mm8 A0k(0V3 r0) {
        return (Mm8) r0.getValue();
    }

    public static AbstractC1742LCp A0l(0V3 r0) {
        return (AbstractC1742LCp) r0.getValue();
    }

    public static ImagineEditParams A0m(0V3 r0) {
        return (ImagineEditParams) r0.getValue();
    }

    public static C5344Mmo A0n(Yoq yoq) {
        return (C5344Mmo) yoq.getValue();
    }

    public static ScheduleMessageViewModel A0o(0V3 r0) {
        return (ScheduleMessageViewModel) r0.getValue();
    }

    public static C5341Mml A0p(0V3 r0) {
        return (C5341Mml) r0.getValue();
    }

    public static C5308Mm6 A0q(Yoq yoq) {
        return (C5308Mm6) yoq.getValue();
    }

    public static 6wt A0r() {
        return new 6wt();
    }

    public static C5163Mi2 A0s(Yoq yoq) {
        return (C5163Mi2) yoq.getValue();
    }

    public static Float A0t(float f, float f2) {
        return Float.valueOf(f * f2);
    }

    public static Integer A0u() {
        return -1;
    }

    public static Integer A0v() {
        return 2;
    }

    public static Integer A0w() {
        return 4;
    }

    public static Integer A0x(int i) {
        return Integer.valueOf(i + 1);
    }

    public static Object A0y() {
        return 195.A02(147715);
    }

    public static Object A0z(Object obj, ct1 ct1Var) {
        csz.A0n(obj);
        return ct1Var.receiver;
    }

    public static String A10(Note note) {
        return String.valueOf(note.A05);
    }

    public static String A11(String str, String str2) {
        return 0SF.A0o(str, " ", str2);
    }

    public static String A12(String str, String str2, String str3, String str4) {
        return 0SF.A15(str, str2, str3, str4, ")");
    }

    public static NIY A13(Object obj, int i) {
        return new NIY(obj, i);
    }

    public static NIU A14(Object obj, int i) {
        return new NIU(obj, i);
    }

    public static 5zU A15(ViewModel viewModel) {
        5zU viewModelScope = ViewModelKt.getViewModelScope(viewModel);
        3CK r0 = 1GE.A00;
        return viewModelScope;
    }

    public static 5zU A16(0V3 r0) {
        return (5zU) r0.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A17() throws 0S4 {
        csz.A0x("notesSettingsCreationController");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A18() throws 0S4 {
        csz.A0x("notesCreationScreenInfoManager");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A19() throws 0S4 {
        csz.A0x("note");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1A() throws 0S4 {
        csz.A0x("context");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1B() throws 0S4 {
        csz.A0x("viewModel");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1C() throws 0S4 {
        csz.A0x("notesLogger");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1D() throws 0S4 {
        csz.A0x("userSession");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1E() throws 0S4 {
        csz.A0x("viewDataModel");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1F() throws 0S4 {
        csz.A0x("navigationManager");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1G() throws 0S4 {
        csz.A0x("inputMethodManager");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A1H() throws 0S4 {
        csz.A0x("consumptionViewDataModel");
        throw 0S4.createAndThrow();
    }

    public static void A1I(Context context, int i) {
        RfF.A00(context, context.getString(i));
    }

    public static void A1J(Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
    }

    public static void A1K(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    public static void A1L(Drawable drawable, ImageView.ScaleType scaleType, 1Rt r3, AbstractCollection abstractCollection) {
        abstractCollection.add(2ZU.A00(drawable, scaleType, r3, true));
    }

    public static void A1M(ShapeDrawable shapeDrawable, int i) {
        shapeDrawable.getPaint().setColor(i);
    }

    public static void A1N(SpannableStringBuilder spannableStringBuilder, 5aO r2, int i) {
        spannableStringBuilder.append((CharSequence) 2ZT.A0I(r2, i));
    }

    public static void A1O(View view) {
        view.animate().cancel();
    }

    public static void A1P(TextView textView, int i) {
        textView.setTypeface(textView.getTypeface(), i);
    }

    public static void A1Q(072 r1, GraphQlCallInput graphQlCallInput, String str) {
        r1.A0H(graphQlCallInput.A06(), str);
    }

    public static void A1R(072 r1, String str, int i) {
        072.A00(r1, Integer.valueOf(i), str);
    }

    public static void A1S(20b r0, LithoView lithoView) {
        lithoView.A13(r0.A00());
    }

    public static void A1T(2np r1, int i) {
        r1.A03(Integer.valueOf(i));
    }

    public static void A1U(2Vu r1, float f) {
        r1.A02(Float.valueOf(f));
    }

    public static void A1V(1RE r1, String str) {
        r1.A00 = 2aC.A07(str, 127);
    }

    @NeverInline
    public static void A1W(Object obj) {
        ((1xf) obj).element = true;
    }

    public static void A1X(Object obj, Object obj2) {
        ((2np) obj).A03(obj2);
    }

    public static void A1Y(Object obj, Object obj2, java.util.Map map) {
        map.put(obj2, String.valueOf(obj));
    }

    public static void A1Z(java.util.Map map) {
        map.put("current_screen", "inspiration");
    }

    @NeverInline
    public static boolean A1a(Object obj, Object obj2, Yoq yoq) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return yoq.AYl(obj, obj2);
    }

    public static float[] A1b(float f, int i) {
        float[] fArr = new float[i];
        fArr[0] = f;
        return fArr;
    }
}
