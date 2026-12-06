package X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6346NBv implements Runnable {
    public static final String __redex_internal_original_name = "ZeroOptinInterstitialComponentSpec$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1PS A02;
    public final /* synthetic */ a7X A03;
    public final /* synthetic */ NST A04;

    public RunnableC6346NBv(FbUserSession fbUserSession, 1PS r2, a7X a7x, NST nst, int i) {
        this.A01 = fbUserSession;
        this.A02 = r2;
        this.A03 = a7x;
        this.A00 = i;
        this.A04 = nst;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.M2E, X.NQv, X.Vyk, android.app.Dialog] */
    @Override // java.lang.Runnable
    public void run() throws 0S4 {
        FbUserSession fbUserSession = this.A01;
        if (!18k.A1Y(1B2.A09(), 36310503939965900L)) {
            Context context = this.A02.A0B;
            int i = this.A00;
            NST nst = this.A04;
            ?? m2e = new M2E(context);
            ((Vyk) m2e).A00 = true;
            ((Vyk) m2e).A02 = false;
            ((Vyk) m2e).A01 = false;
            m2e.A01 = fbUserSession;
            m2e.A02 = nst;
            m2e.A00 = i;
            1PS r7 = new 1PS(m2e.getContext());
            C3755LyE c3755LyE = new C3755LyE();
            C2584LfH c2584LfH = new C2584LfH(c3755LyE, r7, 0);
            String[] strArr = {"dialogDismissListener", "fbUserSession", "optinDismissListener", "optinQplInstanceKey"};
            c2584LfH.A03 = strArr;
            BitSet bitSetA0y = Fv3.A0y(4);
            c2584LfH.A02 = bitSetA0y;
            c2584LfH.A01 = c3755LyE;
            c2584LfH.A00 = r7;
            bitSetA0y.clear();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3755LyE.A01 = fbUserSession;
            bitSetA0y.set(1);
            c3755LyE.A02 = m2e.A02;
            bitSetA0y.set(2);
            c3755LyE.A00 = m2e.A00;
            bitSetA0y.set(3);
            c3755LyE.A03 = m2e;
            7Bs.A1F(c2584LfH, bitSetA0y, strArr, 0, 4);
            m2e.setContentView(1uA.A02(c2584LfH.A01, r7));
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            m2e.show();
            return;
        }
        1PS r8 = this.A02;
        a7X a7x = this.A03;
        C5170Mi9 c5170Mi9A00 = C5125MhP.A00(r8);
        Context context2 = r8.A0B;
        C5170Mi9 c5170Mi9A01 = c5170Mi9A00.A01((Activity) context2);
        String strA05 = C3768LyR.A05(fbUserSession, r8, "autoflex_zorp_reconsider_body_text_with_tos", 2132019471);
        String str = a7x.A03;
        0BZ r2 = Fv6.A0F(r8);
        r2.A02(strA05);
        r2.A02(" ");
        r2.A02(str);
        r2.A06(str, str, 33, new ForegroundColorSpan(Fv3.A01(context2, 1js.A0E)));
        r2.A02(".");
        SpannableString spannableStringA0H = 4HW.A0H(r2);
        spannableStringA0H.setSpan(new T5b(1), strA05.length() + 1, spannableStringA0H.length(), 33);
        C1826LGs c1826LGs = new C1826LGs(r8);
        c1826LGs.A06 = spannableStringA0H;
        c1826LGs.A03 = MEL.META3;
        2J8 r6 = 2J8.A05;
        c1826LGs.A0Y(r6, 12.0f);
        c1826LGs.A0Y(2J8.A0A, 10.0f);
        2J8 r9 = 2J8.A09;
        c1826LGs.A0Y(r9, 16.0f);
        c1826LGs.A0X(r9, 4.0f);
        CallerContext callerContext = C3768LyR.A05;
        1Jx r3 = c1826LGs.A0D(callerContext);
        5T1 r0 = new 5T1(r8, (String) null);
        r0.A27(r3);
        1Jx r5 = r0.A22();
        2pS r4 = 2pQ.A00(r8, 0);
        String strA06 = C3768LyR.A05(fbUserSession, r8, "autoflex_optin_interstitial_title_v3", 2132019454);
        C1826LGs c1826LGs2 = new C1826LGs(r8);
        if (strA06 == null) {
            ((AbstractC5347Mmr) c1826LGs2).A00 = true;
        }
        c1826LGs2.A06 = strA06;
        c1826LGs2.A03 = MEL.HEADLINE3;
        c1826LGs2.A0T(true);
        c1826LGs2.AAd(2JS.A04);
        c1826LGs2.A0Y(r6, 24.0f);
        c1826LGs2.A0Y(r9, 16.0f);
        AbstractC5347Mmr.A0O(callerContext, c1826LGs2, r4);
        r4.A27(r5);
        r4.A1Z(r6, 12.0f);
        c5170Mi9A01.A0F = r4.A22();
        c5170Mi9A01.A0A = EnumC4123MCs.A02;
        C1815LGh c1815LGh = new C1815LGh(r8);
        c1815LGh.A04 = C4562MUn.A00;
        c1815LGh.A07 = 0Rv.A00;
        LGL lgl = new LGL(r8);
        lgl.A0a(C3768LyR.A05(fbUserSession, r8, "autoflex_optin_reconsider_stay_online", 2132019457));
        lgl.A05 = MEC.A02;
        lgl.A07 = r8.A0B(C3768LyR.class, "ZeroOptinInterstitialComponent", -764388441);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A05 = lgl;
        LGL lgl2 = new LGL(r8);
        lgl2.A0a(C3768LyR.A05(fbUserSession, r8, "autoflex_optin_reconsider_lose_connection", 2132019456));
        lgl2.A05 = MEC.A06;
        lgl2.A07 = r8.A0B(C3768LyR.class, "ZeroOptinInterstitialComponent", -80085504);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A06 = lgl2;
        c1815LGh.A07 = 0Rv.A01;
        MJW mjw = new MJW();
        mjw.A00 = c1815LGh;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5170Mi9A01.A0B = mjw;
        c5170Mi9A01.A02(callerContext).A04();
    }
}
