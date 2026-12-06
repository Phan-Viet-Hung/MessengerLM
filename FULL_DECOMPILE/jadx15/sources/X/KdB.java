package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdB implements Callable {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public KdB(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.$t = i;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        1bk r2;
        String str;
        if (this.$t == 0) {
            0Jy r8 = ((Oyv) this.A00).A00;
            ((QuickPerformanceLogger) r8.get()).markerPoint(48889857, 0SF.A0b(this.A04, "_end"));
            ImmutableList.Builder builder = ImmutableList.builder();
            int i = 0;
            while (true) {
                List list = (List) this.A01;
                if (i >= list.size()) {
                    break;
                }
                Future future = (Future) list.get(i);
                if (!future.isCancelled()) {
                    try {
                        Object obj = future.get(1L, TimeUnit.MILLISECONDS);
                        if (obj != null && obj != RVu.A03) {
                            builder.add(obj);
                        }
                    } catch (InterruptedException | ExecutionException | TimeoutException e) {
                        0sS.A0I("CloakingImageInferenceCallback", "Cloaking image download error [%s]", e);
                    }
                }
                i++;
            }
            ImmutableList immutableListBuild = builder.build();
            if (immutableListBuild.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) r8.get();
            String str2 = this.A03;
            quickPerformanceLogger.markerPoint(48889857, 0SF.A0b(str2, "_begin"));
            ((QuickPerformanceLogger) r8.get()).markerAnnotate(48889857, 0SF.A0b(str2, "_count_annotation"), Integer.toString(immutableListBuild.size()));
            Object objApply = ((Function) this.A02).apply(immutableListBuild);
            ((QuickPerformanceLogger) r8.get()).markerPoint(48889857, 0SF.A0b(str2, "_end"));
            return objApply;
        }
        QZ5 qz5 = new QZ5(18l.A0f(), this.A03, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 124, 44);
        String str3 = this.A04;
        if (str3 != null) {
            qz5.A0F(Fv2.A00(10), str3);
        }
        Ju8 ju8 = (Ju8) this.A00;
        if (ju8 != null) {
            ArrayList arrayListA0z = 001.A0z();
            JEw jEwA00 = ju8.A00();
            int iOrdinal = jEwA00.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 4) {
                r2 = new 1bk(95);
                if (jEwA00 == JEw.A02) {
                    str = "CELEBRITY_SELECTOR";
                } else {
                    str = jEwA00 == JEw.A04 ? "PAGE_SELECTOR" : "PERSON_SELECTOR";
                }
            } else if (iOrdinal != 3) {
                0sS.A0M("FeedbackReportMutator", "Unsupported evidence type: %s", new Object[]{jEwA00});
            } else {
                r2 = new 1bk(95);
                str = "SELECTED_MESSAGES";
            }
            r2.A0F("type", str);
            r2.A0F("payload", ju8.A00);
            arrayListA0z.add(r2);
            qz5.A0G(QJC.A00(413), arrayListA0z);
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A01(qz5, "input");
        return 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(Ijb.class, "RapidReportingSubmitReportMutation", (String) null, "input", "fbandroid", KkR.A00, 2080831649, 288, 699376801L, 699376801L, false));
    }
}
