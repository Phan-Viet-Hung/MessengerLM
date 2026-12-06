package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.ui.consumption.reactions.ReactionsUtils;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3135LoB extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public GDF A03;
    public Ho8 A04;
    public User A05;
    public String A06;
    public String A07;
    public List A08;
    public Function1 A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0308  */
    public 1Jx render(2Gk r79) {
        boolean z;
        Gbm c3620Lw1;
        1PS r23 = Fv3.A0N(r79);
        boolean z2 = true;
        r23.A09 = true;
        18w r21 = 18w.A00(98853);
        Note note = this.A02;
        if (!note.A0Z && !note.A0W) {
            z2 = false;
        }
        if (!z2) {
            r21.get();
            if (23E.A04(this.A00)) {
                Note note2 = this.A02;
                if (NoteTypeEnum.A01(note2.A0B)) {
                    z = note2.A09 != 0;
                }
            }
        }
        FbUserSession fbUserSession = this.A00;
        19I r17 = 1DJ.A01(fbUserSession, 131103);
        190.A03(100204);
        List list = this.A08;
        List listA01 = ReactionsUtils.A01(list);
        r79.A09(-1147565250, 0);
        try {
            Function0 function0A11 = Fv3.A11(r79, C1664L9f.A03(r17, this, 25));
            GDF gdf = this.A03;
            20X r7 = 1Rt.A02;
            1Rt r65 = 20Y.A0c(4bK.A01(r23, r7, "self_note_animation"), false);
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession2 = this.A00;
            MigColorScheme migColorScheme = this.A01;
            Note note3 = this.A02;
            Function1 function1 = this.A09;
            csz.A0q(fbUserSession2, 0);
            7Bs.A17(1, migColorScheme, note3, gdf);
            csz.A0k(function1);
            if (note3.A0Z || note3.A0W) {
                User user = gdf.A08;
                C2518LdT c2518LdTA00 = C5196MjY.A00(fbUserSession2, note3, null);
                4NT r33 = 4NS.A0N();
                c3620Lw1 = new C3620Lw1(fbUserSession2, migColorScheme, c2518LdTA00, null, user, null, null, r33, r33, L7B.A06(37), L7B.A06(38), null, null, null, null, null, null, null, L82.A01(14), L82.A01(15), function1, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, false, true, false, false);
            } else {
                c3620Lw1 = new Gbm((LifecycleCoroutineScope) null, fbUserSession2, (1i4) null, (1Rt) null, migColorScheme, note3, (NotePromptResponse) null, gdf, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, function0A11, (Function0) null, Integer.MAX_VALUE, true, z, true, false);
            }
            arrayListA0z.add(c3620Lw1);
            long j = note3.A04;
            String strA18 = HqC.A18(this.A05);
            String str = this.A07;
            String str2 = this.A06;
            C2998Lly c2998Lly = new C2998Lly();
            c2998Lly.A01 = fbUserSession2;
            c2998Lly.A02 = migColorScheme;
            c2998Lly.A00 = j;
            c2998Lly.A04 = strA18;
            c2998Lly.A05 = str;
            c2998Lly.A03 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2998Lly);
            2IP r15 = new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            1Nv r4 = new 1Nv();
            AbstractC1602L6v.A1J(r15, r23, r4);
            int i = r4.A00;
            float f = Fv5.A0A(r23).heightPixels;
            boolean z3 = this.A0A;
            float fA00 = z3 ? (((f / 2.0f) - (i / 2)) - Fv3.A00(r79, 2J6.A0R())) - AbstractC1601L6u.A04(r79, 30.0f) : 0.0f;
            r79.A09(-1147565249, 0);
            2mH r10 = 1QY.A04;
            2mN r5 = 1QY.A05(r10, "self_note_animation");
            r5.A04(2ae.A0A);
            AbstractC1601L6u.A1S(r5, 180);
            2mc.A00(r79, r5);
            r79.A07();
            r79.A09(-1147565248, 0);
            2mN r6 = 1QY.A05(r10, "self_note_fade_animation");
            r6.A04(2ae.A00);
            AbstractC1601L6u.A1S(r6, 180);
            r6.A01(0.0f);
            r6.A02(0.0f);
            2mc.A00(r79, r6);
            r79.A07();
            1Rt r8 = 20Y.A0W(2Jv.A03(20Y.A0b(2H1.A03(20Y.A0c(r7, false), 100.0f), true)), L8W.A03(this, 143));
            MigColorScheme migColorScheme2 = this.A01;
            1Rt r36 = 2QR.A07(Fv5.A0X(r8, migColorScheme2), C6616NOn.A02(r17, this, 134), 0.0f, 0.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            User user2 = this.A05;
            Note note4 = this.A02;
            arrayListA0z2.add(new GXn(fbUserSession, migColorScheme2, this.A04, user2, note4.A0E, z3));
            arrayListA0z2.add(new 2IP(2QL.A0C(r7, ANT.A0U((int) fA00)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r15), false));
            if (z) {
                String strValueOf = String.valueOf(note4.A09);
                String str3 = note4.A0H;
                String str4 = note4.A0G;
                long j2 = note4.A08;
                M2M m2m = new M2M(r17, this, 1);
                PlayerOrigin playerOrigin = PlayerOrigin.A0O;
                csz.A0f(str3);
                csz.A0g(str4);
                C3105Lnh c3105Lnh = new C3105Lnh();
                c3105Lnh.A02 = fbUserSession;
                c3105Lnh.A07 = strValueOf;
                c3105Lnh.A06 = str3;
                c3105Lnh.A05 = str4;
                c3105Lnh.A01 = j2;
                c3105Lnh.A00 = 30000L;
                c3105Lnh.A03 = playerOrigin;
                c3105Lnh.A08 = true;
                c3105Lnh.A04 = m2m;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3105Lnh);
            }
            if (z3) {
                Float fA0d = 7Bs.A0d();
                arrayListA0z2.add(new 2IP(2QL.A0Q(r7, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                1Rt r12 = 2H1.A0U(2H1.A08(20Y.A0c(4bK.A01(r23, r7, "self_note_fade_animation"), false), 100.0f), Fv5.A0l());
                ArrayList arrayListA0z3 = 001.A0z();
                if (listA01.isEmpty()) {
                    r21.get();
                    if (18k.A1Y(1B2.A06(), 72339876475703723L)) {
                        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 153);
                        csz.A0f(list);
                        GR0 gr0 = new GR0();
                        gr0.A01 = migColorScheme2;
                        gr0.A00 = fbUserSession;
                        gr0.A04 = list;
                        gr0.A05 = listA01;
                        gr0.A03 = gdf;
                        gr0.A02 = note4;
                        gr0.A06 = c1617L7kA04;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(gr0);
                    }
                } else {
                    C1617L7k c1617L7kA05 = C1617L7k.A04(this, 153);
                    csz.A0f(list);
                    GR0 gr1 = new GR0();
                    gr1.A01 = migColorScheme2;
                    gr1.A00 = fbUserSession;
                    gr1.A04 = list;
                    gr1.A05 = listA01;
                    gr1.A03 = gdf;
                    gr1.A02 = note4;
                    gr1.A06 = c1617L7kA05;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z3.add(gr1);
                }
                arrayListA0z3.add(new 2IP(2QL.A0Q(r7, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z3.add(new GW1(migColorScheme2, 2ZT.A0I(r79, z2 ? 2132036339 : 2132036338), "self_note_fade_animation", C1617L7k.A04(this, 154)));
                arrayListA0z2.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            } else {
                arrayListA0z2.add(new GYa(fbUserSession, migColorScheme2, note4, gdf, list, L8W.A03(this, 144), L8W.A03(this, 145), i + r79.Fzs(2J6.A0R())));
            }
            return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r79.A07();
            throw th;
        }
    }
}
