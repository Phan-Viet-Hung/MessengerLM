package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LnK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3082LnK extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePrompt A02;
    public 4ax A03;
    public GDF A04;
    public InterfaceC6737NTf A05;
    public List A06;
    public Function0 A07;

    public 1Jx render(2Gk r67) {
        csz.A0q(r67, 0);
        r67.A09(-135133554, 0);
        try {
            AUS aus = (AUS) 2Gp.A00(r67, new Fwz(26), new Object[0]);
            r67.A07();
            r67.A09(-135133553, 0);
            fum fumVarA12 = Fv3.A12(r67, L7H.A02(this, 37));
            r67.A09(-135133552, 0);
            Drawable drawableA07 = Fv6.A07(r67, new Fvy(this, 12), new Object[0]);
            20X r6 = 1Rt.A02;
            1Rt r2 = 2H1.A03(r6, 100.0f);
            MigColorScheme migColorScheme = this.A01;
            1Rt r56 = 2Jv.A03(20Y.A0b(Fv5.A0X(r2, migColorScheme), true));
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession = this.A00;
            NotePrompt notePrompt = this.A02;
            arrayListA0z.add(new GaR(fbUserSession, migColorScheme, (Note) null, this.A04, this.A05, Long.valueOf(notePrompt.A01 * 1000), Long.valueOf(notePrompt.A02 * 1000)));
            arrayListA0z.add(new C3512LuH(fbUserSession, migColorScheme, notePrompt, Fv5.A1b(fbUserSession, notePrompt.A06.A18)));
            List list = this.A06;
            if (list != null) {
                1Rt r26 = 2H1.A0H(r6, Fv6.A0u(25));
                9Ua r16 = new 9Ua(0, new Fvy(this, 11));
                long jA07 = ANS.A07();
                6C6 r21 = 8et.A0U;
                1PS r7 = r67.A0D;
                04s r3 = r7.A03.A01;
                boolean z = r3.A0O;
                XTE xte = r3.A06;
                boolean z2 = r3.A0g;
                Integer num = 0Rv.A00;
                C5727MuZ c5727MuZ = new C5727MuZ(r7);
                C5727MuZ.A02(c5727MuZ, list, new Fvj(144), new Fxm(10, fumVarA12, this, list));
                arrayListA0z.add(new 8er(r21, aus, (5yA) null, (9S6) null, (2Cj) null, r26, (2rI) null, (5pK) null, 9Pv.A00(r7, xte, Fv3.A02(r7, jA07), 3, z, z2), c5727MuZ.A01, (62i) null, r16, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            if (notePrompt.A05 == null) {
                1Rt r13 = 2H1.A08(2QL.A08(2QL.A06(r6), Fv8.A0o()), 100.0f);
                ArrayList arrayListA0z2 = 001.A0z();
                Fv7.A18(drawableA07, Fv5.A0R(r6, 70.0f), arrayListA0z2, true);
                MigColorScheme migColorScheme2 = this.A01;
                1Rt r25 = Fv5.A0X(r6, migColorScheme2);
                String strA0I = 2ZT.A0I(r67, 2132033224);
                String strA0I2 = 2ZT.A0I(r67, 2132033224);
                arrayListA0z2.add(new GYr(r25, 2QF.A0D, new C5792Mvc(this, 12), 8fq.A02, migColorScheme2, strA0I, strA0I2, (CharSequence) null, true));
                arrayListA0z.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
