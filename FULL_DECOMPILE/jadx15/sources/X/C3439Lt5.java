package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3439Lt5 extends 1NX {
    public float A00;
    public Uri A01;
    public Uri A02;
    public Uri A03;
    public FbUserSession A04;
    public 1Rt A05;
    public C4971Mef A06;
    public Function1 A07;
    public Function1 A08;
    public Fuk A09;

    private final 2IP A03(Uri uri, Function1 function1, Function1 function2) {
        String strA0N = 002.A0N("clip:", uri);
        1Rt r6 = 20Y.A0f(2Jv.A01(Fv3.A0V(MW3.A01)), false);
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A04;
        float f = this.A00;
        Fuk fuk = this.A09;
        4HW.A1H(0, fbUserSession, fuk, function1);
        csz.A0i(function2);
        Lifecycle lifecycle = ProcessLifecycleOwner.newInstance.getLifecycle();
        csz.A0j(lifecycle);
        ThE thE = new ThE();
        thE.A03 = fbUserSession;
        thE.A01 = uri;
        thE.A00 = f;
        thE.A06 = fuk;
        thE.A04 = function1;
        thE.A05 = function2;
        thE.A02 = lifecycle;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2IP r0 = ANS.A0Q(r6, thE, arrayListA0z, false);
        AjZ.A00(r0, strA0N);
        return r0;
    }

    public 1Jx render(2Gk r27) {
        Uri uri;
        csz.A0q(r27, 0);
        long jA03 = Fv3.A03(this.A00);
        int iFzs = r27.Fzs(jA03);
        r27.A09(1758970051, 0);
        try {
            2Qp r12 = (2Qp) NMB.A00(r27, new Object[]{Integer.valueOf(iFzs)}, iFzs, 9);
            r27.A07();
            r27.A09(1758970052, 0);
            Sl8 sl8 = (LIA) C1629L7w.A01(r27, this, new Object[]{this.A07, null}, 115);
            r27.A07();
            r27.A09(1758970053, 0);
            2Vu r6 = L75.A01(r27, 25);
            Uri uri2 = (Uri) r6.getValue();
            if (uri2 == null || (uri = this.A02) == null || uri2.equals(uri)) {
                uri2 = null;
            }
            r27.A09(1758970054, 0);
            Function1 function1A0r = Fv4.A0r(r27, new C6616NOn(r6, this, 62));
            r27.A09(1758970055, 0);
            Function1 function1A0r2 = Fv4.A0r(r27, new C6616NOn(r6, this, 61));
            r27.A09(1758970056, 0);
            Uri uri3 = this.A02;
            2Vw.A00(r27, C6571NMt.A02(r6, uri2, this, 33), new Object[]{uri3, uri2});
            20X r7 = Fv3.A0R(r27);
            1Rt r16 = Fv3.A0V(Fv4.A0S(r7, jA03).A00(this.A05));
            1Rz r5 = Fv3.A0a();
            1PS r15 = r27.A0D;
            8f2 r2 = 8f0.A05(r15);
            Fv4.A0y(this.A01, r2, (java.util.Map) null);
            r2.A26(r12);
            r2.A25(sl8);
            CallerContext callerContext = MW3.A00;
            r2.A28(callerContext);
            2Ii.A00(r2, Fv4.A0S(r7, jA03));
            r2.A0B();
            r5.A00(r2.A00);
            if (uri3 != null) {
                Uri uri4 = this.A03;
                if (uri4 != null) {
                    8f2 r3 = 8f0.A05(r15);
                    Fv4.A0y(uri4, r3, (java.util.Map) null);
                    r3.A26(r12);
                    r3.A28(callerContext);
                    2Ii.A00(r3, Fv4.A0S(r7, jA03).A00(MW3.A01));
                    r3.A0B();
                    r5.A00(r3.A00);
                }
                if (uri2 != null) {
                    r5.A00(A03(uri2, function1A0r2, function1A0r));
                }
                r5.A00(A03(uri3, function1A0r2, function1A0r));
            }
            return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r5.A00, false);
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
