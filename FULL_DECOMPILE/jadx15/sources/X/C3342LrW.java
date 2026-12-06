package X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LrW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3342LrW extends 1NX {
    public FbUserSession A00;
    public MID A01;
    public EnumC4116MCl A02;
    public 1Jx A03;
    public boolean A04;

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    public static final boolean A03(Handler handler, MotionEvent motionEvent, View view, MYN myn, MY8 my8, 1PS r13, 2np r14, Runnable runnable, boolean z) {
        Runnable runnable2;
        C4698Ma6 c4698Ma6;
        0K2 r1;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Runnable runnable3 = myn.A02;
            if (runnable3 != null) {
                handler.removeCallbacks(runnable3);
            }
            myn.A02 = null;
            myn.A00 = motionEvent.getRawX();
            myn.A01 = motionEvent.getRawY();
            myn.A03 = false;
            if (C5051Mg4.A00.A00(r13)) {
                NB4 nb4 = new NB4(view, myn, runnable);
                myn.A02 = nb4;
                long longPressTimeout = ViewConfiguration.getLongPressTimeout();
                MobileConfigUnsafeContext mobileConfigUnsafeContextA0S = AbstractC1603L6w.A0S();
                if (mobileConfigUnsafeContextA0S.BA3(72339657429159438L)) {
                    longPressTimeout = Math.max(mobileConfigUnsafeContextA0S.C7V(72621132405932629L), longPressTimeout);
                }
                handler.postDelayed(nb4, longPressTimeout);
            }
        } else if (actionMasked == 1) {
            runnable2 = myn.A02;
            if (runnable2 != null) {
                handler.removeCallbacks(runnable2);
            }
            myn.A02 = null;
            myn.A03 = false;
            AbstractC1602L6v.A1D(view, false);
            if (Fv3.A0u(r14) != null) {
                c4698Ma6 = (C4698Ma6) Fv3.A0u(r14);
                if (c4698Ma6 != null) {
                    c4698Ma6.A01();
                }
                r14.A03((Object) null);
                if (my8 != null) {
                    r1 = 1Nf.A00(my8.A01).A5Z("large_content_viewer_dismiss");
                    if (r1.isSampled()) {
                        MY8.A00(r1, my8);
                    }
                }
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                runnable2 = myn.A02;
                if (runnable2 != null) {
                    handler.removeCallbacks(runnable2);
                }
                myn.A02 = null;
                myn.A03 = false;
                AbstractC1602L6v.A1D(view, false);
                if (Fv3.A0u(r14) != null) {
                    c4698Ma6 = (C4698Ma6) Fv3.A0u(r14);
                    if (c4698Ma6 != null) {
                        c4698Ma6.A01();
                    }
                    r14.A03((Object) null);
                    if (my8 != null) {
                        r1 = 1Nf.A00(my8.A01).A5Z("large_content_viewer_dismiss");
                        if (r1.isSampled()) {
                            MY8.A00(r1, my8);
                        }
                    }
                }
            }
        } else if (myn.A02 != null && !myn.A03 && ((float) Math.hypot(motionEvent.getRawX() - myn.A00, motionEvent.getRawY() - myn.A01)) > AbstractC1601L6u.A01(view.getContext())) {
            Runnable runnable4 = myn.A02;
            if (runnable4 != null) {
                handler.removeCallbacks(runnable4);
            }
            myn.A02 = null;
        }
        return z && C5051Mg4.A00.A00(r13);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r26) throws 0Up {
        csz.A0q(r26, 0);
        r26.A09(-443723849, 0);
        try {
            MY8 my8 = (MY8) C6569NMr.A02(r26, this, new Object[]{this.A02, this.A00}, 23);
            r26.A07();
            r26.A09(-443723848, 0);
            2np r12 = C6566NMo.A02(r26, 81);
            r26.A09(-443723847, 0);
            2np r1 = C6566NMo.A02(r26, 78);
            r26.A09(-443723846, 0);
            2np r13 = C6566NMo.A02(r26, 80);
            r26.A09(-443723845, 0);
            2np r11 = C6566NMo.A02(r26, 79);
            r26.A09(-443723844, 0);
            Function0 function0A11 = Fv3.A11(r26, C6571NMt.A02(r13, r1, my8, 10));
            r26.A09(-443723843, 0);
            2Gp.A00(r26, C6557NMf.A02(function0A11, 93), new Object[]{function0A11});
            r26.A07();
            r26.A09(-443723842, 0);
            Function0 function0A12 = Fv3.A11(r26, C6557NMf.A02(my8, 94));
            if (!(this.A01 instanceof LHl)) {
                throw 18k.A1A();
            }
            NBR nbr = new NBR(this, r26, r12, function0A12);
            if (this.A04) {
                2Ib r4 = 2IW.A00(r26.A0D);
                r4.A24(this.A03);
                r4.A1M(new 2LP((1PS) null, (Function0) null, new C6585NNi(0, r11, r12, r13, nbr, this, r26, my8)));
                r4.A1Q(new 2LP((1PS) null, (Function0) null, new C6585NNi(1, r11, r12, r13, nbr, this, r26, my8)));
                return r4.A23();
            }
            1Rt r2 = 20Y.A0W(20Y.A0U(1Rt.A02, new C6585NNi(2, r11, r12, r13, nbr, this, r26, my8)), new C6585NNi(3, r11, r12, r13, nbr, this, r26, my8));
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A03;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
