package X;

import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.Spanned;
import android.transition.Fade;
import android.transition.Transition;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.unifiedintent.UnifiedIntentParams;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L6w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1603L6w {
    public static float A00(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        csz.A0t(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        return ((Number) animatedValue).floatValue();
    }

    public static float A01(Context context, TextView textView, 2RE r3, 3IL r4, boolean z) {
        textView.setTextColor(1ez.A03(r4, z));
        textView.setHeight((int) T2h.A00(context, 1ez.A02(0Rv.A0C)));
        return 1ez.A00(r3.A02);
    }

    public static float A02(ViewOutlineProvider viewOutlineProvider, AbstractC1820LGm abstractC1820LGm, C5237MkH c5237MkH, 3DF r6) {
        Integer num;
        r6.A1G(viewOutlineProvider);
        if (c5237MkH == null || (num = c5237MkH.A09) == null || !AbstractC4865Mcw.A01(num)) {
            return 0.0f;
        }
        return C5237MkH.A00(c5237MkH.A06, abstractC1820LGm.A05);
    }

    public static int A03(1Jx r0, 2Gk r1, long j) {
        5y9 r2 = 9GH.A00(r0, r1, j);
        if (r2 != null) {
            return r2.getWidth();
        }
        return 0;
    }

    public static int A04(2Gk r0) {
        return r0.A0D.A0B.getResources().getDisplayMetrics().widthPixels;
    }

    public static int A05(Number number, String str, int i) {
        return (i + str.hashCode() + number.intValue()) * 31;
    }

    public static int A06(Number number, String str, StringBuilder sb) {
        sb.append(str);
        return number.intValue();
    }

    public static long A07() {
        return 2J6.A0d(5);
    }

    public static long A08(User user) {
        String str = user.A18;
        csz.A0a(str);
        Long lA1T = Skh.A1T(str, 10);
        if (lA1T != null) {
            return lA1T.longValue();
        }
        return 0L;
    }

    public static AlertDialog.Builder A09(Context context, Number number) {
        return number != null ? new AlertDialog.Builder(context, number.intValue()) : new AlertDialog.Builder(context);
    }

    public static Application A0A(Fragment fragment) {
        Context applicationContext = fragment.requireContext().getApplicationContext();
        csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    public static InputMethodManager A0B(Context context) {
        Object systemService = context.getSystemService("input_method");
        csz.A0t(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    public static LinearLayout A0C(Context context, View view) {
        view.setAlpha(0.0f);
        0WK r2 = 064.A04(view);
        r2.A05(3000L);
        r2.A02(1.0f);
        r2.A04(200L);
        r2.A06(new LinearInterpolator());
        r2.A01();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(80);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins((int) T2h.A00(context, 20.0f), 0, (int) T2h.A00(context, 20.0f), (int) T2h.A00(context, 20.0f));
        layoutParams.weight = 1.0f;
        linearLayout.addView(view, layoutParams);
        return linearLayout;
    }

    public static JGj A0D(String str) {
        if (str == null) {
            return null;
        }
        return str.equals("Meta") ? JGj.A01 : JGj.A02;
    }

    public static 5EM A0E(Resources resources, Uri uri, 2Qp r7, Object obj) {
        8fX r1 = 8fL.A03();
        5EM r2 = r1.A01((4br) null, r1.A04(resources, r7, 8f3.A03(uri, (java.util.Map) null), (Object) null), (5dv) null, LHZ.A06, 0L);
        r2.FyB(new Zwp(obj, 0), LHZ.A09);
        return r2;
    }

    public static 1Rt A0F(1Rt r3) {
        return 2QL.A0E(2QL.A06(r3), new 1S9(Double.doubleToRawLongBits(0.0d)));
    }

    public static 1Rt A0G(1Rt r3) {
        return 2H1.A0N(r3, new 1S9(2J6.A09()));
    }

    public static 1Rt A0H(1Rt r2, float f, float f2) {
        return 2H1.A09(2H1.A0E(r2, Double.doubleToRawLongBits(f)), Double.doubleToRawLongBits(f2));
    }

    public static 1Rt A0I(1Rt r3, long j) {
        return 2QL.A0L(r3, new 1S9(j), new 1S9(j), new 1S9(j));
    }

    public static 1Rt A0J(1Rt r2, long j) {
        return 2H1.A0j(r2, new 1S9(j), new 1S9(j));
    }

    public static 1Rt A0K(1Rt r3, long j) {
        return 2QL.A0N(r3, new 1S9(j), new 1S9(j), new 1S9(j));
    }

    public static 1Rt A0L(1Rt r2, long j) {
        return 2QL.A0G(r2, new 1S9(j), new 1S9(j));
    }

    public static 1Rt A0M(1Rt r2, long j, long j2) {
        return 2H1.A0d(r2, new 1S9(j), new 1S9(j2));
    }

    public static 1Rt A0N(1Rt r3, long j, long j2) {
        return 2QL.A0N(r3, new 1S9(j), new 1S9(j2), new 1S9(j));
    }

    public static 1Rt A0O(1Rt r2, long j, long j2) {
        return 2QL.A0J(r2, new 1S9(j), new 1S9(j2));
    }

    public static 2mN A0P(2mH r0, 61W r1, String str) {
        2mN r2 = 1QY.A05(r0, str);
        r2.A04(r1);
        return r2;
    }

    public static 8ej A0Q(4MF r8, 65P r9) {
        69D r2 = 69D.A0e;
        return 8ei.A00(r9, (1S9) null, new 1S9(Double.doubleToRawLongBits(r8.A04(69D.A1D))), new 1S9(Double.doubleToRawLongBits(r8.A04(r2))), new 1S9(Double.doubleToRawLongBits(r8.A04(r2))));
    }

    public static 8ej A0R(65P r3, 1S9 r4, long j) {
        return 8ei.A00(r3, (1S9) null, r4, new 1S9(j), new 1S9(j));
    }

    public static 5yS A0S() {
        return ((1kI) 195.A02(131084)).A00();
    }

    public static 5yS A0T(Object obj) {
        csz.A0q(obj, 0);
        C3916M4g c3916M4g = C3916M4g.A00;
        return 1B2.A06();
    }

    public static csA A0U(DCb dCb, Object obj) {
        BKd bKd = new BKd();
        bKd.A00.put(avy.A00, 1);
        dCb.A00.AZc(new BLF(bKd));
        CVU cvu = csA.A01;
        BKX bkx = dCb.A00;
        BKX.A02(bkx);
        a4Z a4z = (csA) ((DhN) bkx.A02.A00(cvu));
        a4z.A01.A02(obj);
        return a4z;
    }

    public static StatusElementModel.StatusActivityElementModel A0V(StatusElementModel.StatusActivityElementModel statusActivityElementModel, List list) {
        String str = statusActivityElementModel.A04;
        String str2 = statusActivityElementModel.A03;
        String str3 = statusActivityElementModel.A05;
        String str4 = statusActivityElementModel.A07;
        String str5 = statusActivityElementModel.A06;
        boolean z = statusActivityElementModel.A09;
        boolean z2 = statusActivityElementModel.A0A;
        Integer num = statusActivityElementModel.A01;
        Integer num2 = statusActivityElementModel.A02;
        StatusElementType statusElementType = statusActivityElementModel.A00;
        csz.A0h(str5);
        return new StatusElementModel.StatusActivityElementModel(statusElementType, num, num2, str, str2, str3, str4, str5, list, z, z2);
    }

    public static 1S9 A0W(4MF r1, 69D r2) {
        return new 1S9(Double.doubleToRawLongBits(r1.A04(r2)));
    }

    public static 1RW A0X(int i, int i2) {
        return new 1RW((Object) null, i, i2);
    }

    public static 1RW A0Y(long j) {
        return new 1RW((Object) null, 2aq.A01(1.0f, j));
    }

    public static 1Rc A0Z(4Hf r6) {
        return new 1Rc(1SN.A00, r6, (Function1) null, 3, true);
    }

    public static 1Rc A0a(4Hf r5, boolean z) {
        return new 1Rc(1SN.A00, r5, (Function1) null, 3, z);
    }

    public static MetaAiVoiceStateApi A0b(Object obj) {
        Db7 db7 = (Db7) obj;
        csz.A0n(db7);
        return (MetaAiVoiceStateApi) db7.B0A(MetaAiVoiceStateApi.CONVERTER);
    }

    @NeverInline
    public static SsJ A0c(Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(2131427857, obj);
        return new SsJ(sparseArray);
    }

    public static UpZ A0d() {
        Transition transition = UpZ.A05;
        Fade fade = new Fade();
        Fade fade2 = new Fade();
        Transition transition2 = UpZ.A05;
        return new UpZ(fade, fade2, transition2, transition2);
    }

    public static C5104Mh4 A0e(Yoq yoq) {
        return (C5104Mh4) yoq.getValue();
    }

    public static ImagineMEmuParams A0f(0V3 r0) {
        return (ImagineMEmuParams) r0.getValue();
    }

    public static UnifiedIntentParams A0g(0V3 r0) {
        return (UnifiedIntentParams) r0.getValue();
    }

    public static FeedbackBadOption A0h(MCP mcp, int i) {
        return new FeedbackBadOption(mcp, i);
    }

    public static IllegalArgumentException A0i(Class cls) {
        return new IllegalArgumentException(0SF.A0b("Could not access CREATOR field in class ", 1X1.A01(cls)));
    }

    public static IllegalArgumentException A0j(Object obj) {
        return new IllegalArgumentException(String.format("No implementation bound to key: %s", obj));
    }

    public static Long A0k(Parcel parcel) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return Long.valueOf(parcel.readLong());
    }

    public static Object A0l(0Sn r1, Object obj) {
        Object obj2 = r1.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        ArrayList arrayList = new ArrayList();
        r1.put(obj, arrayList);
        return arrayList;
    }

    public static String A0m(GraphQlCallInput graphQlCallInput, ImagineNetworkService imagineNetworkService) {
        graphQlCallInput.A0F("surface_session_id", imagineNetworkService.A06);
        graphQlCallInput.A0F("surface", "INTENTS");
        return "surface";
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (X.QJX.A19(r5) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String A0n(X.5aO r7, java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.Integer r6 = X.AbstractC5311MmE.A01(r8, r9)
            r0 = 2132029783(0x7f143157, float:1.9698193E38)
            java.lang.String r5 = X.2ZT.A0I(r7, r0)
            r0 = 2132029784(0x7f143158, float:1.9698195E38)
            java.lang.String r4 = X.2ZT.A0I(r7, r0)
            r3 = 1
            r0 = 0
            int r2 = r6.intValue()
            java.lang.String r1 = ""
            if (r2 == r0) goto L37
            if (r2 == r3) goto L2a
            r0 = 7
            if (r2 == r0) goto L44
            if (r9 == 0) goto L3d
            boolean r0 = X.QJX.A19(r9)
            if (r0 != 0) goto L3d
        L29:
            return r9
        L2a:
            boolean r0 = X.QJX.A19(r4)
            if (r0 == 0) goto L4d
            java.lang.String r0 = X.AbstractC5311MmE.A02(r6)
            if (r0 == 0) goto L43
            return r0
        L37:
            boolean r0 = X.QJX.A19(r5)
            if (r0 == 0) goto L4e
        L3d:
            java.lang.String r9 = X.AbstractC5311MmE.A02(r6)
            if (r9 != 0) goto L29
        L43:
            return r1
        L44:
            if (r9 == 0) goto L4e
            boolean r0 = X.QJX.A19(r9)
            if (r0 != 0) goto L4e
            return r9
        L4d:
            return r4
        L4e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1603L6w.A0n(X.5aO, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String A0o(CharSequence charSequence, String str) {
        return QJX.A19(charSequence) ? String.valueOf(1KD.A01.A07()) : str;
    }

    public static String A0p(String str, Calendar calendar, Locale locale) {
        String str2 = new SimpleDateFormat(str, locale).format(calendar.getTime());
        csz.A0a(str2);
        return str2;
    }

    public static ArrayList A0q(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3692LxC(null, iArr, 14));
        return arrayList;
    }

    public static HashMap A0r(Object obj) {
        HashMap map = new HashMap();
        map.put("experiment", "none");
        map.put("group", "none");
        map.put("area", obj);
        return map;
    }

    public static 02y A0s(int i, int i2) {
        return new 02y(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static 02y A0t(Locale locale, MGN mgn) {
        return new 02y("product", mgn.product.stringValue.toLowerCase(locale));
    }

    public static 1F2 A0u() {
        3CK r0 = 1EX.A00().limitedParallelism(1, (String) null);
        csz.A0a(r0);
        return 1F0.A02(r0);
    }

    public static void A0v(int i, Object obj) {
        VoiceCardFragment voiceCardFragment;
        if (i == 0 || (voiceCardFragment = (VoiceCardFragment) obj) == null) {
            return;
        }
        VoiceCardFragment.A02(voiceCardFragment).A0B(6VF.A04);
    }

    public static void A0w(Context context, TypedArray typedArray, TextView textView) {
        int resourceId = typedArray.getResourceId(2, 0);
        if (resourceId != 0) {
            textView.setImeActionLabel(context.getText(resourceId), textView.getImeActionId());
        }
    }

    public static void A0x(Context context, TextView textView, 2RE r5, float f) {
        textView.setLetterSpacing(r5.A01 / (((int) f) / context.getResources().getDisplayMetrics().scaledDensity));
    }

    public static void A0y(Context context, MgP mgP, ImagineGeneratedMedia imagineGeneratedMedia, String str) {
        mgP.A00(context, imagineGeneratedMedia.A00, str, imagineGeneratedMedia.A0G, 0SF.A0b("Imagine_", str));
    }

    public static void A0z(Typeface typeface, 1kA r3) {
        r3.A01("typeface_family", typeface.toString());
        r3.A01("typeface_style", String.valueOf(typeface.getStyle()));
        r3.A01("typeface_is_bold", String.valueOf(typeface.isBold()));
    }

    public static void A10(GradientDrawable gradientDrawable, float[] fArr, float f, float f2) {
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f2;
        fArr[7] = f2;
        gradientDrawable.setCornerRadii(fArr);
    }

    public static void A11(Bundle bundle, Parcelable parcelable, Parcelable parcelable2, Parcelable parcelable3, String str) {
        0Da.A02(bundle, parcelable, str);
        0Da.A02(bundle, parcelable2, "thread_key");
        0Da.A02(bundle, parcelable3, "note_viewer_data_model");
    }

    public static void A12(Parcel parcel, Enum r3) {
        if (r3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(r3.name());
        }
    }

    public static void A13(SpannableString spannableString, Object obj) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableString.setSpan(obj, 0, spannableString.length(), 18);
    }

    public static void A14(Spanned spanned, 3DF r5, CharSequence charSequence) {
        SzD[] szDArr = (SzD[]) spanned.getSpans(0, charSequence.length(), SzD.class);
        if (szDArr == null || szDArr.length == 0) {
            return;
        }
        r5.A1y(true);
    }

    public static void A15(View view) {
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
    }

    public static void A16(View view, int i, int i2) {
        view.setLayoutParams(new ViewGroup.LayoutParams(i, i2));
    }

    public static void A17(View view, 1Nv r3, int i, int i2) {
        view.measure(34e.A00(i), 34e.A00(i2));
        r3.A01 = view.getMeasuredWidth();
        r3.A00 = view.getMeasuredHeight();
    }

    public static void A18(0Sn r0, Object obj, Object obj2, Object obj3) {
        1w2.A05(obj2);
        ((List) obj).add(obj2);
        1w2.A05(obj2);
        r0.put(obj2, obj3);
    }

    public static void A19(Fragment fragment) {
        fragment.getParentFragmentManager().A1T("creation_result_key", new Bundle());
    }

    public static void A1A(Fragment fragment, NoteWithUserInfo noteWithUserInfo, Serializable serializable, String str, boolean z) {
        Bundle bundle = new Bundle();
        0Da.A02(bundle, noteWithUserInfo.A01, "user");
        0Da.A02(bundle, noteWithUserInfo.A00, "note");
        bundle.putString("audience_text", str);
        bundle.putBoolean("has_active_story", z);
        bundle.putSerializable("notification_type", serializable);
        fragment.setArguments(bundle);
    }

    public static void A1B(0K2 r1, 0dC r2, String str) {
        if (r1.isSampled()) {
            r1.A9z(r2, "event_data");
            r1.A9w("avatar_session_id", str);
            r1.EAs();
        }
    }

    public static void A1C(0K2 r1, Long l, String str, String str2) {
        r1.A8Y("agent_index", l);
        r1.A9w("agent_name", str);
        r1.A9w("persona_id", str2);
    }

    public static void A1D(0oh r2, 1kA r3) {
        r3.A01("cache_current_size", String.valueOf(r2.A02()));
        r3.A01("cache_max_size", String.valueOf(AbstractC5011MfK.A00()));
        r3.A01("cache_utilization_percent", String.valueOf((int) ((r2.A02() / AbstractC5011MfK.A00()) * 100.0f)));
    }

    public static void A1E(Fzm fzm, MigColorScheme migColorScheme) {
        fzm.A28(2132410395);
        fzm.A24();
        fzm.A27(migColorScheme.DCs());
    }

    public static void A1F(1kA r2, boolean z, boolean z2) {
        r2.A01("cache_eviction_occurred", String.valueOf(z));
        r2.A01("cache_was_full", String.valueOf(z2));
    }

    public static void A1G(GraphQlCallInput graphQlCallInput, int i) {
        if (i == 0) {
            graphQlCallInput.A0G("blocked_intents", Collections.singletonList(MGL.MEMU.value));
        }
    }

    public static void A1H(Rmz rmz, String str, String str2, Throwable th) {
        0I6 r0 = rmz.A01(str, str2, (String) null, (String) null);
        if (r0 != null) {
            r0.Ffh(th);
            r0.report();
        }
    }

    public static void A1I(2pS r1, 3DF r2) {
        r1.A27(r2.A22());
    }

    public static void A1J(3DF r5, 5io r6) {
        r5.A1Q(new 5nA(new 1K1((1PS) null, r6), 1K0.A02, (Object[]) null, 0));
    }

    public static void A1K(2np r0) {
        1Pm.A00();
        Timer timer = (Timer) r0.A00;
        if (timer != null) {
            timer.cancel();
        }
    }

    public static void A1L(2np r0) {
        1Pm.A00();
        UiY uiY = (UiY) r0.A00;
        if (uiY != null) {
            uiY.A00.A00();
        }
    }

    public static void A1M(2Vu r1, int i) {
        r1.A04(new cug(i));
    }

    public static void A1N(Xfe xfe, AoM aoM, String str) {
        aoM.A04(MGM.ThreadId, str);
        aoM.A04(MGM.CanonicalSurface, "group_chat");
        aoM.A08("dep_tooltip");
        aoM.A04(MGM.PromptSessionId, Xfe.A00(xfe).A01.toString());
        aoM.A03();
    }

    public static void A1O(C0S c0s, Object obj, Object obj2, Object obj3) {
        1w2.A05(obj2);
        ((List) obj).add(obj2);
        05e r0 = c0s.A04;
        1w2.A05(obj2);
        r0.put(obj2, obj3);
    }

    public static void A1P(CharSequence charSequence, AbstractCollection abstractCollection) {
        if (charSequence == null || QJX.A19(charSequence)) {
            return;
        }
        abstractCollection.add(charSequence);
    }

    public static void A1Q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        csz.A0q(obj, 22);
        csz.A0q(obj2, 24);
        csz.A0q(obj3, 25);
        csz.A0q(obj4, 39);
        csz.A0q(obj5, 43);
    }

    public static void A1R(Object obj, java.util.Map map, int i) {
        map.put("tile_index", String.valueOf(i));
        map.put("current_screen", "results");
        map.put("prompt_id", String.valueOf(obj));
    }

    public static void A1S(String str, StringBuilder sb, int i) {
        char cCharAt = str.charAt(i);
        if (enB.A0A(cCharAt)) {
            sb.append(cCharAt);
        }
    }

    public static void A1T(String str, java.util.Map map, C4671MYt c4671MYt, int i) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            c4671MYt.A02.markerAnnotate(i, str, str2);
        }
    }

    public static void A1U(StringBuilder sb, int i) {
        sb.append(", itemIndex=");
        sb.append(i);
    }

    public static void A1V(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(((StatusElementModel) it.next()).A00.type);
    }

    public static void A1W(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (StatusComposerViewModel.A0Q((StatusElementModel) next)) {
            return;
        }
        abstractCollection.add(next);
    }

    public static void A1X(float[] fArr, float f, float f2, float f3, float f4) {
        fArr[4] = f;
        fArr[5] = f2;
        fArr[6] = f3;
        fArr[7] = f4;
    }

    public static boolean A1Y() {
        return 1B2.A09().BA3(36321808278046019L);
    }

    public static boolean A1Z(Context context, int i) {
        return context.getResources().getConfiguration().getLayoutDirection() == i;
    }

    public static boolean A1a(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A1b(2Gk r1, Fuk fuk) {
        boolean zBooleanValue = ((Boolean) 4a9.A01(r1, fuk)).booleanValue();
        r1.A07();
        return zBooleanValue;
    }
}
