package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Loj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3169Loj extends 1NX {
    public int A00;
    public 0YG A01;
    public 8eU A02;
    public UAF A03;
    public FbUserSession A04;
    public ThreadKey A05;
    public 2qm A06;
    public MigColorScheme A07;
    public Note A08;
    public 4ax A09;
    public InterfaceC6737NTf A0A;
    public User A0B;
    public Function0 A0C;
    public boolean A0D;
    public boolean A0E;

    public 1Jx render(2Gk r25) {
        20X r0 = Fv3.A0S(r25, 0);
        long jA0W = 2J6.A0W();
        1Rt r6 = 2H1.A0g(r0, 1S9.A06(jA0W), 1S9.A06(jA0W));
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r25, this.A08.A0Z ? 2132036371 : 2132036366);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A07;
        arrayListA0z.add(new C3397LsP(fbUserSession, 1i4.A1h, C6616NOn.A00(r0, r25, this, 130), 2QF.A08, migColorScheme, strA0I, migColorScheme.BW2()));
        FbUserSession fbUserSession2 = this.A04;
        MigColorScheme migColorScheme2 = this.A07;
        arrayListA0z.add(new C3397LsP(fbUserSession2, 1i4.A2r, C6616NOn.A00(r0, r25, this, 129), 2QF.A0B, migColorScheme2, 2ZT.A0I(r25, 2132025732), migColorScheme2.ChD()));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
