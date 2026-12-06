package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: renamed from: X.Kal, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0338Kal implements Runnable {
    public static final String __redex_internal_original_name = "HomeDrawerFragmentBase$logUpdateContent$1";
    public final /* synthetic */ 5nE A00;
    public final /* synthetic */ List A01;

    public RunnableC0338Kal(5nE r1, List list) {
        this.A00 = r1;
        this.A01 = list;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        Irq irq;
        5nE r0 = this.A00;
        Jyz jyz = r0.A04;
        if (jyz != null) {
            FbUserSession fbUserSession = r0.A00;
            if (fbUserSession != null) {
                for (Hte hte : this.A01) {
                    2Hk r5 = Jyz.A00(hte);
                    if (r5 != null && (irq = (Irq) hte.A04.A06(Irq.A01)) != null) {
                        2Hd.A00(2Hs.A01, r5, fbUserSession, new 2Hy(2Hx.A02, irq.A00), (2Hd) 19I.A0F(jyz.A00));
                    }
                }
                return;
            }
            18k.A1I();
        } else {
            csz.A0x("drawerSurfaceBadgeLogger");
        }
        throw 0S4.createAndThrow();
    }
}
