package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.resources.compat.RedexResourcesCompat;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mi9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5170Mi9 {
    public int A00;
    public int A01;
    public Activity A02;
    public DialogInterface.OnShowListener A03;
    public View A04;
    public CallerContext A05;
    public Yai A06;
    public 7pk A07;
    public Yak A08;
    public Yak A09;
    public EnumC4123MCs A0A;
    public MJW A0B;
    public MWJ A0C;
    public LGN A0D;
    public MXQ A0E;
    public 1Jx A0F;
    public 1Jx A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public final int A0N;
    public final 1PS A0O;
    public final 4MF A0P;

    public C5170Mi9(4MF r4, 1PS r5) {
        this.A0O = r5;
        this.A0P = r4;
        int iA01 = AbstractC4861Mcs.A01(69D.A0E, r5);
        this.A0N = iA01;
        this.A0A = EnumC4123MCs.A03;
        C5586MsI c5586MsI = new C5586MsI();
        c5586MsI.A00 = iA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c5586MsI;
    }

    public static final int A00(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            return 0;
        }
        int height = window.getDecorView().getHeight();
        int identifier = RedexResourcesCompat.getIdentifier(activity.getResources(), 18j.A00(217), "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int identifier2 = RedexResourcesCompat.getIdentifier(activity.getResources(), "navigation_bar_height", "dimen", "android");
        return (height - dimensionPixelSize) - (identifier2 > 0 ? activity.getResources().getDimensionPixelSize(identifier2) : 0);
    }

    public C5170Mi9 A01(Activity activity) {
        if (activity == null) {
            throw 001.A0O("Activity needed to attach to bottom sheet dialog");
        }
        this.A02 = activity;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final C5125MhP A02(CallerContext callerContext) {
        boolean z;
        this.A05 = callerContext;
        Activity activity = this.A02;
        if (activity == null) {
            throw 001.A0P();
        }
        C4345MLq c4345MLq = new C4345MLq();
        1PS r6 = this.A0O;
        1js r5 = this.A0A.usageColor;
        4sq r0 = 4sq.A01(r6);
        if (r0 != null) {
            z = r0.A00 != 4MG.A04;
        }
        if (r5 == 1js.A0K && !z && !18m.A1a(1f7.A00)) {
            1f7.A00();
        }
        c4345MLq.A0I = r6;
        c4345MLq.A0F = 4MF.A01(r6);
        c4345MLq.A04 = this.A05;
        c4345MLq.A0D = this.A0D;
        c4345MLq.A0G = this.A0F;
        c4345MLq.A03 = this.A04;
        c4345MLq.A0C = this.A0C;
        c4345MLq.A0H = this.A0G;
        c4345MLq.A0B = this.A0B;
        c4345MLq.A01 = this.A01;
        c4345MLq.A08 = this.A08;
        c4345MLq.A09 = this.A09;
        c4345MLq.A0K = this.A0I;
        c4345MLq.A0L = this.A0J;
        c4345MLq.A00 = this.A00;
        c4345MLq.A05 = this.A06;
        c4345MLq.A06 = this.A07;
        c4345MLq.A02 = this.A03;
        c4345MLq.A07 = new LG5(c4345MLq, this);
        c4345MLq.A0J = this.A0H;
        c4345MLq.A0M = this.A0K;
        c4345MLq.A0N = this.A0L;
        c4345MLq.A0A = this.A0A;
        c4345MLq.A0P = true;
        c4345MLq.A0O = this.A0M;
        c4345MLq.A0E = this.A0E;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5125MhP c5125MhP = new C5125MhP();
        c5125MhP.A00 = activity;
        c5125MhP.A03 = c4345MLq;
        c5125MhP.A02 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5125MhP;
    }

    public final void A03(int i) {
        Activity activity = this.A02;
        if (activity == null) {
            throw 001.A0P();
        }
        int iA00 = AbstractC4456MQh.A00(activity, i);
        Activity activity2 = this.A02;
        if (activity2 == null) {
            throw 001.A0P();
        }
        int iA01 = A00(activity2);
        int i2 = this.A0N;
        int i3 = iA01 - i2;
        if (iA00 <= 0 || iA00 > i3) {
            return;
        }
        C5587MsJ c5587MsJ = new C5587MsJ();
        c5587MsJ.A00 = iA00;
        c5587MsJ.A01 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c5587MsJ;
        C5586MsI c5586MsI = new C5586MsI();
        c5586MsI.A00 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c5586MsI;
    }
}
