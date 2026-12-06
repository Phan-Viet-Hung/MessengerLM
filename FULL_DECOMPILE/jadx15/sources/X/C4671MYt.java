package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MYt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4671MYt {
    public 19I A00;
    public 19I A01;
    public QuickPerformanceLogger A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Function0 A08;

    public static final void A00(String str, C4671MYt c4671MYt, int i, short s) {
        Integer num;
        String str2;
        String str3;
        if ("parsed_response".equals(str) || "failed_to_parse".equals(str)) {
            num = 0Rv.A00;
        } else {
            num = ("rendered".equals(str) || "failed_to_render".equals(str)) ? 0Rv.A01 : 0Rv.A0C;
        }
        Integer num2 = s == 2 ? 0Rv.A01 : 0Rv.A0C;
        QuickPerformanceLogger quickPerformanceLogger = c4671MYt.A02;
        quickPerformanceLogger.markerAnnotate(i, "end_reason", str);
        quickPerformanceLogger.markerEnd(i, s);
        0Iz r1 = (0Iz) 19I.A0F(c4671MYt.A01);
        if (r1 == null || (str2 = c4671MYt.A05) == null) {
            return;
        }
        0K2 r3 = r1.A5Z(18j.A00(3254));
        if (r3.isSampled()) {
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            linkedHashMapA13.put("response_id", str2);
            String str4 = c4671MYt.A03;
            if (str4 != null) {
                linkedHashMapA13.put("chunk_id", str4);
            }
            String str5 = c4671MYt.A07;
            if (str5 != null) {
                linkedHashMapA13.put("thread_type", str5);
            }
            String str6 = c4671MYt.A04;
            if (str6 != null) {
                linkedHashMapA13.put("is_optimistic", str6);
            }
            r3.A8Y("event_time_stamp", (Long) c4671MYt.A08.invoke());
            String str7 = c4671MYt.A06;
            if (str7 != null) {
                str2 = str7;
            }
            r3.A9w("session_id", str2);
            switch (num.intValue()) {
                case 0:
                    str3 = "parsing";
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    str3 = "rendering";
                    break;
                default:
                    str3 = "unknown";
                    break;
            }
            r3.A9w("context", str3);
            r3.A9w("status", 1 - num2.intValue() != 0 ? "failure" : "success");
            r3.A9w("platform", "android");
            r3.A8a("payload", linkedHashMapA13);
            r3.EAs();
        }
    }
}
