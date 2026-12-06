package X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.google.common.base.Optional;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImpl;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L6x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1604L6x {
    public static float A00(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static float A01(MGQ mgq) {
        csz.A0n(mgq);
        return L97.A00.FvC(mgq);
    }

    public static float A02(Integer num) {
        csz.A0n(num);
        return L97.A00.FuV(num);
    }

    public static int A03(int i, int i2) {
        return (((i + i2) * 31) + i2) * 31;
    }

    public static int A04(Drawable drawable) {
        return Math.min(drawable.getBounds().width(), drawable.getBounds().height());
    }

    public static int A05(Fragment fragment, int i) {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = fragment.getContext();
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        return (int) (i * ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density));
    }

    public static int A06(Integer num) {
        csz.A0n(num);
        return L97.A00.Aao(num);
    }

    public static long A07(2Gk r2, Function0 function0, Object[] objArr) {
        long j = ((1S9) 2Gp.A00(r2, function0, objArr)).A00;
        r2.A07();
        return j;
    }

    public static C1627L7u A08(Integer num) {
        csz.A0n(num);
        return L97.A00.AB3(num);
    }

    public static C1661L9c A09(Integer num) {
        csz.A0n(num);
        return L97.A00.ASO(num);
    }

    public static 1bk A0A(ImagineCanvasNetworkService imagineCanvasNetworkService) {
        1bk r2 = new 1bk(224);
        r2.A0F("surface_session_id", imagineCanvasNetworkService.A06);
        return r2;
    }

    public static 5xB A0B(ct6 ct6Var) {
        return ct6Var.A00.FSU("XFBGenAIImagineResultGenericError", -1585369940);
    }

    public static 5xB A0C(ct6 ct6Var) {
        return ct6Var.A00.FSU("XFBGenAIImagineResultSuccess", 218251496);
    }

    public static 19I A0D(0V3 r0, int i) {
        return 1DJ.A01((InterfaceC6707NSb) r0.getValue(), i);
    }

    public static 1Jx A0E(3DF r2, 1PS r3) {
        r2.A0v(1k7.A02.A02(r3.A0B));
        return r2.A22();
    }

    public static 1Rt A0F(2Gk r3, 1Rt r4, long j) {
        G2i g2i = new G2i(r3.Fzs(j));
        csz.A0q(r4, 0);
        return 20Y.A05(g2i, r4);
    }

    public static 1Rt A0G(1Rt r2) {
        return 2Jv.A02(20Y.A0f(2H1.A02(2QL.A04(r2)), true));
    }

    public static 1Rt A0H(1Rt r2) {
        return 2H1.A0C(r2, 2J6.A0C());
    }

    public static 1Rt A0I(1Rt r0, float f, float f2) {
        return 2QL.A07(2H1.A08(r0, f), f2);
    }

    public static 1Rt A0J(1Rt r1, long j) {
        return 2H1.A0M(2H1.A0E(2H1.A09(r1, j), j), new 1S9(2J6.A07()));
    }

    public static 1Rt A0K(1Rt r4, long j, long j2) {
        return 2H1.A0w(r4, new 1S9(j), new 1S9(j2), new 1S9(j), new 1S9(j2));
    }

    public static 1Rt A0L(1Rt r2, 6wt r3) {
        return 20Y.A0G(r2, r3.AYS(MGY.A1t, MEJ.Default.A00()));
    }

    public static 2Ib A0M(1PS r7, int i) {
        2Ib r0 = 2IW.A00(r7);
        r0.A24(new LHT(null, EnumC4112MCh.A02, 0Rv.A00, i, false));
        return r0;
    }

    public static 2Qm A0N(65P r1) {
        return 2Qk.A04(r1.BMg(), 0);
    }

    public static UEE A0O(Vln vln, 9Ae r1) {
        Object objA07 = UwI.A07(vln, r1);
        objA07.getClass();
        return (UEE) objA07;
    }

    public static 6Ca A0P(Object obj, Object obj2) {
        return new 6Ca(obj, obj2, 0);
    }

    public static c7o A0Q(Object obj, Object obj2, int i) {
        return new c7o(new fvE(obj, obj2, i), 7);
    }

    public static 1RW A0R(int i, int i2) {
        return new 1RW((Object) null, 2a1.A00(i, i2));
    }

    public static Optional A0S(Vln vln, Class cls, String str, int i) {
        String strD9y = vln.D9y(i, str);
        strD9y.getClass();
        return Platform.getEnumIfPresent(cls, strD9y);
    }

    public static ImmutableList A0T(ct6 ct6Var) {
        return ct6Var.A00.Ct7(-340323263);
    }

    public static C3581LvO A0U(InterfaceC6707NSb interfaceC6707NSb, ImageAspectRatio imageAspectRatio, List list, Function1 function1, 1X3 r5) {
        C3581LvO c3581LvO = new C3581LvO();
        c3581LvO.A02 = interfaceC6707NSb;
        c3581LvO.A06 = list;
        c3581LvO.A03 = imageAspectRatio;
        c3581LvO.A0F = function1;
        c3581LvO.A0K = r5;
        return c3581LvO;
    }

    public static ImagineEditCanvasParams A0V(Fragment fragment) {
        return (ImagineEditCanvasParams) C3968M6m.A01(fragment).A0E.getValue();
    }

    public static InterfaceC6928NaJ A0W(3EZ r4) {
        return r4.getCachedNullableConcreteReinterpret(-1585369940, -2065767232, C2258LXv.class, -133715013);
    }

    public static InterfaceC6815NWk A0X(3EZ r4) {
        return r4.getCachedNullableConcreteReinterpret(218251496, -82916268, C2261LXy.class, -1114148932);
    }

    public static Boolean A0Y(LiveData liveData, 2Gk r1) {
        Boolean bool = (Boolean) K22.A00(liveData, r1);
        r1.A07();
        return bool;
    }

    public static CharSequence A0Z(CharSequence charSequence, List list) {
        CharSequence[] charSequenceArr = (CharSequence[]) list.toArray(new CharSequence[0]);
        return TextUtils.expandTemplate(charSequence, (CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length));
    }

    public static Float A0a(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        return Float.valueOf(1.0f);
    }

    public static Integer A0b(Context context, 1js r1, 1k9 r2) {
        return Integer.valueOf(r2.A04(context, r1));
    }

    public static Integer A0c(TypedArray typedArray, int i, int i2) {
        return Integer.valueOf(typedArray.getInteger(i, i2));
    }

    public static Integer A0d(LiveData liveData, 2Gk r1) {
        Integer num = (Integer) K22.A00(liveData, r1);
        r1.A07();
        return num;
    }

    public static String A0e(Resources resources, 5aO r3, int i, int i2) {
        BigDecimal bigDecimal = C5221Mk0.A01;
        return 2ZT.A0J(r3, C5221Mk0.A00(new C5221Mk0(HA9.A01(resources)), i), i2);
    }

    public static String A0f(LiveData liveData, 2Gk r1) {
        String str = (String) K22.A00(liveData, r1);
        r1.A07();
        return str;
    }

    public static String A0g(CharSequence charSequence, CharSequence charSequence2) {
        return 2Jt.A03(new CharSequence[]{charSequence, charSequence2}).toString();
    }

    public static String A0h(Integer num, String str, StringBuilder sb) {
        sb.append(", message=");
        sb.append(str);
        sb.append(", action=");
        return num != null ? h7t.A00(num) : "null";
    }

    public static String A0i(String str, String str2) {
        String strA0e = QJX.A0e(0SF.A0b(str, " "), str2);
        if (str2.equals(strA0e)) {
            return null;
        }
        return strA0e;
    }

    public static String A0j(String str, StringBuilder sb, int i) {
        sb.append(str);
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public static String A0k(String str, Locale locale, long j) {
        return new SimpleDateFormat(str, locale).format(new Date(j));
    }

    public static List A0l(FeedbackBadOption feedbackBadOption, FeedbackBadOption feedbackBadOption2, FeedbackBadOption feedbackBadOption3, FeedbackBadOption feedbackBadOption4, int i) {
        return Arrays.asList(feedbackBadOption, feedbackBadOption2, feedbackBadOption3, feedbackBadOption4, new FeedbackBadOption(MCP.BAD_OTHER_CHIP, i));
    }

    public static void A0m(Parcel parcel, Number number) {
        if (number == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(number.floatValue());
        }
    }

    public static void A0n(Parcel parcel, Iterator it, int i) {
        parcel.writeParcelable((Parcelable) it.next(), i);
    }

    public static void A0o(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = i;
    }

    public static void A0p(View view, int i, int i2) {
        view.layout(i, i2, view.getMeasuredWidth() + i, view.getMeasuredHeight() + i2);
    }

    public static void A0q(View view, ViewGroup viewGroup) {
        if (view == null || viewGroup.indexOfChild(view) != -1) {
            return;
        }
        viewGroup.addView(view);
    }

    public static void A0r(09m r1) {
        Window window;
        Dialog dialogA1B = r1.A1B();
        if (dialogA1B == null || (window = dialogA1B.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(48);
    }

    public static void A0s(GraphQlCallInput graphQlCallInput, ImagineCanvasNetworkService imagineCanvasNetworkService) {
        graphQlCallInput.A0F("surface", "CANVAS");
        boolean z = imagineCanvasNetworkService.A08;
        csz.A0n(imagineCanvasNetworkService.A02);
        C3916M4g c3916M4g = C3916M4g.A00;
        List listA0L = 18r.A0L(new String[]{z ? "IMAGE_MODELS_3P_ENABLED" : null, null, null});
        graphQlCallInput.A0G("wa_client_capabilities", listA0L.isEmpty() ? null : listA0L);
    }

    public static void A0t(1Jx r1, 2kX r2, List list) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A00 = r1.makeShallowCopy();
        list.add(r2);
    }

    public static void A0u(1Rt r1, AbstractCollection abstractCollection, Function1 function1) {
        abstractCollection.add(new TlD(r1, function1));
    }

    public static void A0v(5lx r0, 2mN r1, 61W r2, float f) {
        r1.A04(r2);
        r1.A01(f);
        r1.A02(f);
        r1.A03(r0);
    }

    public static void A0w(AOU aou) {
        aou.A0e = 8;
    }

    public static void A0x(1YQ r7, String str, FOAMessagingPerformanceLoggerImpl fOAMessagingPerformanceLoggerImpl) {
        fOAMessagingPerformanceLoggerImpl.markerPoint(r7, str, (String) null, fOAMessagingPerformanceLoggerImpl.timingContext.A00());
    }

    public static void A0y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        csz.A0j(obj);
        csz.A0e(obj2);
        csz.A0q(obj3, 26);
        csz.A0q(obj4, 28);
        csz.A0q(obj5, 29);
    }

    public static void A0z(Object obj, Object obj2, String str, StringBuilder sb) {
        sb.append(", selectedPillId=");
        sb.append(str);
        sb.append(", selectedPillType=");
        sb.append(obj);
        sb.append(", selectedSuggestions=");
        sb.append(obj2);
    }

    public static void A10(Object obj, Object obj2, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(", textType=");
        sb.append(obj2);
    }

    public static void A11(Object obj, Object obj2, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(", imagineType=");
        sb.append(obj2);
    }

    public static void A12(Object obj, Object obj2, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(", loggingParams=");
        sb.append(obj2);
    }

    public static void A13(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", prompt=");
        sb.append(str3);
    }

    public static void A14(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", imageUrl=");
        sb.append(str3);
    }

    public static void A15(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", mimeType=");
        sb.append(str3);
    }

    public static void A16(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", promptId=");
        sb.append(str3);
    }

    public static void A17(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", requestId=");
        sb.append(str3);
    }

    public static void A18(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
    }

    public static void A19(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", profilePictureUrl=");
        sb.append(str3);
    }

    public static void A1A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(", bottomSheetSessionId=");
        sb.append(str3);
    }

    public static void A1B(String str, String str2, StringBuilder sb) {
        sb.append(", metagenRequestId=");
        sb.append(str);
        sb.append(", metagenResponseId=");
        sb.append(str2);
    }

    public static void A1C(String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
    }

    public static void A1D(String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
    }

    public static void A1E(String str, String str2, StringBuilder sb) {
        sb.append(", surfaceSessionId=");
        sb.append(str);
        sb.append(", appSessionId=");
        sb.append(str2);
    }

    public static void A1F(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(z);
        sb.append(", editPrompt=");
        sb.append(str2);
    }

    public static void A1G(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(str2);
        sb.append(", isVerified=");
        sb.append(z);
    }

    public static void A1H(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(", isSocialAICreationFromFeed=");
        sb.append(z);
        sb.append(", socialAICreationSessionId=");
        sb.append(str);
        sb.append(", socialAICreationEntrypoint=");
        sb.append(str2);
    }

    public static void A1I(String str, AbstractCollection abstractCollection, fum fumVar) {
        csz.A0n(str);
        C2716LhQ c2716LhQ = new C2716LhQ();
        c2716LhQ.A00 = str;
        c2716LhQ.A01 = fumVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(c2716LhQ);
    }

    public static void A1J(StringBuilder sb, Object obj) {
        sb.append(", onClick=");
        sb.append(obj);
    }

    public static void A1K(StringBuilder sb, Object obj) {
        sb.append(", aspectRatio=");
        sb.append(obj);
    }

    public static void A1L(StringBuilder sb, Object obj) {
        sb.append(", backgroundColor=");
        sb.append(obj);
    }

    public static void A1M(StringBuilder sb, String str) {
        sb.append(", label=");
        sb.append(str);
    }

    public static void A1N(StringBuilder sb, String str) {
        sb.append(", prompt=");
        sb.append(str);
    }

    public static void A1O(StringBuilder sb, String str) {
        sb.append(", imageUrl=");
        sb.append(str);
    }

    public static void A1P(StringBuilder sb, String str) {
        sb.append(", threadId=");
        sb.append(str);
    }

    public static void A1Q(StringBuilder sb, String str) {
        sb.append(", subtitle=");
        sb.append(str);
    }

    public static void A1R(StringBuilder sb, String str) {
        sb.append(", sectionId=");
        sb.append(str);
    }

    public static void A1S(StringBuilder sb, String str) {
        sb.append(", responseId=");
        sb.append(str);
    }

    public static void A1T(StringBuilder sb, String str) {
        sb.append(", trackingToken=");
        sb.append(str);
    }

    public static void A1U(StringBuilder sb, String str) {
        sb.append(", accessibilityLabel=");
        sb.append(str);
    }

    public static void A1V(StringBuilder sb, boolean z) {
        sb.append(", isE2EE=");
        sb.append(z);
    }

    public static void A1W(StringBuilder sb, boolean z, boolean z2) {
        sb.append(", persistSession=");
        sb.append(z);
        sb.append(", restoreSession=");
        sb.append(z2);
    }

    public static void A1X(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (next instanceof StatusElementModel.StatusEmojiElementModel) {
            return;
        }
        abstractCollection.add(next);
    }

    public static void A1Y(AbstractCollection abstractCollection, String[] strArr, int i) {
        abstractCollection.add(new 19A(0SF.A0o("^(", strArr[i], "\\b).*$"), 197.A03));
    }

    public static boolean A1Z(Context context) {
        return 07q.A00(context, "android.permission.RECORD_AUDIO") == 0;
    }

    public static boolean A1a(Integer num) {
        csz.A0n(num);
        return L97.A00.Aqf(num);
    }

    public static int[][] A1b() {
        return new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}};
    }
}
