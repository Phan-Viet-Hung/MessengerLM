package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2849LjZ extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public P3X A02;
    public MigColorScheme A03;

    public 1Jx render(2Gk r12) {
        3EZ cachedNullableTree;
        csz.A0q(r12, 0);
        r12.A09(-1594612187, 0);
        try {
            2Vu r4 = L75.A01(r12, 43);
            Context context = r12.A0D.A0B;
            r12.A09(-1594612186, 0);
            FbUserSession fbUserSession = this.A00;
            2Vw.A00(r12, new NnV(51, context, r4, this), new Object[]{fbUserSession});
            37K r2 = (37K) Fv4.A0i(r12, r4);
            r12.A09(-1594612185, 0);
            P3X p3x = this.A02;
            C6569NMr.A04(r12, r2, this, new Object[]{r2, p3x}, 113);
            r12.A07();
            r12.A09(-1594612184, 0);
            6CF r5 = (6CF) C6569NMr.A02(r12, this, new Object[0], 114);
            r12.A07();
            MigColorScheme migColorScheme = this.A03;
            37K r3 = (r2 == null || (cachedNullableTree = r2.getCachedNullableTree(-374028873, 37K.class, 721913897)) == null) ? null : (37K) cachedNullableTree.getCachedNullableTree(-1114704486, 37K.class, 1543748046);
            20X r0 = 1Rt.A02;
            csz.A0q(fbUserSession, 0);
            csz.A0q(p3x, 1);
            csz.A0q(migColorScheme, 2);
            C2995Llv c2995Llv = new C2995Llv();
            c2995Llv.A01 = fbUserSession;
            c2995Llv.A04 = p3x;
            c2995Llv.A05 = migColorScheme;
            c2995Llv.A02 = r3;
            c2995Llv.A00 = r5;
            c2995Llv.A03 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2995Llv;
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
