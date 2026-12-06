package X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3360Lro extends 1NX {
    public static final CallerContext A05 = CallerContext.A0A("StatusViewerStoryThumbnailComponent");
    public Uri A00;
    public 4kX A01;
    public MigColorScheme A02;
    public CharSequence A03;
    public Function0 A04;

    public 1Jx render(2Gk r19) {
        1PS r7 = Fv3.A0N(r19);
        float fA00 = 18m.A00(r7.A0B);
        r19.A09(-913093394, 0);
        try {
            MigColorScheme migColorScheme = this.A02;
            Float fValueOf = Float.valueOf(fA00);
            2Qp r5 = (2Qp) 2Gp.A00(r19, new C6552NMa(this, fA00, 8), new Object[]{migColorScheme, fValueOf});
            r19.A07();
            r19.A09(-913093393, 0);
            1Rt r8 = 2Jv.A07(20Y.A02(Fv6.A09(r19, new C6552NMa(this, fA00, 9), new Object[]{this.A01, migColorScheme, fValueOf}), 2H1.A0W(Fv5.A0R(2H1.A0E(1Rt.A02, 2J6.A0P()), 44.0f), 1S9.A05(1.5f))), this.A03);
            Function0 function0 = this.A04;
            if (function0 != null) {
                r8 = 20Y.A0P(C6611NOi.A01(Fv3.A0U(r8), function0, 122), Fv6.A0t(), 1S9.A06(2J6.A0a()));
            }
            ArrayList arrayListA0z = 001.A0z();
            8f2 r1 = 8f0.A05(r7);
            r1.A24(this.A00);
            r1.A28(A05);
            r1.A26(r5);
            r1.A0f(29.0f);
            r1.A0S(41.0f);
            ANS.A1B(r1, arrayListA0z);
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
