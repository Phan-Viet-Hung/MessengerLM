package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZN implements Runnable {
    public static final String __redex_internal_original_name = "ChatFontCustomizationPickerFragment$purchaseListener$1$1";
    public final /* synthetic */ I0a A00;

    public KZN(I0a i0a) {
        this.A00 = i0a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        I0a i0a = this.A00;
        if (i0a.getContext() != null) {
            FbUserSession fbUserSession = i0a.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            if (K3V.A00(fbUserSession)) {
                return;
            }
            FbUserSession fbUserSession2 = I0a.A01(i0a).A00;
            if (fbUserSession2 instanceof InterfaceC6707NSb) {
                1XP.A00(fbUserSession2).A08(1QL.A05, 0L);
            }
        }
    }
}
