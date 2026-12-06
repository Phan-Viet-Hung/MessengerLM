package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3077LnF extends 1NX {
    public int A00;
    public Lifecycle A01;
    public FbUserSession A02;
    public C4972Meg A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        r32.A09(-195882425, 0);
        try {
            L75 l75A04 = L75.A04(61);
            Object[] objArr = 1OA.A00;
            2Vu r11 = ANR.A0U(r32, l75A04, objArr);
            r32.A09(-195882424, 0);
            Function1 function1A02 = L8W.A02(r32, r11, 9);
            r32.A09(-195882423, 0);
            String str = this.A07;
            Uri uri = (Uri) C1629L7w.A01(r32, this, new Object[]{str}, 161);
            r32.A07();
            r32.A09(-195882422, 0);
            2Vu r5 = ANR.A0U(r32, C1629L7w.A03(this, 160), objArr);
            r32.A09(-195882421, 0);
            2Vw.A00(r32, new Fe1(20, r5, uri, this), new Object[]{uri, this.A01});
            r32.A07();
            r32.A09(-195882420, 0);
            2Vu r4 = ANR.A0U(r32, L75.A04(62), objArr);
            r32.A09(-195882419, 0);
            2Vw.A00(r32, new C6571NMt(uri, r32, r4, 40), new Object[]{uri});
            r32.A07();
            if (str == null || uri == null || str.equals(r11.getValue()) || !4HX.A1X(r5) || 4HX.A1X(r4)) {
                return AbstractC5009MfI.A00(this.A02, this.A04, this.A05, this.A00);
            }
            20X r3 = 1Rt.A02;
            int i = this.A00;
            1Rt r21 = Fv7.A0X(r3, i);
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession = this.A02;
            1Rt r12 = 20Y.A0f(2Jv.A01(AbstractC1601L6u.A0R(AbstractC5009MfI.A01, 2QL.A0E(AbstractC1601L6u.A0X(r3, AbstractC5009MfI.A00(fbUserSession, this.A04, this.A05, i), arrayListA0z), Fv8.A0o()))), false);
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = this.A06;
            csz.A0q(fbUserSession, 0);
            csz.A0h(str2);
            csz.A0i(function1A02);
            Lifecycle lifecycle = ProcessLifecycleOwner.newInstance.getLifecycle();
            csz.A0j(lifecycle);
            ThH thH = new ThH();
            thH.A03 = fbUserSession;
            thH.A05 = str;
            thH.A01 = uri;
            thH.A04 = str2;
            thH.A06 = function1A02;
            thH.A00 = i;
            thH.A02 = lifecycle;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(thH);
            arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
