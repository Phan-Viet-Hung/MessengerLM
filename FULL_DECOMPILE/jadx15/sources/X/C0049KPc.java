package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KPc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0049KPc implements InterfaceC0805Kpv {
    public K1j A00;
    public I0d A01;
    public KCM A02;
    public 1zr A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) throws 0S4 {
        String str = this.A00.A01;
        if (str == null || str.length() == 0) {
            return;
        }
        User userA0f = HqD.A0f(this.A03, str);
        if (userA0f == null) {
            0sS.A0G("BlockPeopleV2ListClickItemListener", "user is null when blocking/unblocking from blocked people list");
            return;
        }
        I0d i0d = this.A01;
        C0075KQc c0075KQc = new C0075KQc(this, 1);
        C0074KQb c0074KQb = new C0074KQb(this, 4);
        I0d.A01(i0d);
        K5p k5pA00 = K5p.A00(i0d);
        FbUserSession fbUserSession = i0d.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        JGJ jgj = JGJ.A03;
        JG8 jg8 = JG8.A02;
        4HX.A0N().A00(k5pA00.A00, fbUserSession, userA0f.A0p).A03(new KKj(0, c0075KQc, fbUserSession, jgj, c0074KQb, Fv3.A0C(i0d), k5pA00, jg8, userA0f));
    }
}
