package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.LuJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3514LuJ extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("AgenticSheetEntrypointComponent");
    public final FbUserSession A00;
    public final String A01;
    public final EZG A02;
    public final String A03;

    public C3514LuJ(FbUserSession fbUserSession, EZG ezg, String str, String str2) {
        csz.A0o(str2);
        csz.A0f(fbUserSession);
        this.A01 = str;
        this.A03 = str2;
        this.A00 = fbUserSession;
        this.A02 = ezg;
    }

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        FbUserSession fbUserSession = this.A00;
        19I r10 = 1DJ.A01(fbUserSession, 82085);
        String str = this.A03;
        eZy ezy = new eZy((Long) null, str, "action_bar", "agentic_entrypoint");
        r32.A09(-532998490, 0);
        try {
            String str2 = this.A01;
            2Vw.A00(r32, C6557NMf.A02(this, 0), new Object[]{fbUserSession, str, str2});
            r32.A07();
            if (str2 == null || str2.length() == 0) {
                return null;
            }
            EZG ezg = this.A02;
            2JS r25 = 2JS.A04;
            2JR r26 = 2JR.A03;
            20X r4 = 1Rt.A02;
            1Rt r2 = 2QR.A07(r4, new ctk(r10, ezy, 1), 0.0f, 0.0f);
            if (ezg != null) {
                C6566NMo c6566NMoA07 = C6566NMo.A07(3);
                r2 = 1Th.A00(r4, r2, new C5899MxM(ezg), new Object[]{Unit.INSTANCE}, c6566NMoA07);
            }
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            CallerContext callerContext = A04;
            1PS r0 = r32.A0D;
            Context context = r0.A0B;
            csz.A0q(context, 0);
            String string = context.getString(2132017187);
            arrayListA0z2.add(new FDSProfilePhoto(null, callerContext, 1js.A2N, null, null, MI2.SIZE_24, EnumC4057MAc.ACTOR, null, null, str2, string, null, false));
            2KG r6 = 2KB.A04(r0);
            r6.A25(2132542779);
            r6.A23(Fv5.A01(1js.A01, r0));
            r6.A11(2);
            2ZX r11 = 2ZX.A02;
            r6.A1k(r11);
            2J8 r9 = 2J8.A04;
            r6.A1a(r9, 0.0f);
            2J8 r8 = 2J8.A03;
            r6.A1a(r8, 0.0f);
            Fv7.A1H(r6, arrayListA0z2);
            C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r0);
            c1843LHwA0F.A0X(ady.A1Z);
            c1843LHwA0F.A0V();
            c1843LHwA0F.A0Y(EnumC4248MHx.SIZE_8);
            ((AbstractC1828LGu) c1843LHwA0F).A00 = Fv5.A01(1js.A09, r0);
            AbstractC5347Mmr.A0T(c1843LHwA0F, 2);
            c1843LHwA0F.A0O(r11);
            1PW r12 = ((LH3) c1843LHwA0F).A03;
            LH3.A08(c1843LHwA0F).A1h(r9, r12.A03(2.0f));
            LH3.A08(c1843LHwA0F).A1h(r8, r12.A03(2.0f));
            c1843LHwA0F.A0R("android.widget.ImageView");
            LH3.A09(callerContext, c1843LHwA0F, arrayListA0z2);
            arrayListA0z.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r2, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
