package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5271Mkx {
    public static 02y A00;
    public static final java.util.Map A01 = 18k.A13();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:39:0x0230  */
    /* JADX WARN: Code duplicated, block: B:41:0x023f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0256  */
    /* JADX WARN: Code duplicated, block: B:47:0x027f  */
    /* JADX WARN: Code duplicated, block: B:50:0x029f  */
    /* JADX WARN: Code duplicated, block: B:52:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x02d6  */
    public static final 4zs A00(FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, 5Hh r31) throws 0Up {
        Integer num;
        Integer num2;
        4zs r6;
        M0H m0h;
        Xfe xfe;
        AtomicBoolean atomicBooleanA1B;
        boolean zA1Y;
        Integer num3;
        long jA0J = 18k.A0J(1B2.A06(), 72622373649646840L);
        if (jA0J == 0) {
            num = 0Rv.A00;
        } else if (jA0J == 1) {
            num = 0Rv.A01;
        } else if (jA0J == 2) {
            num = 0Rv.A0C;
        } else {
            num = 0Rv.A00;
        }
        7HC r7 = (7HC) 195.A02(98383);
        0qG r23 = ANS.A0K();
        String strA0f = 18l.A0f();
        String strA0f2 = 18l.A0f();
        String strA0j = 18m.A0j(threadKey);
        C5328MmY c5328MmY = new C5328MmY(fbUserSession, strA0j, strA0f, strA0f2, threadKey.A1G());
        AtomicReference atomicReference = new AtomicReference(null);
        L7M l7mA00 = L7M.A00(r7, threadKey, atomicReference, fbUserSession, 22);
        Q9h c5794Mve = new C5794Mve(fragmentActivity, fbUserSession, threadKey, migColorScheme, r31, c5328MmY, atomicReference);
        5yS r10 = 1B2.A06();
        1Dr r3 = 1Dr.A0A;
        if (18k.A1W(r3, r10, 72340898671828327L)) {
            long jC7l = 1B2.A06().C7l(r3, 72622373648467190L);
            C5791Mvb c5791Mvb = new C5791Mvb();
            c5791Mvb.A01 = jC7l;
            c5791Mvb.A03 = c5794Mve;
            c5791Mvb.A00 = -1L;
            c5791Mvb.A02 = 19H.A00(65598);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5794Mve = c5791Mvb;
        }
        boolean zA04 = ((1hl) 195.A02(98906)).A04(fbUserSession);
        5yS r11 = 1B2.A06();
        if (zA04) {
            if (18k.A1Y(r11, 72340898677136762L) && 7HC.A03(r7).BzP(7HC.A07(r7).A00("dep_side_chat_tooltip_impression_count"), 0) < ((int) 1B2.A06().C7l(r3, 72622373653775619L))) {
                if (r23.now() - 18m.A06(7HC.A03(r7), 7HC.A07(r7).A00("dep_side_chat_tooltip_last_shown_timestamp")) >= 1B2.A06().C7l(r3, 72622373653710082L)) {
                    xfe = (Xfe) 195.A02(131303);
                    atomicBooleanA1B = 4HW.A1B(false);
                    if (zA04) {
                        c5794Mve = new C5793Mvd(xfe, c5794Mve, strA0j, atomicBooleanA1B);
                    }
                    zA1Y = 18k.A1Y(1B2.A06(), 72343600205150256L);
                    int i = 4zs.A00;
                    if (zA1Y) {
                        num3 = 0Rv.A0p;
                    } else {
                        num3 = 0Rv.A08;
                    }
                    int iA00 = C5176MiH.A01.A00(fbUserSession, MCR.Orbit7MonochromeIcon);
                    long jC7l2 = 1B2.A06().C7l(r3, 72622373654103300L);
                    C6614NOl c6614NOlA03 = C6614NOl.A03(c5794Mve, 131);
                    C1629L7w c1629L7wA03 = C1629L7w.A03(c5328MmY, 132);
                    float f = zA1Y ? 8.0f : 12.0f;
                    String string = fragmentActivity.getString(2132029293);
                    C6526NLa c6526NLa = new C6526NLa(fbUserSession, r23, r7, xfe, atomicBooleanA1B, strA0j, 0, zA04);
                    C6553NMb c6553NMb = zA04 ? new C6553NMb(atomicBooleanA1B, xfe, strA0j, 4) : null;
                    M0H m0h2 = new M0H();
                    m0h2.A04 = num3;
                    m0h2.A03 = fbUserSession;
                    m0h2.A01 = iA00;
                    m0h2.A02 = jC7l2;
                    m0h2.A05 = "";
                    m0h2.A0C = c6614NOlA03;
                    m0h2.A0B = c1629L7wA03;
                    m0h2.A06 = "thread_view_meta_ai_button";
                    m0h2.A00 = f;
                    m0h2.A07 = string;
                    m0h2.A09 = c6526NLa;
                    m0h2.A08 = c6553NMb;
                    m0h = m0h2;
                }
                m0h.A0A = l7mA00;
                r6 = m0h;
            }
            if (num != 0Rv.A00 || 7HC.A03(r7).BzP(7HC.A07(r7).A00("dep_icon_animation_impression_count"), 0) >= ((int) 1B2.A06().C7l(r3, 72622373649712377L))) {
                int i2 = 4zs.A00;
                int iA01 = C5176MiH.A01.A00(fbUserSession, MCR.Orbit7MonochromeIcon);
                String string2 = fragmentActivity.getString(2132039237);
                C6614NOl c6614NOlA04 = C6614NOl.A03(c5794Mve, 132);
                C1629L7w c1629L7wA04 = C1629L7w.A03(c5328MmY, 133);
                M0G m0g = new M0G();
                m0g.A00 = iA01;
                m0g.A01 = string2;
                m0g.A05 = c6614NOlA04;
                m0g.A04 = c1629L7wA04;
                m0g.A02 = "thread_view_meta_ai_button";
                m0g.A03 = l7mA00;
                r6 = m0g;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    num2 = 0Rv.A02;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    num2 = 0Rv.A08;
                }
                int i3 = 4zs.A00;
                int iA02 = C5176MiH.A01.A00(fbUserSession, MCR.Orbit7MonochromeIcon);
                long jC7l3 = 1B2.A06().C7l(r3, 72622373654103300L);
                C6614NOl c6614NOlA05 = C6614NOl.A03(c5794Mve, 133);
                C6571NMt c6571NMtA02 = C6571NMt.A02(fbUserSession, r7, c5328MmY, 35);
                M0H m0h3 = new M0H();
                m0h3.A04 = num2;
                m0h3.A03 = fbUserSession;
                m0h3.A01 = iA02;
                m0h3.A02 = jC7l3;
                m0h3.A05 = "";
                m0h3.A0C = c6614NOlA05;
                m0h3.A0B = c6571NMtA02;
                m0h3.A06 = "thread_view_meta_ai_button";
                m0h3.A00 = 12.0f;
                m0h3.A07 = null;
                m0h3.A09 = null;
                m0h3.A08 = null;
                m0h = m0h3;
                m0h.A0A = l7mA00;
                r6 = m0h;
            }
        } else {
            if (18k.A1Y(r11, 72340898676350327L) && 7HC.A03(r7).BzP(7HC.A07(r7).A00("dep_tooltip_impression_count"), 0) < ((int) 1B2.A06().C7l(r3, 72622373652989185L))) {
                if (r23.now() - 18m.A06(7HC.A03(r7), 7HC.A07(r7).A00("dep_tooltip_last_shown_timestamp")) >= 1B2.A06().C7l(r3, 72622373652923648L)) {
                    xfe = (Xfe) 195.A02(131303);
                    atomicBooleanA1B = 4HW.A1B(false);
                    if (zA04) {
                        c5794Mve = new C5793Mvd(xfe, c5794Mve, strA0j, atomicBooleanA1B);
                    }
                    zA1Y = 18k.A1Y(1B2.A06(), 72343600205150256L);
                    int i4 = 4zs.A00;
                    if (zA1Y) {
                        num3 = 0Rv.A0p;
                    } else {
                        num3 = 0Rv.A08;
                    }
                    int iA03 = C5176MiH.A01.A00(fbUserSession, MCR.Orbit7MonochromeIcon);
                    long jC7l4 = 1B2.A06().C7l(r3, 72622373654103300L);
                    C6614NOl c6614NOlA06 = C6614NOl.A03(c5794Mve, 131);
                    C1629L7w c1629L7wA05 = C1629L7w.A03(c5328MmY, 132);
                    if (zA1Y) {
                    }
                    String string3 = fragmentActivity.getString(2132029293);
                    C6526NLa c6526NLa2 = new C6526NLa(fbUserSession, r23, r7, xfe, atomicBooleanA1B, strA0j, 0, zA04);
                    if (zA04) {
                    }
                    M0H m0h4 = new M0H();
                    m0h4.A04 = num3;
                    m0h4.A03 = fbUserSession;
                    m0h4.A01 = iA03;
                    m0h4.A02 = jC7l4;
                    m0h4.A05 = "";
                    m0h4.A0C = c6614NOlA06;
                    m0h4.A0B = c1629L7wA05;
                    m0h4.A06 = "thread_view_meta_ai_button";
                    m0h4.A00 = f;
                    m0h4.A07 = string3;
                    m0h4.A09 = c6526NLa2;
                    m0h4.A08 = c6553NMb;
                    m0h = m0h4;
                }
                m0h.A0A = l7mA00;
                r6 = m0h;
            }
            if (num != 0Rv.A00) {
            }
            int i5 = 4zs.A00;
            int iA04 = C5176MiH.A01.A00(fbUserSession, MCR.Orbit7MonochromeIcon);
            String string4 = fragmentActivity.getString(2132039237);
            C6614NOl c6614NOlA07 = C6614NOl.A03(c5794Mve, 132);
            C1629L7w c1629L7wA06 = C1629L7w.A03(c5328MmY, 133);
            M0G m0g2 = new M0G();
            m0g2.A00 = iA04;
            m0g2.A01 = string4;
            m0g2.A05 = c6614NOlA07;
            m0g2.A04 = c1629L7wA06;
            m0g2.A02 = "thread_view_meta_ai_button";
            m0g2.A03 = l7mA00;
            r6 = m0g2;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r6;
    }

    public static final List A01(long j) {
        02y r0;
        02y r1 = A00;
        if (r1 == null || 001.A04(r1.first) != j || (r0 = A00) == null) {
            return null;
        }
        return (List) r0.second;
    }
}
