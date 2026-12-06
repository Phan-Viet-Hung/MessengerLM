package X;

import android.content.res.Resources;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.user.model.User;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3145LoL extends 1NX {
    public float A00;
    public int A01;
    public InputFilter A02;
    public TextWatcher A03;
    public FbUserSession A04;
    public 1Pz A05;
    public MigColorScheme A06;
    public NotePrompt A07;
    public 4ax A08;
    public C5821Mw5 A09;
    public QKX A0A;
    public boolean A0B;

    /* JADX WARN: Code duplicated, block: B:14:0x008a  */
    public 1Jx render(2Gk r80) {
        boolean z;
        csz.A0q(r80, 0);
        NotePrompt notePrompt = this.A07;
        boolean zA0o = 002.A0o(notePrompt.A00);
        r80.A09(882401770, 0);
        try {
            L7B l7bA06 = L7B.A06(8);
            Object[] objArr = 1OA.A00;
            2Vu r11 = ANR.A0U(r80, l7bA06, objArr);
            r80.A09(882401771, 0);
            2Vu r17 = ANR.A0U(r80, new NMC(zA0o, 3), objArr);
            r80.A09(882401772, 0);
            int iA03 = Fv8.A03(r80, C6559NMh.A02(r11, 35), new Object[]{r11.getValue()});
            r80.A09(882401773, 0);
            2Vw.A00(r80, new YsL(r17, this, 36), new Object[]{this.A0A});
            r80.A07();
            FbUserSession fbUserSession = this.A04;
            String strA0I = 2ZT.A0I(r80, 2132033241);
            MigColorScheme migColorScheme = this.A06;
            if (C5412MpT.A00(Fv3.A0x(r11)) <= this.A01) {
                z = Fv8.A10(r11).length() > 0;
            }
            C5821Mw5 c5821Mw5 = this.A09;
            csz.A0n(fbUserSession);
            csz.A0f(migColorScheme);
            csz.A0k(c5821Mw5);
            C3120Lnw c3120Lnw = new C3120Lnw();
            c3120Lnw.A00 = fbUserSession;
            c3120Lnw.A03 = strA0I;
            c3120Lnw.A01 = migColorScheme;
            c3120Lnw.A06 = false;
            c3120Lnw.A07 = false;
            c3120Lnw.A08 = true;
            c3120Lnw.A05 = z;
            c3120Lnw.A02 = c5821Mw5;
            c3120Lnw.A09 = true;
            c3120Lnw.A04 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean z2 = this.A0B;
            C3512LuH c3512LuH = new C3512LuH(fbUserSession, migColorScheme, notePrompt, z2);
            1Pz r13 = this.A05;
            GbB gbB = new GbB(this.A02, this.A03, fbUserSession, r13, migColorScheme, (5LN) null, (MusicData) null, (NotePresentation) null, c5821Mw5, (String) r11.getValue(), 2ZT.A0I(r80, 2132033240), L7B.A06(6), L7B.A06(7), C6611NOi.A03(this, 10), C6616NOn.A02(r11, this, 142), this.A00, true, !4HX.A1X(r17), false);
            4ax r12 = this.A08;
            csz.A0i(r12);
            C3045Lmj c3045Lmj = new C3045Lmj();
            c3045Lmj.A00 = fbUserSession;
            c3045Lmj.A02 = migColorScheme;
            c3045Lmj.A01 = r13;
            c3045Lmj.A03 = notePrompt;
            c3045Lmj.A06 = z2;
            c3045Lmj.A04 = r12;
            c3045Lmj.A05 = c5821Mw5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            20X r7 = 1Rt.A02;
            1Rt r69 = 20Y.A0c(2Jv.A03(20Y.A0b(Fv5.A0X(r7, migColorScheme), true)), false);
            2JR r74 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r59 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w = 18l.A0w(c3120Lnw);
            1Rt r49 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            2JR r54 = 2JR.A03;
            ArrayList arrayListA0w2 = 18l.A0w(c3512LuH);
            arrayListA0w2.add(gbB);
            if (4HX.A1X(r17)) {
                Object obj = 19h.A03(134).get();
                csz.A0a(obj);
                String str = ((User) obj).A0b.firstName;
                MigColorScheme migColorScheme2 = this.A06;
                20V r29 = 20V.A03;
                2QF r27 = 2QF.A0B;
                arrayListA0w2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0N(r7, Fv8.A0l()), 2Qs.A02, 2QN.A04, r27, (5Dq) null, r29, migColorScheme2, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            } else if (C3315Lr5.A03(fbUserSession, iA03)) {
                int i = this.A01;
                C3315Lr5 c3315Lr5 = new C3315Lr5();
                c3315Lr5.A02 = fbUserSession;
                c3315Lr5.A03 = migColorScheme;
                c3315Lr5.A01 = iA03;
                c3315Lr5.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0w2.add(c3315Lr5);
            }
            arrayListA0w.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0w2, false));
            arrayListA0z.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
            if (zA0o && 4HX.A1X(r17)) {
                arrayListA0z.add(c3045Lmj);
            } else {
                Resources resourcesA04 = r80.A0D.A04();
                String strA0J = 2ZT.A0J(r80, 3GX.A02(resourcesA04), 2132033239);
                MigColorScheme migColorScheme3 = this.A06;
                20V r210 = 20V.A04;
                2QF r28 = 2QF.A0D;
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0d(r7, Fv8.A0n(), 1S9.A07(2QH.A06)), 2Qs.A02, 2QN.A04, r28, (5Dq) null, r210, migColorScheme3, (4Yd) null, (4Yc) null, strA0J, (CharSequence) null, 2ZT.A0J(r80, 3GX.A02(resourcesA04), 2132033239), 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, true));
            }
            return new 2IP(r69, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r74, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r80.A07();
            throw th;
        }
    }
}
