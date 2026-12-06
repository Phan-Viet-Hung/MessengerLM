package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lmi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3044Lmi extends 1NX {
    public 0YG A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public NotePromptResponse A04;
    public 4ax A05;
    public Function0 A06;

    public 1Jx render(2Gk r25) {
        20X r3 = Fv3.A0S(r25, 0);
        long jA0W = 2J6.A0W();
        1Rt r6 = 2H1.A0g(r3, 1S9.A06(jA0W), 1S9.A06(jA0W));
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        1i4 r18 = 1i4.A1h;
        String strA0I = 2ZT.A0I(r25, 2132036367);
        int iBW2 = migColorScheme.BW2();
        arrayListA0z.add(new C3397LsP(fbUserSession, r18, C6616NOn.A00(r3, r25, this, 133), 2QF.A08, migColorScheme, strA0I, iBW2));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
