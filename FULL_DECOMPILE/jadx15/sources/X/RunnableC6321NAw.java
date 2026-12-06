package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.NAw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6321NAw implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksMMRenderingValidationBinderUtil$scheduleLogIfNeeded$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ String A02;

    public RunnableC6321NAw(Context context, View view, String str) {
        this.A01 = view;
        this.A00 = context;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        View view = this.A01;
        if (view.isAttachedToWindow()) {
            Context context = this.A00;
            String str2 = this.A02;
            FbUserSession fbUserSessionA08 = 392.A08(context, 18m.A0F());
            if (18k.A1Y(1B2.A06(), 72342672492670962L)) {
                String strA0a = 001.A0a();
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                int iHashCode = strA0a.hashCode();
                if (qPLInstance != null) {
                    qPLInstance.markerStart(927006721, iHashCode);
                    qPLInstance.markerAnnotate(927006721, iHashCode, "mm_trace_id", strA0a);
                    qPLInstance.markerAnnotate(927006721, iHashCode, "os", "Android");
                }
                if (qPLInstance != null) {
                    qPLInstance.markerAnnotate(927006721, iHashCode, "surface", "mm_bloks_crawl");
                    qPLInstance.markerAnnotate(927006721, iHashCode, "ad_imp_token", str2);
                    try {
                        qPLInstance.markerPoint(927006721, iHashCode, "client_render_ready");
                    } catch (Throwable th) {
                        if (qPLInstance != null) {
                            qPLInstance.markerEnd(927006721, iHashCode, (short) 4);
                        }
                        throw th;
                    }
                }
                ArrayList arrayListA0z = 001.A0z();
                C1781LEt c1781LEt = new C1781LEt();
                c1781LEt.A07("role", "ad_unit_container");
                c1781LEt.A07("log_source_type", "bloks_extension");
                Boolean boolValueOf = Boolean.valueOf(AbstractC5270Mkw.A02(view));
                String strA00 = 7Bq.A00(236);
                c1781LEt.A03(strA00, boolValueOf);
                c1781LEt.A07("log_source", "mm_bloks_crawl");
                C1782LEu c1782LEu = new C1782LEu();
                c1782LEu.A04("width", Double.valueOf(view.getWidth()));
                c1782LEu.A04("height", Double.valueOf(view.getHeight()));
                c1781LEt.A02(c1782LEu, "size");
                arrayListA0z.add(c1781LEt);
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(view);
                while (!arrayDeque.isEmpty()) {
                    View view2 = (View) arrayDeque.removeFirst();
                    Object tag = view2.getTag(2131427886);
                    if ((tag instanceof String) && (str = (String) tag) != null) {
                        Boolean boolValueOf2 = Boolean.valueOf(AbstractC5270Mkw.A02(view2));
                        String strA01 = AbstractC5270Mkw.A01(view2);
                        if (strA01 == null) {
                            if (!(view2 instanceof ViewGroup)) {
                                strA01 = null;
                                break;
                            }
                            ArrayDeque arrayDeque2 = new ArrayDeque();
                            ViewGroup viewGroup = (ViewGroup) view2;
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                18l.A1P(viewGroup.getChildAt(i), 1, arrayDeque2);
                            }
                            while (true) {
                                if (arrayDeque2.isEmpty()) {
                                    strA01 = null;
                                    break;
                                }
                                02y r0 = (02y) arrayDeque2.removeFirst();
                                View view3 = (View) r0.first;
                                int iA0D = AbstractC1602L6v.A0D(r0);
                                strA01 = AbstractC5270Mkw.A01(view3);
                                if (strA01 != null) {
                                    break;
                                }
                                if (iA0D < 10 && (view3 instanceof ViewGroup)) {
                                    ViewGroup viewGroup2 = (ViewGroup) view3;
                                    int childCount2 = viewGroup2.getChildCount();
                                    for (int i2 = 0; i2 < childCount2; i2++) {
                                        18l.A1P(viewGroup2.getChildAt(i2), AbstractC1600L6t.A0x(iA0D), arrayDeque2);
                                    }
                                }
                            }
                        }
                        String strA02 = AbstractC5270Mkw.A00(view2);
                        if (strA02 == null) {
                            if (!(view2 instanceof ViewGroup)) {
                                strA02 = null;
                                break;
                            }
                            ArrayDeque arrayDeque3 = new ArrayDeque();
                            ViewGroup viewGroup3 = (ViewGroup) view2;
                            int childCount3 = viewGroup3.getChildCount();
                            for (int i3 = 0; i3 < childCount3; i3++) {
                                18l.A1P(viewGroup3.getChildAt(i3), 1, arrayDeque3);
                            }
                            while (true) {
                                if (arrayDeque3.isEmpty()) {
                                    strA02 = null;
                                    break;
                                }
                                02y r1 = (02y) arrayDeque3.removeFirst();
                                View view4 = (View) r1.first;
                                int iA0D2 = AbstractC1602L6v.A0D(r1);
                                strA02 = AbstractC5270Mkw.A00(view4);
                                if (strA02 != null) {
                                    break;
                                }
                                if (iA0D2 < 10 && (view4 instanceof ViewGroup)) {
                                    ViewGroup viewGroup4 = (ViewGroup) view4;
                                    int childCount4 = viewGroup4.getChildCount();
                                    for (int i4 = 0; i4 < childCount4; i4++) {
                                        18l.A1P(viewGroup4.getChildAt(i4), AbstractC1600L6t.A0x(iA0D2), arrayDeque3);
                                    }
                                }
                            }
                        }
                        C1781LEt c1781LEt2 = new C1781LEt();
                        c1781LEt2.A07("role", str);
                        c1781LEt2.A07("log_source_type", "bloks_extension");
                        c1781LEt2.A03(strA00, boolValueOf2);
                        c1781LEt2.A07("log_source", "mm_bloks_crawl");
                        C1782LEu c1782LEu2 = new C1782LEu();
                        c1782LEu2.A04("width", Double.valueOf(view2.getWidth()));
                        c1782LEu2.A04("height", Double.valueOf(view2.getHeight()));
                        c1781LEt2.A02(c1782LEu2, "size");
                        if (strA01 != null) {
                            c1781LEt2.A07("text", strA01);
                        }
                        if (strA02 != null) {
                            c1781LEt2.A07(css.A00(5), strA02);
                        }
                        arrayListA0z.add(c1781LEt2);
                        if (view2 instanceof ViewGroup) {
                            ArrayDeque arrayDeque4 = new ArrayDeque();
                            ViewGroup viewGroup5 = (ViewGroup) view2;
                            int childCount5 = viewGroup5.getChildCount();
                            for (int i5 = 0; i5 < childCount5; i5++) {
                                18l.A1P(viewGroup5.getChildAt(i5), 1, arrayDeque4);
                            }
                            while (!arrayDeque4.isEmpty()) {
                                02y r2 = (02y) arrayDeque4.removeFirst();
                                View view5 = (View) r2.first;
                                int iA0D3 = AbstractC1602L6v.A0D(r2);
                                if (view5.getTag(2131427886) instanceof String) {
                                    Sti.A04("MMRenderingValidation", 0SF.A0o("Nested render_validation_key under role '", str, "' — nested role not emitted"));
                                    break;
                                }
                                if (iA0D3 < 10 && (view5 instanceof ViewGroup)) {
                                    ViewGroup viewGroup6 = (ViewGroup) view5;
                                    int childCount6 = viewGroup6.getChildCount();
                                    for (int i6 = 0; i6 < childCount6; i6++) {
                                        18l.A1P(viewGroup6.getChildAt(i6), AbstractC1600L6t.A0x(iA0D3), arrayDeque4);
                                    }
                                }
                            }
                        }
                    } else if (view2 instanceof ViewGroup) {
                        ViewGroup viewGroup7 = (ViewGroup) view2;
                        int childCount7 = viewGroup7.getChildCount();
                        for (int i7 = 0; i7 < childCount7; i7++) {
                            arrayDeque.add(viewGroup7.getChildAt(i7));
                        }
                    }
                }
                if (qPLInstance != null) {
                    qPLInstance.markerPoint(927006721, iHashCode, "client_emit");
                }
                8kF.A00(new 2Or(1Nf.A00(fbUserSessionA08).A5Z("rendering_validation_data"), 276), new NND(strA0a, str2, 0, arrayListA0z));
                if (qPLInstance != null) {
                    qPLInstance.markerPoint(927006721, iHashCode, "client_transport_handoff");
                    qPLInstance.markerEnd(927006721, iHashCode, (short) 2);
                }
            }
        }
    }
}
