package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3084LnM extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public GDF A03;
    public Ho8 A04;
    public User A05;
    public String A06;
    public List A07;

    public 1Jx render(2Gk r63) {
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        1PS r3 = Fv3.A0N(r63);
        r3.A09 = true;
        Note note = this.A02;
        List list = note.A0R;
        if (list != null) {
            arrayListA0z2 = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1604L6x.A1X(arrayListA0z2, it);
            }
            arrayListA0z = 001.A0z();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                7Bt.A1U(arrayListA0z, it2);
            }
        } else {
            arrayListA0z = QJa.A00;
            arrayListA0z2 = arrayListA0z;
        }
        boolean z = note.A0W;
        QJa qJaA01 = note.A0Q;
        if (z) {
            if (qJaA01 == null) {
                qJaA01 = QJa.A00;
            }
        } else if (qJaA01 == null) {
            qJaA01 = StatusColorPalette.A01(this.A00, (aaE) null, arrayListA0z, arrayListA0z2, false);
        }
        C2518LdT c2518LdT = new C2518LdT(null, null, null, null, Long.valueOf(note.A05), arrayListA0z2, arrayListA0z, qJaA01, 50, false, true, false, false, false, false, false, true, false);
        20X r2 = 1Rt.A02;
        1Rt r52 = 20Y.A0c(r2, false);
        2JS r56 = 2JS.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        User user = this.A05;
        4NT r23 = 4NS.A0N();
        L82 l82A01 = L82.A01(14);
        L82 l82A02 = L82.A01(15);
        L82 l82A03 = L82.A01(16);
        arrayListA0z3.add(new C3620Lw1(fbUserSession, migColorScheme, c2518LdT, null, user, null, null, r23, r23, L7B.A06(37), L7B.A06(38), null, null, null, null, null, null, null, l82A01, l82A02, l82A03, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, false, true, false, false));
        2IP r11 = new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, r56, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        1Nv r4 = new 1Nv();
        AbstractC1602L6v.A1J(r11, r3, r4);
        int i = r4.A00;
        1Rt r1 = 2Jv.A03(20Y.A0b(2H1.A00(20Y.A0c(r2, false)), true));
        MigColorScheme migColorScheme2 = this.A01;
        1Rt r38 = Fv5.A0X(r1, migColorScheme2);
        ArrayList arrayListA0z4 = 001.A0z();
        1S9 r5 = Fv5.A0m();
        long jA0E = 2J6.A0E();
        1Rt r27 = Fv6.A0e(r2, r5, jA0E);
        ArrayList arrayListA0z5 = 001.A0z();
        arrayListA0z5.add(new 2JV(2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        String strA0I = 2ZT.A0I(r63, 2132038441);
        arrayListA0z5.add(new FDSText(1js.A01, L78.A00.A0R(L8W.A03(this, 153)), 5Hc.A07, null, null, strA0I));
        arrayListA0z4.add(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        arrayListA0z4.add(new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r11), false));
        1Rt r53 = Fv6.A0N(r2, jA0E);
        ArrayList arrayListA0z6 = 001.A0z();
        Note note2 = this.A02;
        Long lValueOf = Long.valueOf(note2.A04);
        boolean z2 = note2.A0U;
        String str = note2.A0N;
        Long l = note2.A0E;
        String str2 = this.A06;
        C2999Llz c2999Llz = new C2999Llz();
        c2999Llz.A01 = lValueOf;
        c2999Llz.A05 = z2;
        c2999Llz.A04 = null;
        c2999Llz.A03 = str;
        c2999Llz.A00 = l;
        c2999Llz.A02 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z6.add(c2999Llz);
        arrayListA0z4.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, r56, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
        arrayListA0z4.add(new GYa(this.A00, migColorScheme2, note2, this.A03, this.A07, L8W.A03(this, 154), L8W.A03(this, 155), i + r63.Fzs(2J6.A0R())));
        return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
    }
}
