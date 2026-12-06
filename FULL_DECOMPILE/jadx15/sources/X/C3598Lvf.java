package X;

import android.os.Handler;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3598Lvf extends 1NX {
    public static final 60O A0A;
    public static final 5jK A0B;
    public static final 1Rt A0C;
    public static final Yh4 A0D;
    public final int A00;
    public final FbUserSession A01;
    public final MBI A02;
    public final MigColorScheme A03;
    public final ThreadThemeInfo A04;
    public final Integer A05;
    public final Long A06;
    public final String A07;
    public final Function1 A08;
    public final long A09;

    static {
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        C5728Mua c5728Mua = new C5728Mua();
        c5728Mua.A00 = accelerateDecelerateInterpolator;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0D = c5728Mua;
        A0C = 2Jv.A01(2QR.A00(2H1.A09(1Rt.A02, ANS.A07()), 4));
        A0A = 4xw.A01(new Xz7(c5728Mua, 1MO.A00(300), 1MO.A00(200))).A00(4xw.A02(new Xz7(c5728Mua, 1MO.A00(400), 1MO.A00(200)), C6608NOf.A01(77)));
        A0B = 4xw.A05(new Xz7(c5728Mua, 1MO.A00(400), 0L)).A00(4xw.A06(new Xz7(c5728Mua, 1MO.A00(400), 0L), C6608NOf.A01(78)));
    }

    @NeverInline
    public C3598Lvf(FbUserSession fbUserSession, MBI mbi, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, Integer num, Long l, String str, Function1 function1, int i, long j) {
        csz.A0i(migColorScheme);
        csz.A0m(function1);
        this.A01 = fbUserSession;
        this.A09 = j;
        this.A07 = str;
        this.A06 = l;
        this.A05 = num;
        this.A03 = migColorScheme;
        this.A04 = threadThemeInfo;
        this.A02 = mbi;
        this.A00 = i;
        this.A08 = function1;
    }

    public static final String A03(65P r4, int i) {
        return 0Ll.A00(18l.A0A(Fv3.A05(r4)), Integer.valueOf(i), (Integer) null, true, true, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:47:0x01c2  */
    public 1Jx render(2Gk r29) throws 0Up {
        int i;
        int iIntValue;
        String strA0I;
        csz.A0q(r29, 0);
        boolean z = false;
        r29.A09(-779328304, 0);
        try {
            2Vu r8 = L75.A01(r29, 19);
            r29.A09(-779328303, 0);
            Long lValueOf = Long.valueOf(this.A09);
            Handler handler = (Handler) L75.A02(r29, new Object[]{lValueOf}, 20);
            r29.A07();
            r29.A09(-779328302, 0);
            Runnable runnable = (Runnable) C1629L7w.A01(r29, r8, new Object[]{lValueOf}, 97);
            r29.A07();
            r29.A09(-779328301, 0);
            2Vw.A00(r29, new L7M(handler, r8, this, runnable, 19), new Object[]{this.A02});
            r29.A07();
            r29.A09(-779328300, 0);
            2Vw.A00(r29, new L7M(handler, r8, this, runnable, 20), new Object[]{lValueOf});
            C2498Ld9 c2498Ld9 = (C2498Ld9) Fv4.A0i(r29, r8);
            int iOrdinal = c2498Ld9.A01.ordinal();
            if (iOrdinal == 2) {
                Long l = this.A06;
                if (l != null) {
                    Integer num = this.A05;
                    if (num == null || (iIntValue = num.intValue()) <= 1) {
                        long jLongValue = l.longValue();
                        if (jLongValue == 1) {
                            strA0I = 2ZT.A0I(r29, 2132039305);
                        } else {
                            i = 2132039303;
                            if (jLongValue > 2147483647L) {
                                jLongValue = 2147483647L;
                            }
                            iIntValue = (int) jLongValue;
                            strA0I = 2ZT.A0J(r29, A03(r29, iIntValue), i);
                        }
                    } else {
                        long jLongValue2 = l.longValue();
                        if (jLongValue2 == 1) {
                            i = 2132039304;
                            strA0I = 2ZT.A0J(r29, A03(r29, iIntValue), i);
                        } else {
                            if (jLongValue2 > 2147483647L) {
                                jLongValue2 = 2147483647L;
                            }
                            strA0I = Fv5.A0y(r29, A03(r29, (int) jLongValue2), A03(r29, iIntValue), 2132039302);
                        }
                    }
                } else {
                    strA0I = this.A07;
                }
            } else if (iOrdinal == 1) {
                strA0I = this.A07;
            } else {
                if (iOrdinal != 0) {
                    throw 18k.A1A();
                }
                if (c2498Ld9.A00 % 2 == 0) {
                    strA0I = 2ZT.A0I(r29, 2132039005);
                } else {
                    strA0I = this.A07;
                }
            }
            if (((C2498Ld9) r8.getValue()).A00 > 0 && ((C2498Ld9) r8.getValue()).A01 != MBI.TITLE_BAR_CLICKED_ON) {
                z = true;
            }
            20X r3 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r16 = 2QR.A06(2QR.A07(2H1.A0V(2QL.A0Q(r3, (1S9) null, fA0d, fA0d, (Float) null), Fv6.A0u(1)), L8U.A00(r8, handler, this, runnable, 14), 0.0f, 0.0f), C6616NOn.A02(handler, runnable, 57), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r18 = 2QL.A0Q(r3, (1S9) null, (Float) null, fA0d, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            AtomicLong atomicLong = dOp.A08;
            arrayListA0z2.add(new dOp(r3, 0Rv.A00, strA0I, "AnimatedContent", new NOI(z, 5), C6608NOf.A01(18), L8U.A00(r8, handler, this, runnable, 15), L7H.A02(this, 14)));
            FbUserSession fbUserSession = this.A01;
            String strA0I2 = 2ZT.A0I(r29, 2132039005);
            MigColorScheme migColorScheme = this.A03;
            ThreadThemeInfo threadThemeInfo = this.A04;
            1Rt r5 = A0C;
            arrayListA0z2.add(new BmV(fbUserSession, r5, migColorScheme, threadThemeInfo, strA0I2, 0));
            arrayListA0z2.add(new BmV(fbUserSession, r5, migColorScheme, threadThemeInfo, this.A07, 0));
            arrayListA0z.add(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
