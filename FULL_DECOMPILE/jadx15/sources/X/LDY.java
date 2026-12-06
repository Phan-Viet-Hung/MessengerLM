package X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rp.platform.metaai.rsys.voicestate.GenAIViewModels;
import com.facebook.rp.platform.metaai.rsys.voicestate.LLMResponse;
import com.facebook.rp.platform.metaai.rsys.voicestate.MemoryNotificationsData;
import com.facebook.rp.platform.metaai.rsys.voicestate.MemoryNotificationsViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.VoiceNotification;
import com.facebook.rsys.metaaivoicestate.gen.StandardizedResponseItem;
import com.meta.metaai.components.voice.viewmodel.LinkAwareSupportToastScheduler;
import com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$4;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDY extends ViewModel {
    public static final long A0w = 1MO.A06(1MK.A08, 1);
    public Context A00;
    public 19I A01;
    public 1ww A02;
    public NTG A03;
    public C2493Ld1 A04;
    public LLMResponse A05;
    public VoiceNotification A06;
    public InterfaceC6707NSb A07;
    public MKW A08;
    public N1L A09;
    public LinkAwareSupportToastScheduler A0A;
    public C4708MaK A0B;
    public MetaAiCustomizationRepository A0C;
    public InterfaceC6738NTg A0D;
    public MetaAILoggingParams A0E;
    public JNl A0F;
    public MYL A0G;
    public C4679MZf A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public AtomicReference A0L;
    public 4sK A0M;
    public Function0 A0N;
    public Function0 A0O;
    public Function0 A0P;
    public Function0 A0Q;
    public Function0 A0R;
    public Function0 A0S;
    public Function0 A0T;
    public fum A0U;
    public Function3 A0V;
    public 5Jf A0W;
    public 5Jf A0X;
    public 5Jf A0Y;
    public Scg A0Z;
    public Fuj A0a;
    public Yoq A0b;
    public Yoq A0c;
    public Fuk A0d;
    public Fuk A0e;
    public C4855Mcm A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public volatile boolean A0u;
    public volatile boolean A0v;

    public static final SpannableString A00(LifecycleOwner lifecycleOwner, LDY ldy, Function1 function1, long j, boolean z) {
        Context context = ldy.A00;
        0BZ r1 = Fv7.A0J(context);
        r1.A02(context.getString(2132021689));
        r1.A02(" ");
        r1.A04(new LB2(lifecycleOwner, ldy, null, function1, j, z), 33);
        return Fv8.A08(r1, context.getString(2132021435));
    }

    public static final MOC A01(LLMResponse lLMResponse, String str) {
        GenAIViewModels genAIViewModels;
        MemoryNotificationsViewModel memoryNotificationsViewModel;
        MemoryNotificationsData[] memoryNotificationsDataArr;
        if (lLMResponse == null || (genAIViewModels = lLMResponse.genAIViewModels) == null || (memoryNotificationsViewModel = genAIViewModels.memoryNotificationsViewModel) == null || (memoryNotificationsDataArr = memoryNotificationsViewModel.memoryNotificationsData) == null) {
            return null;
        }
        for (MemoryNotificationsData memoryNotificationsData : memoryNotificationsDataArr) {
            if (csz.areEqual(memoryNotificationsData.identifier, str)) {
                String str2 = memoryNotificationsData.adminText;
                String str3 = memoryNotificationsData.ctaText;
                String str4 = memoryNotificationsData.ctaUrl;
                MOC moc = new MOC();
                moc.A00 = str2;
                moc.A01 = str3;
                moc.A02 = str4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return moc;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x021f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0225  */
    public static final void A02(LifecycleOwner lifecycleOwner, 7HZ r72, C2493Ld1 c2493Ld1, LDY ldy, Boolean bool, Boolean bool2, Long l, String str, String str2, String str3, Function1 function1, long j, boolean z, boolean z2, boolean z3) {
        Object value;
        C5338Mmi c5338Mmi;
        C3910M4a c3910M4a;
        String string;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String str4;
        boolean z4;
        csz.A0q(lifecycleOwner, 1);
        csz.A0g(function1);
        5Jf r0 = ldy.A0Y;
        if (r0 != null && r0.Dta()) {
            4de.A00.A03("MetaAiVoiceSessionViewModel", "Voice session is already active", (Throwable) null);
            return;
        }
        ldy.A0G.A02 = false;
        C2493Ld1 c2493Ld2 = null;
        csz.A0q(ldy.A07, 0);
        Yoq yoq = ldy.A0c;
        do {
            value = yoq.getValue();
            c5338Mmi = (C5338Mmi) value;
            c3910M4a = C3910M4a.A00;
            string = ldy.A00.getString(2132029955);
            if (z2) {
                zBooleanValue = c5338Mmi.A0Y;
            } else {
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (bool2 != null) {
                    zBooleanValue2 = bool2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                str4 = null;
            }
            if (z2) {
                zBooleanValue2 = c5338Mmi.A0U;
            } else if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            str4 = null;
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, c3910M4a, null, null, c5338Mmi, null, null, null, string, null, null, null, null, null, null, null, null, null, null, 0, -18113, 2047, false, zBooleanValue, zBooleanValue2, false, false, false, false, false, false, false)));
        ldy.A0u = AbstractC1600L6t.A0f(yoq).A0Y;
        if (c2493Ld1 != null) {
            z4 = c2493Ld1.A01 == 28;
        }
        ldy.A0v = z4;
        if (c2493Ld1 != null) {
            String strA00 = c2493Ld1.A08;
            if (strA00 != null) {
                if (ldy.A0t) {
                    strA00 = Nc0.A00(75);
                }
                str4 = strA00;
            }
            Boolean bool3 = c2493Ld1.A04;
            if (bool3 == null) {
                bool3 = null;
            } else if (ldy.A0t) {
                bool3 = false;
            }
            String str5 = c2493Ld1.A0A;
            if (str5 == null || ldy.A0t) {
                str5 = null;
            }
            String str6 = c2493Ld1.A0B;
            if (str6 == null || ldy.A0t) {
                str6 = null;
            }
            String str7 = c2493Ld1.A0R;
            String str8 = c2493Ld1.A0S;
            String str9 = c2493Ld1.A0D;
            String str10 = c2493Ld1.A0T;
            String str11 = c2493Ld1.A0N;
            String str12 = c2493Ld1.A0M;
            String str13 = c2493Ld1.A0J;
            String str14 = c2493Ld1.A0H;
            int i = c2493Ld1.A01;
            String str15 = c2493Ld1.A0X;
            7HZ r10 = c2493Ld1.A02;
            boolean z5 = c2493Ld1.A0a;
            boolean z6 = c2493Ld1.A0d;
            boolean z7 = c2493Ld1.A0c;
            boolean z8 = c2493Ld1.A0i;
            String str16 = c2493Ld1.A0O;
            String str17 = c2493Ld1.A0V;
            String str18 = c2493Ld1.A0W;
            boolean z9 = c2493Ld1.A0Z;
            String str19 = c2493Ld1.A0L;
            String str20 = c2493Ld1.A09;
            String str21 = c2493Ld1.A0K;
            String str22 = c2493Ld1.A0Q;
            boolean z10 = c2493Ld1.A0j;
            Boolean bool4 = c2493Ld1.A06;
            Boolean bool5 = c2493Ld1.A03;
            Boolean bool6 = c2493Ld1.A05;
            String str23 = c2493Ld1.A0F;
            String str24 = c2493Ld1.A0G;
            String str25 = c2493Ld1.A07;
            String str26 = c2493Ld1.A0U;
            boolean z11 = c2493Ld1.A0b;
            String str27 = c2493Ld1.A0P;
            String str28 = c2493Ld1.A0I;
            boolean z12 = c2493Ld1.A0k;
            boolean z13 = c2493Ld1.A0g;
            boolean z14 = c2493Ld1.A0h;
            int i2 = c2493Ld1.A00;
            boolean z15 = c2493Ld1.A0e;
            boolean z16 = c2493Ld1.A0f;
            String str29 = c2493Ld1.A0Y;
            String str30 = c2493Ld1.A0C;
            String str31 = c2493Ld1.A0E;
            AbstractC1602L6v.A1N(str7, 0, r10);
            c2493Ld2 = new C2493Ld1(r10, bool3, bool4, bool5, bool6, str7, str8, str9, str10, str11, str4, str12, str5, str6, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, i, i2, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16);
        }
        NTG ntg = ldy.A03;
        C4708MaK c4708MaK = ldy.A0B;
        C5233MkC c5233MkC = ((MessengerMetaAiRealTimeSessionController) ntg).A0A;
        if (c5233MkC != null) {
            c5233MkC.A0C = 18k.A10(c4708MaK);
        }
        ldy.A0Y = 1G9.A04(ldy.A0M, new MetaAiVoiceSessionViewModel$startVoiceSession$4(lifecycleOwner, r72, c2493Ld2, ldy, l, str2, str, str3, null, null, null, null, null, null, null, function1, j, false, z3, z, false, false, false, false), ViewModelKt.getViewModelScope(ldy));
        ldy.A0t = true;
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x013f  */
    public static final void A03(AbstractC4520MSx abstractC4520MSx, LDY ldy, String str, String str2, List list) {
        Object next;
        String str3;
        N1L n1l = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                StandardizedResponseItem standardizedResponseItem = (StandardizedResponseItem) next;
                if (standardizedResponseItem.type == 1) {
                    String str4 = standardizedResponseItem.payload;
                    csz.A0Z(str4);
                    if (str4.length() > 0) {
                        break;
                    }
                }
            }
            StandardizedResponseItem standardizedResponseItem2 = (StandardizedResponseItem) next;
            if (standardizedResponseItem2 == null || (str3 = standardizedResponseItem2.payload) == null || str3.equals(ldy.A0K)) {
                if (str != null) {
                    return;
                }
                if (csz.areEqual(abstractC4520MSx, M4Z.A00) && !csz.areEqual(abstractC4520MSx, C3911M4b.A00)) {
                    return;
                }
                ldy.A0K = null;
                ldy.A0f = null;
            } else {
                ldy.A0K = str3;
                0UG r3 = 0Uz.A01(C1618L7l.A04(ldy, 96));
                C2493Ld1 c2493Ld1 = ldy.A04;
                if ((c2493Ld1 == null || !18m.A1V(c2493Ld1.A03, true)) && !001.A1V(r3.getValue())) {
                    ldy.A0f = null;
                } else {
                    C4855Mcm c4855Mcm = (C4855Mcm) ldy.A0U.invoke(str3, ldy.A07);
                    ldy.A0f = c4855Mcm;
                    if (c4855Mcm != null && 001.A1V(r3.getValue())) {
                        List list2 = c4855Mcm.A06;
                        ArrayList arrayListA0z = 001.A0z();
                        for (Object obj : list2) {
                            InterfaceC6732NTa interfaceC6732NTa = ((C5307Mm5) obj).A00;
                            if (!(interfaceC6732NTa instanceof C6188N5s) && !(interfaceC6732NTa instanceof N6E) && !(interfaceC6732NTa instanceof N6H)) {
                                if (interfaceC6732NTa instanceof C6193N5x) {
                                    List list3 = ((C6193N5x) interfaceC6732NTa).A01;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it2 = list3.iterator();
                                        while (it2.hasNext()) {
                                            if (C5307Mm5.A00(it2) instanceof N6H) {
                                            }
                                        }
                                    }
                                }
                            }
                            arrayListA0z.add(obj);
                        }
                        Iterator it3 = arrayListA0z.iterator();
                        if (it3.hasNext()) {
                            Object next2 = it3.next();
                            if (it3.hasNext()) {
                                int iA00 = C5200Mjc.A00((C5307Mm5) next2);
                                do {
                                    Object next3 = it3.next();
                                    int iA01 = C5200Mjc.A00((C5307Mm5) next3);
                                    if (iA00 > iA01) {
                                        next2 = next3;
                                        iA00 = iA01;
                                    }
                                } while (it3.hasNext());
                            }
                            if (next2 != null) {
                                C4855Mcm c4855Mcm2 = new C4855Mcm(c4855Mcm.A00, c4855Mcm.A02, c4855Mcm.A01, Collections.singletonList(next2), null, c4855Mcm.A04, c4855Mcm.A07);
                                boolean z = false;
                                List list4 = c4855Mcm2.A06;
                                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                    Iterator it4 = list4.iterator();
                                    while (it4.hasNext()) {
                                        InterfaceC6732NTa interfaceC6732NTaA00 = C5307Mm5.A00(it4);
                                        if ((interfaceC6732NTaA00 instanceof C6193N5x) || (interfaceC6732NTaA00 instanceof N6H)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                                n1l = new N1L();
                                n1l.A00 = c4855Mcm2;
                                n1l.A01 = z;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (str != null) {
                return;
            }
            if (csz.areEqual(abstractC4520MSx, M4Z.A00)) {
            }
            ldy.A0K = null;
            ldy.A0f = null;
        }
        ldy.A09 = n1l;
    }

    public static final void A04(LDY ldy) {
        A05(ldy);
        5Jf r0 = ldy.A0Y;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        ldy.A0Y = null;
        5Jf r1 = (5Jf) ldy.A0L.getAndSet(null);
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        1ww r4 = ldy.A02;
        ldy.A02 = null;
        if (r4 != null) {
            ldy.A0W = ldy.A0k ? 1G9.A05(new C6445NHa(r4, ldy, null, null, 7), 4KQ.A00) : null;
        }
    }

    public static final void A05(LDY ldy) {
        Object value;
        5Jf r0 = ldy.A0X;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        ldy.A0X = null;
        ldy.A05 = null;
        ldy.A06 = null;
        ldy.A0h = false;
        ldy.A0J = null;
        ldy.A0K = null;
        ldy.A0f = null;
        ldy.A09 = null;
        Yoq yoq = ldy.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, new C3914M4e(null, false, false, false, false), null, null, (C5338Mmi) value, null, null, null, null, 0Rv.A01, null, null, null, null, null, null, null, QJa.A00, null, 0, -1458608, 110, false, false, false, false, false, false, false, false, false, false)));
        ldy.A0G.A02 = false;
    }

    public static final void A06(LDY ldy, String str) {
        Object value;
        ldy.A0G.A02 = true;
        ldy.A0S.invoke();
        Yoq yoq = ldy.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, str, null, null, null, null, 0, -289, 2047, false, false, false, false, false, false, false, false, false, false)));
    }

    public static final void A07(LDY ldy, boolean z) {
        Object value;
        if (z) {
            Yoq yoq = ldy.A0c;
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, C3910M4a.A00, null, null, (C5338Mmi) value, null, null, null, ldy.A00.getString(2132029955), null, null, null, null, null, null, null, null, null, null, 0, -193, 2047, false, false, false, false, false, false, false, false, false, false)));
        }
    }

    public static final void A08(LDY ldy, boolean z) {
        1ww r0;
        Fuk fuk;
        1ww r1 = ldy.A02;
        if (r1 != null) {
            r1.Ff6(z);
        }
        if (!z || (r0 = ldy.A02) == null || (fuk = ((C4342MLn) ((MetaAiRsysSdkRealTimeSession) r0).A0U.getValue()).A07) == null || 18n.A1X(fuk)) {
            return;
        }
        NIE.A06(ldy, null, 1vc.A00, AbstractC1600L6t.A15(ldy), 24);
    }

    public final void A09() {
        Object value;
        M4Y m4y;
        Context context;
        0BZ r2;
        C4679MZf c4679MZf = this.A0H;
        if (c4679MZf != null) {
            c4679MZf.A00((short) 3);
        }
        Yoq yoq = this.A0c;
        do {
            value = yoq.getValue();
            Integer num = 0Rv.A01;
            m4y = new M4Y();
            m4y.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            context = this.A00;
            r2 = Fv7.A0J(context);
            r2.A02(context.getString(2132033133));
            r2.A02(" ");
            r2.A04(new C1706LAw(this, 3), 33);
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, m4y, null, null, (C5338Mmi) value, null, null, null, Fv8.A08(r2, context.getString(2132033134)), null, null, null, null, null, null, null, null, null, null, 0, -193, 2047, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0A() {
        Object value;
        Yoq yoq = this.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -134217729, 2047, false, false, false, false, false, false, true, false, false, false)));
    }

    public final void A0B(6VF r10) {
        Object value;
        csz.A0q(r10, 0);
        Yoq yoq = this.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, r10, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -4194305, 2047, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0C(String str) {
        C5233MkC c5233MkC = ((MessengerMetaAiRealTimeSessionController) this.A03).A0A;
        if (c5233MkC != null) {
            c5233MkC.A0B = str;
            C5233MkC.A02(c5233MkC, true);
            String str2 = "UNREAD_SUMMARY".equals(c5233MkC.A06.A05) ? "EXTRA_LAUNCH_META_AI_SUMMARY_NUX_FOR_VOICE" : "EXTRA_LAUNCH_META_AI_PSI_NUX_FOR_VOICE";
            Application applicationA00 = 0ZN.A00();
            Intent intent = new Intent(0ZN.A00(), (Class<?>) MainActivity.class);
            intent.putExtra(str2, true);
            0e7.A09(applicationA00, intent);
        }
    }

    public final void A0D(boolean z) {
        if (z) {
            synchronized (this) {
            }
        }
        boolean z2 = AbstractC1600L6t.A0f(this.A0c).A0Y;
        1ww r0 = this.A02;
        if (r0 != null) {
            r0.FkM(z);
        }
        if (z) {
            if (!this.A0v || !z2) {
                if (!this.A0u || !z2) {
                    return;
                } else {
                    this.A0u = false;
                }
            }
            1ww r2 = this.A02;
            if (r2 != null) {
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) r2;
                NIE.A07(metaAiRsysSdkRealTimeSession, metaAiRsysSdkRealTimeSession.A0b, 0);
            }
        }
    }

    public void onCleared() {
        if (this.A0n) {
            A04(this);
        }
    }
}
