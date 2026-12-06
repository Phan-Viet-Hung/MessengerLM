package X;

import android.app.Activity;
import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.Mgp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5090Mgp {
    public SettableFuture A00;
    public C5283MlA A01;
    public C4364MMq A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;

    public static final Activity A00(Context context) {
        Activity activityA00 = 1QE.A00(context);
        if (activityA00 != null) {
            return activityA00;
        }
        throw 001.A0Q("Unable to find activity in context");
    }

    public static final void A01(String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLoggerAsU = 7sI.A00.AsU();
        quickPerformanceLoggerAsU.markerStart(2293785);
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "fallback_triggered", true);
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "is_native_screen", true);
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "login_flow", "caa");
        quickPerformanceLoggerAsU.markerAnnotate(2293785, 18j.A00(406), "Password");
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "login_source", "Login");
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "credential_type", str);
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "login_request_try_num", i);
        quickPerformanceLoggerAsU.markerAnnotate(2293785, "entry_point", str2);
    }

    public final void A02(Context context, C4413MOo c4413MOo, Function0 function0, Function0 function1) {
        boolean zA1S = 18m.A1S(context, c4413MOo);
        C5283MlA.A02("aymh_login_clicked");
        Activity activityA00 = A00(context);
        JSONObject jSONObjectA1B = 001.A1B();
        jSONObjectA1B.put("user_id", c4413MOo.A02);
        jSONObjectA1B.put("device_id", 1Y8.A0H());
        jSONObjectA1B.put("family_device_id", 1Y8.A0I());
        19I.A0H(UoM.A00);
        jSONObjectA1B.put("waterfall_id", L74.A00.A02());
        jSONObjectA1B.put("machine_id", 1Y8.A0J());
        jSONObjectA1B.put("login_source", "AccountsYouMayHave");
        jSONObjectA1B.put("from_native_screen", zA1S);
        jSONObjectA1B.put("trigger_login_events", zA1S);
        JSONArray jSONArray = new JSONArray();
        for (MNC mnc : c4413MOo.A03) {
            JSONObject jSONObjectA1B2 = 001.A1B();
            jSONObjectA1B2.put("credential_type", mnc.A00);
            jSONObjectA1B2.put("token", mnc.A01);
            jSONArray.put(jSONObjectA1B2);
        }
        jSONObjectA1B.put("credentials", jSONArray);
        Swz swzA00 = UoM.A00(activityA00);
        UjV ujV = new UjV("com.bloks.www.bloks.caa.login.async.auth_login_request");
        String string = jSONObjectA1B.toString();
        StringBuilder sbA0v = 001.A0v("{");
        if (string != null) {
            sbA0v.append("\"client_input_params\":");
            sbA0v.append(string);
        }
        sbA0v.append("}");
        HashMap mapA12 = 001.A12();
        mapA12.put("params", sbA0v.toString());
        ujV.A02 = mapA12;
        ujV.A00 = new Mz9(this, function0, function1, zA1S ? 1 : 0);
        ujV.A00(activityA00, swzA00);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    public final void A03(Context context, String str, String str2, Function0 function0, Function0 function1) {
        ?? A1Q = 18m.A1Q(context, str);
        this.A03.invoke();
        Activity activityA00 = A00(context);
        HashMap mapA12 = 001.A12();
        HashMap mapA13 = 001.A12();
        BitSet bitSetA0y = Fv3.A0y(A1Q == true ? 1 : 0);
        mapA12.put("device_id", 1Y8.A0H());
        mapA12.put("family_device_id", 1Y8.A0I());
        19I r0 = UoM.A00;
        mapA12.put("qe_device_id", null);
        mapA12.put("layered_homepage_experiment_group", str2);
        mapA12.put(18j.A00(3097), "login_home_native_integration_point");
        bitSetA0y.set(0);
        18l.A1R("is_platform_login", mapA12, false);
        mapA12.put(7Bq.A00(1528), null);
        Boolean boolValueOf = Boolean.valueOf((boolean) A1Q);
        mapA12.put("should_expand_layered_bottom_sheet", boolValueOf);
        mapA12.put("is_caa_perf_enabled", boolValueOf);
        mapA12.put("nested_nta_variant", 18j.A00(107));
        19I.A0H(UoM.A00);
        mapA12.put("waterfall_id", L74.A00.A02());
        mapA12.put("calling_screen_id", this.A02.A00);
        mapA12.put("entrypoint", str);
        Swz swzA00 = UoM.A00(activityA00);
        Mz9 mz9 = new Mz9(this, function0, function1, 3);
        if (bitSetA0y.nextClearBit(0) < A1Q) {
            throw 001.A0Q(4HV.A00(12));
        }
        4HY.A0I(mz9, "com.bloks.www.bloks.caa.reg.aymh_create_account_button.async", mapA12, mapA13).A00(activityA00, swzA00);
    }
}
