package X;

import android.view.animation.Interpolator;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.ui.consumption.reactions.ReactionsUtils;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3083LnL extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePromptResponse A02;
    public GDF A03;
    public Ho8 A04;
    public List A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Code duplicated, block: B:19:0x0200  */
    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        18w r21 = 18w.A00(98853);
        190.A03(100204);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        NotePromptResponse notePromptResponse = this.A02;
        User user = notePromptResponse.A03;
        Long lValueOf = Long.valueOf(notePromptResponse.A00 * 1000);
        boolean z = this.A07;
        GXn gXn = new GXn(fbUserSession, migColorScheme, this.A04, user, lValueOf, z);
        NotePrompt notePrompt = notePromptResponse.A02;
        boolean z2 = this.A06;
        C3512LuH c3512LuH = new C3512LuH(fbUserSession, migColorScheme, notePrompt, z2);
        GDF gdf = this.A03;
        Gbm gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, (Note) null, notePromptResponse, gdf, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, false, false, true, false);
        String strA0I = z2 ? 2ZT.A0I(r50, 2132033245) : HqA.A0v(user);
        long j = notePrompt.A02 * 1000;
        csz.A0p(strA0I);
        C2998Lly c2998Lly = new C2998Lly();
        c2998Lly.A01 = fbUserSession;
        c2998Lly.A02 = migColorScheme;
        c2998Lly.A00 = j;
        c2998Lly.A04 = strA0I;
        c2998Lly.A05 = null;
        c2998Lly.A03 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        GW1 gw1 = new GW1(migColorScheme, 2ZT.A0I(r50, 2132033242), "self_consumption_fade_animation_key", new Fvy(this, 14));
        r50.A09(-1023547316, 0);
        try {
            2mH r2 = 1QY.A04;
            2mN r8 = 1QY.A05(r2, "self_consumption_fade_animation_key");
            r8.A04(2ae.A00);
            Interpolator interpolator = 1QY.A00;
            ((3DM) r8).A02 = new 2mZ(interpolator, 180);
            r8.A01(0.0f);
            r8.A02(0.0f);
            2mc.A00(r50, r8);
            r50.A07();
            r50.A09(-1023547315, 0);
            2mN r3 = 1QY.A05(r2, "self_consumption_translation_animation");
            r3.A04(2ae.A0A);
            ((3DM) r3).A02 = new 2mZ(interpolator, 180);
            2mc.A00(r50, r3);
            r50.A07();
            1PS r5 = r50.A0D;
            float f = Fv5.A0A(r5).heightPixels;
            1Nv r4 = new 1Nv();
            AbstractC1602L6v.A1J(c3512LuH, r5, r4);
            int i = r4.A00;
            1Nv r6 = new 1Nv();
            AbstractC1602L6v.A1J(gbm, r5, r6);
            int i2 = r6.A00;
            float fA00 = z ? (((((f / 2.0f) - (i2 / 2)) - Fv3.A00(r50, 2J6.A0R())) - AbstractC1601L6u.A04(r50, 30.0f)) - i) - Fv3.A00(r50, 2J6.A0N()) : 0.0f;
            int iFzs = r50.Fzs(2J6.A0R()) + AbstractC1601L6u.A04(r50, 30.0f) + i + i2;
            List list = this.A05;
            List listA01 = ReactionsUtils.A01(list);
            20X r7 = 1Rt.A02;
            1Rt r33 = 20Y.A0W(Fv5.A0X(2H1.A03(20Y.A0c(r7, false), 100.0f), migColorScheme), new Fvs(this, 13));
            ArrayList arrayListA0w = 18l.A0w(gXn);
            1Rt r23 = 2QL.A0C(4bK.A01(r5, r7, "self_consumption_translation_animation"), ANT.A0U((int) fA00));
            2JS r27 = 2JS.A04;
            ArrayList arrayListA0w2 = 18l.A0w(c3512LuH);
            arrayListA0w2.add(gbm);
            arrayListA0w2.add(c2998Lly);
            arrayListA0w.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0w2, false));
            if (z) {
                Float fA0d = 7Bs.A0d();
                arrayListA0w.add(new 2IP(2QL.A0Q(r7, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                1Rt r15 = Fv6.A0O(2H1.A08(20Y.A0c(4bK.A01(r5, r7, "self_consumption_fade_animation_key"), false), 100.0f), 2J6.A0U());
                ArrayList arrayListA0z = 001.A0z();
                if (listA01.isEmpty()) {
                    r21.get();
                    if (18k.A1Y(1B2.A06(), 72339876475703723L)) {
                        Fvy fvy = new Fvy(this, 13);
                        csz.A0f(list);
                        GR0 gr0 = new GR0();
                        gr0.A01 = migColorScheme;
                        gr0.A00 = fbUserSession;
                        gr0.A04 = list;
                        gr0.A05 = listA01;
                        gr0.A03 = gdf;
                        gr0.A02 = null;
                        gr0.A06 = fvy;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(gr0);
                    }
                } else {
                    Fvy fvy2 = new Fvy(this, 13);
                    csz.A0f(list);
                    GR0 gr1 = new GR0();
                    gr1.A01 = migColorScheme;
                    gr1.A00 = fbUserSession;
                    gr1.A04 = list;
                    gr1.A05 = listA01;
                    gr1.A03 = gdf;
                    gr1.A02 = null;
                    gr1.A06 = fvy2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(gr1);
                }
                arrayListA0z.add(new 2IP(2QL.A0Q(r7, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z.add(gw1);
                arrayListA0w.add(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            } else {
                arrayListA0w.add(new GYa(fbUserSession, migColorScheme, (Note) null, gdf, list, new Fvs(this, 14), new Fvs(this, 15), iFzs));
            }
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
