package com.meta.metaai.task.core.viewmodel;

import X.001;
import X.04M;
import X.0Rv;
import X.18k;
import X.1G9;
import X.1HI;
import X.1X3;
import X.5Bx;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.C1655L8w;
import X.C4030M9b;
import X.C4033M9e;
import X.C4034M9f;
import X.C4398MNz;
import X.C4756Mb8;
import X.C4816Mc8;
import X.C5030Mfh;
import X.C5175MiF;
import X.C5287MlS;
import X.C5308Mm6;
import X.C6436NGe;
import X.EnumC4224MGz;
import X.EnumC4232MHh;
import X.EnumC4233MHi;
import X.EnumC4234MHj;
import X.FbG;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6718NSm;
import X.M9Z;
import X.MB7;
import X.MCN;
import X.MDQ;
import X.MJH;
import X.MUP;
import X.N7A;
import X.N7C;
import X.N7D;
import X.N7E;
import X.N7G;
import X.NGT;
import X.NGa;
import X.NHk;
import X.QJX;
import X.Yoq;
import X.csz;
import X.iQX;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.task.core.data.TaskRepository;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TaskViewModel extends ViewModel {
    public static Yoq A0C;
    public static Yoq A0D;
    public LifecycleCoroutineScope A00;
    public InterfaceC6707NSb A01;
    public C5030Mfh A02;
    public TaskRepository A03;
    public C5175MiF A04;
    public iQX A05;
    public Yoq A06;
    public Yoq A07;
    public Fuk A08;
    public Fuk A09;
    public boolean A0A;
    public boolean A0B;

    public static final C4816Mc8 A00(TaskViewModel taskViewModel) {
        C4816Mc8 c4816Mc8A00 = C5308Mm6.A00(taskViewModel.A07);
        if (c4816Mc8A00 != null) {
            return c4816Mc8A00;
        }
        MB7 mb7 = taskViewModel.A0D() ? MB7.ALL_CHAT_MEMBERS : MB7.ONLY_YOU;
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        Date time = calendar.getTime();
        csz.A0a(time);
        return new C4816Mc8(MDQ.ONE_TIME, mb7, "", "", time, time.getTime());
    }

    public static final C4816Mc8 A01(TaskViewModel taskViewModel, int i) {
        Object next;
        Yoq yoq = taskViewModel.A07;
        if (((C5308Mm6) yoq.getValue()).A05 instanceof C4033M9e) {
            Iterator it = MUP.A00(yoq).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((InterfaceC6718NSm) next).getIndex() != i);
            InterfaceC6718NSm interfaceC6718NSm = (InterfaceC6718NSm) next;
            if (interfaceC6718NSm != null && (interfaceC6718NSm instanceof N7D)) {
                return ((N7D) interfaceC6718NSm).A01;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    public static final Object A02(C4816Mc8 c4816Mc8, TaskViewModel taskViewModel, Integer num, 5Bx r10, Function0 function0, Function0 function1) {
        NGa nGa;
        Object value;
        N7E n7e;
        Number number;
        if (r10 instanceof NGa) {
            nGa = (NGa) r10;
            if (nGa.$t == 10) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(taskViewModel, r10, 10);
                }
            } else {
                nGa = new NGa(taskViewModel, r10, 10);
            }
        } else {
            nGa = new NGa(taskViewModel, r10, 10);
        }
        Object objA0A = nGa.A05;
        1HI r5 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 == 0) {
            04M.A01(objA0A);
            C5030Mfh c5030Mfh = taskViewModel.A02;
            C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_DELETE, EnumC4234MHj.DELETE, c5030Mfh);
            Yoq yoq = taskViewModel.A06;
            do {
                value = yoq.getValue();
                n7e = new N7E();
                n7e.A00 = 2132029831;
            } while (!AbstractC1600L6t.A1a(value, n7e, yoq));
            TaskRepository taskRepository = taskViewModel.A03;
            List listSingletonList = Collections.singletonList(c4816Mc8.A03);
            nGa.A01 = null;
            nGa.A02 = function0;
            nGa.A03 = function1;
            nGa.A04 = num;
            nGa.A00 = 1;
            objA0A = taskRepository.A0A(listSingletonList, nGa);
            number = num;
            if (objA0A == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            Number number2 = (Number) nGa.A04;
            function1 = (Function0) nGa.A03;
            function0 = (Function0) nGa.A02;
            04M.A01(objA0A);
            number = number2;
        }
        if (001.A1V(objA0A)) {
            if (number != null) {
                List listA00 = MUP.A00(taskViewModel.A07);
                ArrayList<InterfaceC6718NSm> arrayListA0z = 001.A0z();
                for (Object obj : listA00) {
                    if (((InterfaceC6718NSm) obj).getIndex() != number.intValue()) {
                        arrayListA0z.add(obj);
                    }
                }
                ArrayList arrayListA0z2 = 001.A0z();
                for (InterfaceC6718NSm interfaceC6718NSm : arrayListA0z) {
                    if (interfaceC6718NSm instanceof N7D) {
                        arrayListA0z2.add(((N7D) interfaceC6718NSm).A01);
                    }
                }
                A08(taskViewModel, arrayListA0z2);
            }
            while (!AbstractC1602L6v.A1a(taskViewModel.A06)) {
            }
            function0.invoke();
        } else {
            Yoq yoq2 = taskViewModel.A06;
            do {
            } while (!C5287MlS.A01(0Rv.A01, yoq2.getValue(), function0, function1, yoq2));
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    public static final Object A03(C4816Mc8 c4816Mc8, TaskViewModel taskViewModel, 5Bx r8) {
        C6436NGe c6436NGeA00;
        Object value;
        N7E n7e;
        Object value2;
        N7G n7g;
        if (r8 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r8;
            if (c6436NGeA00.$t == 27) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(taskViewModel, r8, 27);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(taskViewModel, r8, 27);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(taskViewModel, r8, 27);
        }
        Object objA0B = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA0B);
            Yoq yoq = taskViewModel.A06;
            do {
                value = yoq.getValue();
                n7e = new N7E();
                n7e.A00 = 2132029866;
            } while (!AbstractC1600L6t.A1a(value, n7e, yoq));
            TaskRepository taskRepository = taskViewModel.A03;
            List listSingletonList = Collections.singletonList(c4816Mc8.A03);
            C6436NGe.A02(c6436NGeA00);
            objA0B = taskRepository.A0B(listSingletonList, c6436NGeA00);
            if (objA0B == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA0B);
        }
        boolean zA1V = 001.A1V(objA0B);
        Yoq yoq2 = taskViewModel.A06;
        if (zA1V) {
            while (!AbstractC1602L6v.A1a(yoq2)) {
            }
        } else {
            do {
                value2 = yoq2.getValue();
                C5287MlS c5287MlS = new C5287MlS(null, "Failed to trigger update for task", C1655L8w.A01(54), C1655L8w.A01(55));
                n7g = new N7G();
                n7g.A00 = c5287MlS;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!yoq2.AYl(value2, n7g));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    public static final Object A04(TaskViewModel taskViewModel, 5Bx r15) {
        NGT ngt;
        String str;
        Object value;
        C5308Mm6 c5308Mm6A0q;
        MJH mjh;
        String str2;
        if (r15 instanceof NGT) {
            ngt = (NGT) r15;
            if (ngt.$t == 8) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(taskViewModel, r15, 8);
                }
            } else {
                ngt = new NGT(taskViewModel, r15, 8);
            }
        } else {
            ngt = new NGT(taskViewModel, r15, 8);
        }
        Object objA04 = ngt.A01;
        1HI r4 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(objA04);
            taskViewModel.A0B = true;
            iQX iqx = taskViewModel.A05;
            C5175MiF c5175MiF = taskViewModel.A04;
            boolean z = c5175MiF.A0I;
            MetaAILoggingParams metaAILoggingParams = c5175MiF.A01;
            csz.A0q(metaAILoggingParams, 1);
            QuickPerformanceLogger quickPerformanceLogger = iqx.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerStart(476126287);
                quickPerformanceLogger.markerAnnotate(476126287, "entry_point", metaAILoggingParams.A09);
                quickPerformanceLogger.markerAnnotate(476126287, "thread_type", String.valueOf(metaAILoggingParams.A01));
            }
            if (z && quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(476126287, "is_e2ee", "1");
            }
            TaskRepository taskRepository = taskViewModel.A03;
            if (z) {
                String str3 = c5175MiF.A06;
                str = str3 != null ? str3 : "";
                MCN mcn = c5175MiF.A02;
                String str4 = c5175MiF.A05;
                ngt.A00 = 1;
                objA04 = taskRepository.A05(mcn, str, str4, ngt);
            } else {
                String str5 = c5175MiF.A09;
                String str6 = c5175MiF.A07;
                str = str6 != null ? str6 : "";
                MCN mcn2 = c5175MiF.A02;
                String str7 = c5175MiF.A0A;
                String str8 = c5175MiF.A05;
                ngt.A00 = 2;
                objA04 = taskRepository.A04(mcn2, str5, str, str7, str8, ngt);
            }
            if (objA04 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw 18k.A0i();
            }
            04M.A01(objA04);
        }
        C4398MNz c4398MNz = (C4398MNz) objA04;
        if (c4398MNz != null) {
            String str9 = c4398MNz.A00;
            if (str9 != null && !QJX.A19(str9)) {
                taskViewModel.A0A = true;
                QuickPerformanceLogger quickPerformanceLogger2 = taskViewModel.A05.A00;
                if (quickPerformanceLogger2 != null) {
                    quickPerformanceLogger2.markerPoint(476126287, "first_token_received");
                }
            }
            String str10 = c4398MNz.A01;
            if (str10 != null) {
                C5030Mfh c5030Mfh = taskViewModel.A02;
                c5030Mfh.A01.A01(str10);
                C4756Mb8 c4756Mb8 = c5030Mfh.A01;
                c4756Mb8.A02(str10);
                c4756Mb8.A03(str10);
                QuickPerformanceLogger quickPerformanceLogger3 = taskViewModel.A05.A00;
                if (quickPerformanceLogger3 != null) {
                    quickPerformanceLogger3.markerAnnotate(476126287, "bot_response_id", str10);
                }
            }
        }
        Yoq yoq = taskViewModel.A07;
        do {
            value = yoq.getValue();
            c5308Mm6A0q = AbstractC1600L6t.A0q(yoq);
            if (c4398MNz == null || (str2 = c4398MNz.A00) == null || str2.length() == 0) {
                mjh = C4030M9b.A00;
            } else {
                QuickPerformanceLogger quickPerformanceLogger4 = taskViewModel.A05.A00;
                if (quickPerformanceLogger4 != null) {
                    quickPerformanceLogger4.markerPoint(476126287, "chunk_1_rendered");
                }
                M9Z m9z = new M9Z();
                m9z.A00 = str2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mjh = m9z;
            }
        } while (!yoq.AYl(value, C5308Mm6.A01(null, null, mjh, null, null, c5308Mm6A0q, null, null, 991, false)));
        QuickPerformanceLogger quickPerformanceLogger5 = taskViewModel.A05.A00;
        if (c4398MNz != null) {
            if (quickPerformanceLogger5 != null) {
                quickPerformanceLogger5.markerEnd(476126287, (short) 2);
            }
        } else if (quickPerformanceLogger5 != null) {
            quickPerformanceLogger5.markerEnd(476126287, (short) 3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    public static final Object A05(TaskViewModel taskViewModel, 5Bx r6) {
        C6436NGe c6436NGeA00;
        if (r6 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r6;
            if (c6436NGeA00.$t == 26) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(taskViewModel, r6, 26);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(taskViewModel, r6, 26);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(taskViewModel, r6, 26);
        }
        Object objA08 = c6436NGeA00.A02;
        1HI r3 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA08);
            boolean zA0D = taskViewModel.A0D();
            C5175MiF c5175MiF = taskViewModel.A04;
            String strA01 = zA0D ? c5175MiF.A09 : c5175MiF.A01();
            TaskRepository taskRepository = taskViewModel.A03;
            String str = c5175MiF.A08;
            if (str == null) {
                str = strA01;
            }
            C6436NGe.A02(c6436NGeA00);
            objA08 = taskRepository.A08(str, c6436NGeA00);
            if (objA08 == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA08);
        }
        List list = (List) objA08;
        if (list != null) {
            A08(taskViewModel, list);
        }
        return Unit.INSTANCE;
    }

    public static final void A06(TaskViewModel taskViewModel) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(A00(taskViewModel).A05);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.setTimeInMillis(A00(taskViewModel).A00);
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, i3);
        Date time = calendar.getTime();
        csz.A0a(time);
        taskViewModel.A0B(time);
    }

    public static final void A07(TaskViewModel taskViewModel, Integer num) {
        C4816Mc8 c4816Mc8A01 = num != null ? A01(taskViewModel, num.intValue()) : null;
        Yoq yoq = taskViewModel.A07;
        do {
        } while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(c4816Mc8A01 == null ? A00(taskViewModel) : c4816Mc8A01, null, null, null, null, AbstractC1600L6t.A0q(yoq), num, null, 1011, false)));
    }

    public static final void A08(TaskViewModel taskViewModel, List list) {
        int iA05;
        ArrayList arrayListA0z = 001.A0z();
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : list) {
            C4816Mc8 c4816Mc8 = (C4816Mc8) obj;
            if (c4816Mc8.A01 != MDQ.ONE_TIME || c4816Mc8.A05.compareTo(new Date()) > 0) {
                arrayListA0z2.add(obj);
            }
        }
        ArrayList arrayListA0z3 = 001.A0z();
        for (Object obj2 : list) {
            C4816Mc8 c4816Mc9 = (C4816Mc8) obj2;
            if (c4816Mc9.A01 == MDQ.ONE_TIME && c4816Mc9.A05.compareTo(new Date()) <= 0) {
                arrayListA0z3.add(obj2);
            }
        }
        if (arrayListA0z2.isEmpty() && arrayListA0z3.isEmpty()) {
            Yoq yoq = taskViewModel.A07;
            do {
            } while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(null, null, null, null, C4034M9f.A00, AbstractC1600L6t.A0q(yoq), null, null, 1022, false)));
            return;
        }
        if (arrayListA0z2.isEmpty()) {
            iA05 = 0;
        } else {
            N7A n7a = new N7A();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(n7a);
            iA05 = 1;
        }
        Iterator it = arrayListA0z2.iterator();
        while (it.hasNext()) {
            arrayListA0z.add(new N7D((C4816Mc8) it.next(), iA05, true));
            iA05++;
        }
        if (!arrayListA0z3.isEmpty()) {
            N7C n7c = new N7C();
            n7c.A00 = iA05;
            iA05 = 7Bs.A05(n7c, arrayListA0z, iA05);
        }
        Iterator it2 = arrayListA0z3.iterator();
        while (it2.hasNext()) {
            arrayListA0z.add(new N7D((C4816Mc8) it2.next(), iA05, false));
            iA05++;
        }
        C4033M9e c4033M9e = new C4033M9e(arrayListA0z);
        Yoq yoq2 = taskViewModel.A07;
        while (!yoq2.AYl(yoq2.getValue(), C5308Mm6.A01(null, null, null, null, c4033M9e, AbstractC1600L6t.A0q(yoq2), null, null, 1022, false))) {
        }
    }

    public static final void A09(TaskViewModel taskViewModel, Function0 function0, Function0 function1) {
        1G9.A07(new FbG(function1, taskViewModel, function0, (5Bx) null, 4), taskViewModel.A00);
    }

    public final void A0A(String str) {
        Object value;
        C5308Mm6 c5308Mm6A0q;
        String str2;
        Date date;
        csz.A0n(str);
        C4816Mc8 c4816Mc8A00 = A00(this);
        if (str.equals(c4816Mc8A00.A04)) {
            return;
        }
        Yoq yoq = this.A07;
        do {
            value = yoq.getValue();
            c5308Mm6A0q = AbstractC1600L6t.A0q(yoq);
            str2 = c4816Mc8A00.A03;
            date = c4816Mc8A00.A05;
        } while (!yoq.AYl(value, C5308Mm6.A01(new C4816Mc8(c4816Mc8A00.A01, c4816Mc8A00.A02, str2, str, date, c4816Mc8A00.A00), null, null, null, null, c5308Mm6A0q, null, null, 507, true)));
    }

    public final void A0B(Date date) {
        Object value;
        C5308Mm6 c5308Mm6A0q;
        String str;
        String str2;
        C4816Mc8 c4816Mc8A00 = A00(this);
        Yoq yoq = this.A07;
        do {
            value = yoq.getValue();
            c5308Mm6A0q = AbstractC1600L6t.A0q(yoq);
            str = c4816Mc8A00.A03;
            str2 = c4816Mc8A00.A04;
        } while (!yoq.AYl(value, C5308Mm6.A01(new C4816Mc8(c4816Mc8A00.A01, c4816Mc8A00.A02, str, str2, date, c4816Mc8A00.A00), null, null, null, null, c5308Mm6A0q, null, null, 1019, false)));
    }

    public final void A0C(Function0 function0, 1X3 r16) {
        A06(this);
        C5030Mfh c5030Mfh = this.A02;
        C4816Mc8 c4816Mc8A00 = C5308Mm6.A00(this.A07);
        String strA01 = (A0D() && 001.A1W(c4816Mc8A00 != null ? c4816Mc8A00.A02 : null, MB7.ALL_CHAT_MEMBERS)) ? this.A04.A09 : this.A04.A01();
        EnumC4233MHi enumC4233MHi = EnumC4233MHi.BOTTOM_SHEET;
        csz.A0n(strA01);
        C5030Mfh.A00(EnumC4224MGz.TASKS, C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_CREATE, enumC4233MHi, EnumC4234MHj.SUBMIT, c5030Mfh, null, null, null, strA01);
        1G9.A07(new NHk(function0, this, r16, null, 3), this.A00);
    }

    public final boolean A0D() {
        C5175MiF c5175MiF = this.A04;
        if (c5175MiF.A0H) {
            return false;
        }
        return 18k.A1Y(AbstractC1600L6t.A0V(this.A01), c5175MiF.A0I ? 72340550778821140L : 72340550778755603L);
    }
}
