package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.plugins.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton;
import com.facebook.messaging.rtc.plugins.threadsettings.voip.titlebar.RtcVoipTitleBarButton;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWM implements InterfaceC0710KoN {
    public final 19I A00;
    public final InterfaceC0808Kpy A01;
    public final Jzf A02;

    public KWM(InterfaceC0808Kpy interfaceC0808Kpy, Jzf jzf) {
        this.A02 = jzf;
        this.A01 = interfaceC0808Kpy;
        this.A00 = 1DJ.A01(jzf.A03, 115096);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        JPE jpe;
        long j;
        Iqh iqh = (Iqh) obj;
        csz.A0q(iqh, 0);
        JuU juU = (JuU) 19I.A0F(this.A00);
        Jzf jzf = this.A02;
        ThreadKey threadKey = jzf.A0C.A01;
        csz.A0q(threadKey, 0);
        if (!(JuU.A00(threadKey, juU) ? HqD.A1X(juU.A00, 72341736190256565L) : false)) {
            return QJa.A00;
        }
        Jg2 jg2 = (Jg2) 1c4.A00(18j.A00(1942), "All", new Object[]{jzf.A00, jzf.A03, threadKey, iqh.A00, iqh.A04, this.A01, iqh.A07});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Jzg jzg = jg2.A00;
        String[] strArr = jzg.A0D;
        if (strArr == null) {
            int i = jzg.A00;
            int i2 = i;
            if (i == -1) {
                ?? A01 = Jzg.A01(jzg);
                int i3 = A01;
                if (Jzg.A00(jzg)) {
                    i3 = A01 + 1;
                }
                jzg.A00 = i3;
                i2 = i3;
            }
            strArr = new String[i2];
            char c = 0;
            if (Jzg.A01(jzg)) {
                strArr[0] = "rtc_voip";
                c = 1;
            }
            if (Jzg.A00(jzg)) {
                strArr[c] = "rtc_video";
            }
            jzg.A0D = strArr;
        }
        ArrayList arrayListA0z = 001.A0z();
        for (String str : strArr) {
            AtomicInteger atomicIntegerA18 = 18k.A18();
            1cF r6 = jzg.A07;
            r6.A05("messaging.threadsettings.titlebar.TitleBarItemInterfaceSpec", "getTitleBarButtonItem");
            try {
                if (str.equals("rtc_voip") && Jzg.A01(jzg)) {
                    atomicIntegerA18.getAndIncrement();
                    r6.A04("messaging.rtc.threadsettings.voip.titlebar.RtcVoipTitleBarButton", "getTitleBarButtonItem");
                    try {
                        try {
                            RtcVoipTitleBarButton rtcVoipTitleBarButton = jzg.A09;
                            String string = rtcVoipTitleBarButton.A00.getString(2132039478);
                            1i4 r1 = 1i4.A5A;
                            KAu kAuA00 = KAu.A00(rtcVoipTitleBarButton, 41);
                            jpe = new JPE();
                            jpe.A02 = string;
                            jpe.A01 = r1;
                            jpe.A00 = kAuA00;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j = 4;
                            if (Systrace.A0F(4L)) {
                                09g.A01(j, 820237276);
                            }
                            0sS.A0U(2);
                            r6.A00();
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        18n.A0h();
                        0sS.A0U(2);
                        throw th;
                    }
                } else if (str.equals("rtc_video") && Jzg.A00(jzg)) {
                    atomicIntegerA18.getAndIncrement();
                    r6.A04("messaging.rtc.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton", "getTitleBarButtonItem");
                    RtcVideoTitleBarButton rtcVideoTitleBarButton = jzg.A08;
                    String string2 = rtcVideoTitleBarButton.A00.getString(2132039485);
                    1i4 r2 = 1i4.A1V;
                    KAu kAuA01 = KAu.A00(rtcVideoTitleBarButton, 40);
                    jpe = new JPE();
                    jpe.A02 = string2;
                    jpe.A01 = r2;
                    jpe.A00 = kAuA01;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    j = 4;
                    if (Systrace.A0F(4L)) {
                        09g.A01(j, 820237276);
                    }
                    0sS.A0U(2);
                    r6.A00();
                } else {
                    r6.A00();
                    jpe = null;
                }
                if (jpe != null) {
                    arrayListA0z.add(jpe);
                }
            } catch (Throwable th2) {
                r6.A00();
                throw th2;
            }
        }
        return arrayListA0z;
    }
}
