package X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter;
import com.facebook.systrace.Systrace;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWH implements InterfaceC0710KoN {
    public int A00;
    public Jzf A01;

    /* JADX WARN: Code duplicated, block: B:65:0x0137 A[Catch: all -> 0x017f, TRY_LEAVE, TryCatch #6 {all -> 0x017f, blocks: (B:4:0x003c, B:6:0x0040, B:46:0x0104, B:62:0x012a, B:59:0x011e, B:76:0x0177, B:77:0x017a, B:78:0x017e, B:63:0x0131, B:65:0x0137, B:67:0x014d, B:73:0x016c, B:66:0x0140, B:71:0x016a, B:7:0x0051, B:9:0x0055, B:11:0x005b, B:13:0x0061, B:14:0x006b, B:47:0x0106, B:49:0x010d, B:48:0x010b, B:15:0x006f, B:17:0x0073, B:19:0x0079, B:33:0x00b9, B:35:0x00cb, B:37:0x00d1, B:39:0x00db, B:41:0x00ed, B:42:0x00f1, B:45:0x00fa, B:20:0x007e, B:22:0x0084, B:25:0x0089, B:31:0x00b1, B:28:0x008f, B:30:0x00ae, B:53:0x0113, B:54:0x0116, B:56:0x0118, B:57:0x011c), top: B:92:0x003c, inners: #4, #5 }] */
    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        long j;
        int i;
        int i2;
        int i3;
        boolean zBooleanValue;
        Boolean boolE1y;
        Context context;
        ThreadSettingsMessageRequestInfoSectionFooter threadSettingsMessageRequestInfoSectionFooter;
        Object obj3;
        Boolean boolA01;
        Iqh iqh = (Iqh) obj;
        csz.A0q(iqh, 0);
        Jzf jzf = this.A01;
        Jg0 jg0 = (Jg0) 1c4.A00(18j.A00(1939), "SectionFooters", new Object[]{jzf.A03, jzf.A00, jzf.A0C.A01, iqh.A00});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i4 = this.A00;
        JSd jSd = jg0.A00;
        AtomicInteger atomicIntegerA18 = 18k.A18();
        1cF r3 = jSd.A06;
        r3.A05("messaging.threadsettings.sectionfooter.SectionFooterInterfaceSpec", "getSectionFooter");
        if (i4 == 1) {
            try {
                if (jSd.A08 == null) {
                    try {
                        atomicIntegerA18.getAndIncrement();
                        1cF r1 = jSd.A06;
                        r1.A02("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter");
                        try {
                            1cE r0 = jSd.A05;
                            if (r0 == null || (boolA01 = r0.A01("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter")) == null) {
                                4pe r2 = jSd.A02;
                                if ((r2 == null || (boolE1y = r2.E1y("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadsettings.ThreadSettingsKillSwitch")) == null) && ((i3 = JJm.A00) != (i2 = 1c4.A00) || (boolE1y = JJm.A01) == null)) {
                                    if (JJm.A01 == null || i3 != i2) {
                                        atomicIntegerA18.getAndIncrement();
                                        r1.A03("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.ThreadSettingsKillSwitch");
                                        try {
                                            try {
                                                190.A03(99602);
                                                JJm.A01 = Boolean.valueOf(PFG.A00(4HX.A0F()));
                                                JJm.A00 = i2;
                                                r1.A01();
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } catch (Throwable th) {
                                            r1.A01();
                                            throw th;
                                        }
                                    }
                                    zBooleanValue = JJm.A01.booleanValue();
                                } else {
                                    zBooleanValue = boolE1y.booleanValue();
                                }
                                if (zBooleanValue) {
                                    context = jSd.A00;
                                    ThreadSummary threadSummary = jSd.A04;
                                    csz.A0q(jSd.A01, 2);
                                    190.A03(99299);
                                    if (threadSummary != null && Bhj.A01(threadSummary)) {
                                        ThreadParticipant threadParticipantA02 = 2jG.A02(threadSummary);
                                        if (Bhj.A00()) {
                                            if (QJb.A1f(Arrays.asList(2TO.A01, 2TO.A03, 2TO.A04, 2TO.A02), threadParticipantA02 != null ? threadParticipantA02.A01() : null)) {
                                                csz.A0q(context, 0);
                                                threadSettingsMessageRequestInfoSectionFooter = new ThreadSettingsMessageRequestInfoSectionFooter();
                                                threadSettingsMessageRequestInfoSectionFooter.A00 = context;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                jSd.A07 = threadSettingsMessageRequestInfoSectionFooter;
                                                obj3 = 1c4.A02;
                                            }
                                        }
                                    }
                                }
                                obj3 = 1c4.A03;
                            } else if (boolA01.booleanValue()) {
                                context = jSd.A00;
                                csz.A0q(context, 0);
                                threadSettingsMessageRequestInfoSectionFooter = new ThreadSettingsMessageRequestInfoSectionFooter();
                                threadSettingsMessageRequestInfoSectionFooter.A00 = context;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                jSd.A07 = threadSettingsMessageRequestInfoSectionFooter;
                                obj3 = 1c4.A02;
                            } else {
                                obj3 = 1c4.A03;
                            }
                            jSd.A08 = obj3;
                            18n.A0g();
                            0sS.A0U(2);
                            if (jSd.A08 != 1c4.A03) {
                                atomicIntegerA18.getAndIncrement();
                                r3.A04("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter", "getSectionFooter");
                                try {
                                    try {
                                        String string = jSd.A07.A00.getString(2132039531);
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        18n.A0h();
                                        0sS.A0U(2);
                                        r3.A00();
                                        IsK isK = new IsK();
                                        isK.A00 = string;
                                        isK.A01 = 0SF.A0b("Footer_", string);
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        return isK;
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = 4;
                                    if (Systrace.A0F(4L)) {
                                        i = 820237276;
                                        09g.A01(j, i);
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            jSd.A08 = 1c4.A03;
                            throw e3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = 4;
                        if (Systrace.A0F(4L)) {
                            i = -1763805368;
                            09g.A01(j, i);
                        }
                        0sS.A0U(2);
                        throw th;
                    }
                } else if (jSd.A08 != 1c4.A03) {
                    atomicIntegerA18.getAndIncrement();
                    r3.A04("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter", "getSectionFooter");
                    String string2 = jSd.A07.A00.getString(2132039531);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    18n.A0h();
                    0sS.A0U(2);
                    r3.A00();
                    IsK isK2 = new IsK();
                    isK2.A00 = string2;
                    isK2.A01 = 0SF.A0b("Footer_", string2);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return isK2;
                }
                0sS.A0U(2);
                throw th;
            } catch (Throwable th4) {
                r3.A00();
                throw th4;
            }
        }
        r3.A00();
        return null;
    }
}
