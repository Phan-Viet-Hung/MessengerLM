package X;

import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ll2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2940Ll2 extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePromptResponse A02;
    public GDF A03;
    public InterfaceC6737NTf A04;

    public 1Jx render(2Gk r97) {
        20X r6 = Fv3.A0S(r97, 0);
        1Rt r0 = 2H1.A00(r6);
        MigColorScheme migColorScheme = this.A01;
        1Rt r86 = 2Jv.A03(20Y.A0T(20Y.A0c(Fv5.A0X(r0, migColorScheme), false), new Fvs(this, 12)));
        2JR r91 = 2JR.A08;
        ArrayList arrayListA0z = 001.A0z();
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r76 = 2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        1PS r13 = r97.A0D;
        SxY sxYA04 = 8zu.A04(r13);
        sxYA04.A2C(2ZT.A0I(r97, 2132033238));
        sxYA04.A0o(ANR.A01(2QH.A04));
        sxYA04.A28(this.A01);
        sxYA04.A25();
        1zx r3 = 4HX.A0I();
        int i = 4zs.A00;
        55h r4 = new 55h(r13.A04().getString(2132033237));
        r4.A00(this.A01);
        r4.A00 = r3.A04(1i4.A2d);
        r4.A06 = new HLA(this, 56);
        r4.A0B = true;
        sxYA04.A2B(new 4sW(r4));
        sxYA04.A2E(false);
        sxYA04.A0S(44.0f);
        sxYA04.A2A(new HLO(this, 128));
        sxYA04.A2F(false);
        sxYA04.A1m(2ZT.A0I(r97, 2132033238));
        arrayListA0z2.add(sxYA04.A23());
        1Rt r66 = 2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null);
        2JR r71 = 2JR.A03;
        ArrayList arrayListA0z3 = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        NotePrompt notePrompt = this.A02.A02;
        arrayListA0z3.add(new C3512LuH(fbUserSession, migColorScheme, notePrompt, Fv5.A1b(fbUserSession, notePrompt.A06.A18)));
        1Rt r56 = 20Y.A0c(r6, false);
        ArrayList arrayListA0z4 = 001.A0z();
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A01;
        GDF gdf = this.A03;
        arrayListA0z4.add(new Gbm((LifecycleCoroutineScope) null, fbUserSession2, (1i4) null, (1Rt) null, migColorScheme2, (Note) null, this.A02, gdf, this.A04, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, false, false, true, false));
        User user = gdf.A08;
        1Rt r46 = 2H1.A0S(2QL.A08(r6, Fv7.A0x(C5284MlB.A00(r13.A0B))), Fv8.A0l());
        ArrayList arrayListA0z5 = 001.A0z();
        Name name = user.A0b;
        String strA00 = name.A00();
        20V r26 = 20V.A03;
        2QF r24 = 2QF.A0B;
        2Qs r22 = 2Qs.A02;
        String strA01 = name.A00();
        arrayListA0z5.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, r22, 2QN.A04, r24, (5Dq) null, r26, migColorScheme2, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, strA01, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, true));
        arrayListA0z4.add(new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        arrayListA0z3.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z2.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r71, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r86, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r91, (5tT) null, (String) null, arrayListA0z, false);
    }
}
