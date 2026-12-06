package X;

import android.graphics.Paint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lx3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3683Lx3 extends 579 {
    public static final CallerContext A05 = CallerContext.A0A(C3683Lx3.class.getName());
    public int A00;
    public FbUserSession A01;
    public 1Rt A02;
    public Function0 A03;
    public Function1 A04;

    public 2L5 A08(2Ks r6) {
        csz.A0q(r6, 0);
        r6.A09(-495334091, 0);
        try {
            Paint paint = (Paint) 2Gp.A00(r6, C6559NMh.A02(this, 111), new Object[]{Integer.valueOf(this.A00)});
            return AbstractC1600L6t.A0Q(this.A02, 1Rb.A00, AbstractC1602L6v.A0o(r6, AbstractC1603L6w.A0a(C5878Mx1.A00, true), C6616NOn.A02(paint, this, 158)));
        } finally {
            r6.A07();
        }
    }
}
