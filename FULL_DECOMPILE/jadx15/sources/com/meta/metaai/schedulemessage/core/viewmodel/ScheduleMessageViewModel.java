package com.meta.metaai.schedulemessage.core.viewmodel;

import X.04M;
import X.0Rv;
import X.0S4;
import X.18k;
import X.1B2;
import X.1G9;
import X.1HI;
import X.1bk;
import X.1cj;
import X.1ck;
import X.1cu;
import X.39e;
import X.3Bc;
import X.3D3;
import X.4HV;
import X.4HW;
import X.4HX;
import X.5Bx;
import X.7Br;
import X.AbstractC1602L6v;
import X.C4358MMi;
import X.C4431MPg;
import X.C4634MXi;
import X.C4755Mb7;
import X.C5130MhU;
import X.C5165Mi4;
import X.C5331Mmb;
import X.C6167N4v;
import X.C6168N4w;
import X.C6169N4x;
import X.C6357NCg;
import X.C6436NGe;
import X.Dhq;
import X.Fuk;
import X.HqC;
import X.Ime;
import X.InterfaceC6707NSb;
import X.MU1;
import X.NCK;
import X.NI5;
import X.NKD;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.c7q;
import X.csz;
import X.iOR;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerNotableEventsProvider;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ScheduleMessageViewModel extends ViewModel {
    public LifecycleCoroutineScope A00;
    public C4634MXi A01;
    public MessengerNotableEventsProvider A02;
    public MessengerScheduleMessageSender A03;
    public InterfaceC6707NSb A04;
    public C4755Mb7 A05;
    public C4358MMi A06;
    public Yoq A07;
    public Yoq A08;
    public Fuk A09;
    public Fuk A0A;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006b, B:36:0x006f, B:38:0x0073, B:50:0x009e, B:41:0x007b, B:42:0x0080, B:44:0x0086, B:46:0x0092, B:48:0x0096, B:49:0x009d, B:51:0x00a1, B:52:0x00a3, B:25:0x0050, B:27:0x0054), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006b, B:36:0x006f, B:38:0x0073, B:50:0x009e, B:41:0x007b, B:42:0x0080, B:44:0x0086, B:46:0x0092, B:48:0x0096, B:49:0x009d, B:51:0x00a1, B:52:0x00a3, B:25:0x0050, B:27:0x0054), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x007b A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006b, B:36:0x006f, B:38:0x0073, B:50:0x009e, B:41:0x007b, B:42:0x0080, B:44:0x0086, B:46:0x0092, B:48:0x0096, B:49:0x009d, B:51:0x00a1, B:52:0x00a3, B:25:0x0050, B:27:0x0054), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0086 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006b, B:36:0x006f, B:38:0x0073, B:50:0x009e, B:41:0x007b, B:42:0x0080, B:44:0x0086, B:46:0x0092, B:48:0x0096, B:49:0x009d, B:51:0x00a1, B:52:0x00a3, B:25:0x0050, B:27:0x0054), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0080 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final Object A00(ScheduleMessageViewModel scheduleMessageViewModel, String str, 5Bx r11) throws 0S4 {
        boolean z;
        C6436NGe c6436NGeA00;
        Object value;
        C5331Mmb c5331Mmb;
        C5130MhU c5130MhU;
        List list;
        C4358MMi c4358MMi;
        Yoq yoq;
        Object value2;
        C5331Mmb c5331Mmb2;
        C5130MhU c5130MhU2;
        Iterator it;
        int i;
        if (r11 instanceof C6436NGe) {
            z = ((C6436NGe) r11).$t == 18;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r11;
            int i2 = c6436NGeA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(scheduleMessageViewModel, r11, 18);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(scheduleMessageViewModel, r11, 18);
        }
        Object objA03 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i3 = c6436NGeA00.A00;
        try {
            if (i3 == 0) {
                04M.A01(objA03);
                C4358MMi c4358MMi2 = scheduleMessageViewModel.A06;
                if (c4358MMi2 != null && c4358MMi2.A07 && !c4358MMi2.A06) {
                    c4358MMi2.A01.markerPoint(814298918, "birthdays_fetch_start");
                }
                MessengerNotableEventsProvider messengerNotableEventsProvider = scheduleMessageViewModel.A02;
                if (messengerNotableEventsProvider != null) {
                    String str2 = scheduleMessageViewModel.A05.A00;
                    C6436NGe.A02(c6436NGeA00);
                    objA03 = messengerNotableEventsProvider.A03(str2, str, c6436NGeA00);
                    if (objA03 == r4) {
                        return r4;
                    }
                } else {
                    list = QJa.A00;
                }
                c4358MMi = scheduleMessageViewModel.A06;
                if (c4358MMi != null) {
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (((C5165Mi4) it.next()).A01 != 0Rv.A00 && (i = i + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                    } else {
                        i = 0;
                    }
                    c4358MMi.A00(i);
                }
                yoq = scheduleMessageViewModel.A08;
                do {
                    value2 = yoq.getValue();
                    c5331Mmb2 = (C5331Mmb) value2;
                    c5130MhU2 = c5331Mmb2.A04;
                } while (!yoq.AYl(value2, C5331Mmb.A00(null, C5130MhU.A00(c5130MhU2.A00, NCK.A00(QJb.A1D(list, c5130MhU2.A01), 23), false, c5130MhU2.A02), c5331Mmb2, null, null, null, null, null, 0, 0, 0, 524095, false, false, false, false, false, false, false)));
                return list;
            }
            if (i3 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA03);
            list = (List) objA03;
            if (list == null) {
                list = QJa.A00;
            }
            c4358MMi = scheduleMessageViewModel.A06;
            if (c4358MMi != null) {
                if (list instanceof Collection) {
                    it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((C5165Mi4) it.next()).A01 != 0Rv.A00) {
                        }
                    }
                } else {
                    it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((C5165Mi4) it.next()).A01 != 0Rv.A00) {
                        }
                    }
                }
                c4358MMi.A00(i);
            }
            yoq = scheduleMessageViewModel.A08;
            do {
                value2 = yoq.getValue();
                c5331Mmb2 = (C5331Mmb) value2;
                c5130MhU2 = c5331Mmb2.A04;
            } while (!yoq.AYl(value2, C5331Mmb.A00(null, C5130MhU.A00(c5130MhU2.A00, NCK.A00(QJb.A1D(list, c5130MhU2.A01), 23), false, c5130MhU2.A02), c5331Mmb2, null, null, null, null, null, 0, 0, 0, 524095, false, false, false, false, false, false, false)));
            return list;
        } catch (Exception unused) {
            C4358MMi c4358MMi3 = scheduleMessageViewModel.A06;
            if (c4358MMi3 != null) {
                c4358MMi3.A00(0);
            }
            Yoq yoq2 = scheduleMessageViewModel.A08;
            do {
                value = yoq2.getValue();
                c5331Mmb = (C5331Mmb) value;
                c5130MhU = c5331Mmb.A04;
            } while (!yoq2.AYl(value, C5331Mmb.A00(null, C5130MhU.A00(c5130MhU.A00, c5130MhU.A01, false, c5130MhU.A02), c5331Mmb, null, null, null, null, null, 0, 0, 0, 524095, false, false, false, false, false, false, false)));
            return QJa.A00;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public static final Object A01(ScheduleMessageViewModel scheduleMessageViewModel, List list, 5Bx r21) throws 0S4 {
        boolean z;
        C6436NGe c6436NGeA00;
        Object value;
        C4358MMi c4358MMi;
        39e c7qVar;
        Object value2;
        if (r21 instanceof C6436NGe) {
            z = ((C6436NGe) r21).$t == 17;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r21;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(scheduleMessageViewModel, r21, 17);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(scheduleMessageViewModel, r21, 17);
        }
        Object obj = c6436NGeA00.A02;
        1HI r6 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                C4358MMi c4358MMi2 = scheduleMessageViewModel.A06;
                if (c4358MMi2 != null && c4358MMi2.A07 && !c4358MMi2.A06) {
                    c4358MMi2.A01.markerPoint(814298918, "suggestions_stream_start");
                }
                C4634MXi c4634MXi = scheduleMessageViewModel.A01;
                if (c4634MXi != null) {
                    String str = scheduleMessageViewModel.A05.A00;
                    if (18k.A1Y(18k.A0X(list, 1), 72343342507505380L) || 18k.A1Y(1B2.A06(), 72343342507636454L)) {
                        ArrayList arrayListA0T = Dhq.A0T(list);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C5165Mi4 c5165Mi4 = (C5165Mi4) it.next();
                            arrayListA0T.add(new 1bk(c5165Mi4.A03, c5165Mi4.A05, 98));
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                        graphQlQueryParamSetA0Q.A06("thread_id", str);
                        HqC.A1H(graphQlQueryParamSetA0Q, 10);
                        graphQlQueryParamSetA0Q.A07("upcoming_birthdays", arrayListA0T);
                        1ck r7 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(Ime.class, "ScheduledSendSuggestionsQuery", (String) null, "fbandroid", NKD.A00, -1600755746, 0, 2685758114L, 2685758114L, false));
                        r7.A06(0L);
                        ((3D3) r7).A07 = 1cu.A03;
                        c7qVar = new c7q(c4634MXi, MU1.A00(c4634MXi.A01, r7), 1);
                    } else {
                        c7qVar = new 39e(QJa.A00);
                    }
                    C6357NCg c6357NCg = new C6357NCg(scheduleMessageViewModel, 26);
                    C6436NGe.A02(c6436NGeA00);
                    if (c7qVar.collect(c6357NCg, c6436NGeA00) == r6) {
                        return r6;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            Yoq yoq = scheduleMessageViewModel.A08;
            do {
                value2 = yoq.getValue();
            } while (!yoq.AYl(value2, C5331Mmb.A00(null, null, (C5331Mmb) value2, null, null, null, null, null, 0, 0, 0, 524031, false, false, false, false, false, false, false)));
            A02(scheduleMessageViewModel);
        } catch (Exception e) {
            if (!(e instanceof CancellationException) && (c4358MMi = scheduleMessageViewModel.A06) != null) {
                c4358MMi.A01("stream_error");
            }
            Yoq yoq2 = scheduleMessageViewModel.A08;
            do {
                value = yoq2.getValue();
            } while (!yoq2.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 524031, false, false, false, false, false, false, false)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[PHI: r6
      0x00a5: PHI (r6v4 int) = (r6v1 int), (r6v6 int) binds: [B:37:0x00a1, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    public static final void A02(ScheduleMessageViewModel scheduleMessageViewModel) throws 0S4 {
        int i;
        Iterator it;
        List list = ((C5331Mmb) scheduleMessageViewModel.A08.getValue()).A04.A01;
        C4358MMi c4358MMi = scheduleMessageViewModel.A06;
        if (c4358MMi != null) {
            boolean z = list instanceof Collection;
            int i2 = 0;
            if (z && list.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((C5165Mi4) it2.next()).A01 == 0Rv.A0C && (i = i + 1) < 0) {
                        3Bc.A0K();
                        throw 0S4.createAndThrow();
                    }
                }
                if (!z) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (((C5165Mi4) it.next()).A01 != 0Rv.A0N && (i2 = i2 + 1) < 0) {
                            3Bc.A0K();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                if (c4358MMi.A07 && !c4358MMi.A06) {
                    QuickPerformanceLogger quickPerformanceLogger = c4358MMi.A01;
                    quickPerformanceLogger.markerPoint(814298918, "suggestions_stream_end");
                    quickPerformanceLogger.markerAnnotate(814298918, "contextual_count", String.valueOf(i));
                    quickPerformanceLogger.markerAnnotate(814298918, 4HV.A00(83), String.valueOf(i2));
                    quickPerformanceLogger.markerAnnotate(814298918, "total_chunk_received", String.valueOf(c4358MMi.A00));
                }
            }
            if (!list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((C5165Mi4) it.next()).A01 != 0Rv.A0N) {
                    }
                }
            }
            if (c4358MMi.A07) {
                QuickPerformanceLogger quickPerformanceLogger2 = c4358MMi.A01;
                quickPerformanceLogger2.markerPoint(814298918, "suggestions_stream_end");
                quickPerformanceLogger2.markerAnnotate(814298918, "contextual_count", String.valueOf(i));
                quickPerformanceLogger2.markerAnnotate(814298918, 4HV.A00(83), String.valueOf(i2));
                quickPerformanceLogger2.markerAnnotate(814298918, "total_chunk_received", String.valueOf(c4358MMi.A00));
            }
        }
        if (list.isEmpty()) {
            if (c4358MMi != null) {
                c4358MMi.A01("no_content_received");
            }
        } else {
            if (c4358MMi == null || !c4358MMi.A07 || c4358MMi.A06) {
                return;
            }
            c4358MMi.A06 = true;
            c4358MMi.A01.markerEnd(814298918, (short) 2);
        }
    }

    public final void A03() {
        Object value;
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 387071, false, false, false, false, false, false, false)));
    }

    public final void A04() {
        Object value;
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 327679, false, false, false, false, false, true, false)));
    }

    public final void A05() {
        Object value;
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 327679, false, false, false, false, true, false, false)));
    }

    public final void A06(C5165Mi4 c5165Mi4) {
        Object value;
        C5331Mmb c5331Mmb;
        String strA12;
        Date time;
        C5130MhU c5130MhU;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(c5165Mi4.A00);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
        String str = c5165Mi4.A0A;
        if (str == null) {
            str = "";
        }
        Integer num = c5165Mi4.A01;
        Integer num2 = 0Rv.A0C;
        int i = (num == num2 || num == 0Rv.A0N) ? calendar.get(11) : 9;
        int i2 = (num == num2 || num == 0Rv.A0N) ? calendar.get(12) : 0;
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
            c5331Mmb = (C5331Mmb) value;
            strA12 = 4HW.A12(str);
            time = calendar2.getTime();
            csz.A0a(time);
            c5130MhU = c5331Mmb.A04;
        } while (!yoq.AYl(value, C5331Mmb.A00(null, C5130MhU.A00(c5165Mi4, c5130MhU.A01, c5130MhU.A03, c5130MhU.A02), c5331Mmb, null, strA12, null, time, null, i, i2, 0, 524176, false, false, false, false, false, false, false)));
        Yoq yoq2 = this.A07;
        C6168N4w c6168N4w = new C6168N4w();
        c6168N4w.A00 = str;
        AbstractC1602L6v.A1P(yoq2, c6168N4w);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final void A07(C4431MPg c4431MPg) {
        boolean z;
        TimeZone timeZone;
        Object value;
        String str;
        Date time;
        int i;
        int i2;
        String str2 = c4431MPg.A05;
        if (str2 == null || (timeZone = TimeZone.getTimeZone(str2)) == null) {
            z = false;
            timeZone = TimeZone.getDefault();
        } else {
            z = true;
            if (!str2.equals(timeZone.getID())) {
                z = false;
                timeZone = TimeZone.getDefault();
            }
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(c4431MPg.A01);
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
            str = c4431MPg.A04;
            time = calendar.getTime();
            csz.A0a(time);
            i = calendar.get(11);
            i2 = calendar.get(12);
            csz.A0p(timeZone);
        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, c4431MPg, str, iOR.A00(timeZone), time, timeZone, i, i2, 0, 204784, false, false, false, false, false, false, z)));
    }

    public final void A08(String str) {
        csz.A0q(str, 0);
        Yoq yoq = this.A08;
        yoq.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq.getValue(), null, 4HW.A12(str), null, null, null, 0, 0, 0, 524254, false, false, false, false, false, false, false));
    }

    public final void A09(Function1 function1, Function0 function0) {
        Yoq yoq = this.A08;
        C5331Mmb c5331Mmb = (C5331Mmb) yoq.getValue();
        Date date = c5331Mmb.A08;
        int i = c5331Mmb.A01;
        int i2 = c5331Mmb.A02;
        Calendar calendar = Calendar.getInstance(c5331Mmb.A09);
        calendar.setTime(date);
        AbstractC1602L6v.A1V(calendar, i, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis <= 4HX.A08()) {
            yoq.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq.getValue(), null, null, null, null, null, 0, 0, 2132029751, 524255, false, false, false, false, false, false, false));
            Yoq yoq2 = this.A07;
            C6169N4x c6169N4x = new C6169N4x();
            c6169N4x.A00 = 2132029751;
            AbstractC1602L6v.A1Q(yoq2, null, c6169N4x);
            function0.invoke();
            return;
        }
        yoq.Fpa(C5331Mmb.A00(null, null, c5331Mmb, null, null, null, null, null, 0, 0, 0, 524271, true, false, false, false, false, false, false));
        Yoq yoq3 = this.A07;
        C6167N4v c6167N4v = new C6167N4v();
        c6167N4v.A00 = 2132029753;
        AbstractC1602L6v.A1Q(yoq3, null, c6167N4v);
        1G9.A07(new NI5(c5331Mmb, this, (5Bx) null, function0, function1, timeInMillis), this.A00);
    }
}
