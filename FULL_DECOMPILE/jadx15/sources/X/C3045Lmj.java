package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lmj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3045Lmj extends 1NX {
    public FbUserSession A00;
    public 1Pz A01;
    public MigColorScheme A02;
    public NotePrompt A03;
    public 4ax A04;
    public C5821Mw5 A05;
    public boolean A06;

    public 1Jx render(2Gk r26) {
        int i;
        20X r2 = Fv3.A0S(r26, 0);
        1Rt r6 = 2H1.A0H(2QL.A08(r2, Fv8.A0o()), Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r26, 2132033224);
        1Rt r18 = Fv6.A0M(r2, 2J6.A0T());
        MigColorScheme migColorScheme = this.A02;
        2LP r1 = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r26, this, 141));
        9A8 r19 = 9A8.A03;
        8fq r20 = 8fq.A02;
        arrayListA0z.add(new GYs(r1, r18, r19, r20, migColorScheme, strA0I, strA0I, true));
        if (!this.A06) {
            i = this.A03.A06.A1o ? 2132033221 : 2132033202;
            return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        String strA0I2 = 2ZT.A0I(r26, i);
        arrayListA0z.add(new IyK(new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 9)), Fv6.A0M(r2, 2J6.A0X()), r20, this.A02, strA0I2, strA0I2, true));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
