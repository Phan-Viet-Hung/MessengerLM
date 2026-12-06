package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.concurrent.Executor;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1796LFo extends 38y implements 4En {
    public static final String __redex_internal_original_name = "MuseTabFragment";
    public AlL A00;
    public FbUserSession A01;
    public C2398LbL A02;
    public gPv A04;
    public 9Qu A05;
    public MailboxThreadSourceKey A06;
    public FrameLayout A07;
    public LithoView A08;
    public ThreadKey A09;
    public String A0A;
    public final 19I A0E = 19h.A00(149434);
    public final 19I A0D = 19h.A00(98973);
    public final 19I A0B = 19h.A00(246611);
    public final 19I A0C = Fv4.A0J();
    public final 0Jy A0F = 19H.A00(16396);
    public 5Vl A03 = 5Vl.A01;
    public final fko A0G = new C5987Myo(this, 0);
    public final fko A0H = new 6sB(this, 1);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    public static final void A01(C1796LFo c1796LFo) throws 0S4 {
        ThreadKey threadKey;
        CharSequence charSequenceA00;
        Integer num;
        int i;
        Object[] objArr;
        LithoView lithoView = c1796LFo.A08;
        if (lithoView == null || (threadKey = c1796LFo.A09) == null) {
            return;
        }
        String strA00 = c1796LFo.A0A;
        if (strA00 == null) {
            FbUserSession fbUserSession = c1796LFo.A01;
            if (fbUserSession == null) {
                csz.A0x("museFbUserSession");
                throw 0S4.createAndThrow();
            }
            strA00 = EtG.A00(fbUserSession);
        }
        C2398LbL c2398LbL = c1796LFo.A02;
        if (c2398LbL != null) {
            charSequenceA00 = C5052Mg5.A00.A00(18l.A08(lithoView), c2398LbL.A00, c2398LbL.A01, c2398LbL.A02, ANS.A0W(c1796LFo.A0C).FZ9(2QF.A08));
            if (charSequenceA00 == null) {
                charSequenceA00 = "";
            }
        } else {
            charSequenceA00 = "";
        }
        FbUserSession fbUserSession2 = c1796LFo.A01;
        if (fbUserSession2 == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        0MK r13 = c1796LFo.A0C.A00;
        MigColorScheme migColorSchemeA0V = HqA.A0V(r13);
        4wS r12 = 5kw.A01.A01(c1796LFo.A00, c1796LFo.A03);
        if (c2398LbL != null) {
            String str = c2398LbL.A01;
            AlL alL = c2398LbL.A00;
            if ("composer_disabled_bot".equals(str)) {
                num = 0Rv.A0C;
            } else if (alL == AlL.A02) {
                num = 0Rv.A01;
            } else {
                num = 0Rv.A00;
            }
        } else {
            num = 0Rv.A00;
        }
        NIU niuA14 = AbstractC1600L6t.A14(c1796LFo, 2);
        if (charSequenceA00.length() == 0) {
            i = 2132032906;
            objArr = new Object[]{strA00};
        } else {
            i = 2132032907;
            objArr = new Object[]{strA00, charSequenceA00};
        }
        String string = c1796LFo.getString(i, objArr);
        UserKey userKeyA01 = UserKey.A01(String.valueOf(threadKey.A02));
        MigColorScheme migColorSchemeA0V2 = HqA.A0V(r13);
        FbUserSession fbUserSession3 = c1796LFo.A01;
        if (fbUserSession3 == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        2sW r19 = 2sV.A0E;
        20X r5 = 1Rt.A02;
        1Rt r17 = Fv8.A0P(r5, 72.0f);
        2qm r21 = 2qm.A09;
        3HB r14 = new 3HB(fbUserSession3, (5nA) null, r17, (5bq) null, r19, (2sZ) null, r21, r21, 2sY.A05, migColorSchemeA0V2, userKeyA01, (PicSquare) null, (5WY) null, (Long) null, strA00, (String) null, (int[]) null, 0, false, false, false);
        L7W l7w = C3447LtD.A0B;
        csz.A0q(migColorSchemeA0V, 1);
        C3447LtD c3447LtD = new C3447LtD();
        c3447LtD.A00 = fbUserSession2;
        c3447LtD.A04 = migColorSchemeA0V;
        c3447LtD.A08 = strA00;
        c3447LtD.A03 = r12;
        c3447LtD.A06 = charSequenceA00;
        c3447LtD.A07 = num;
        c3447LtD.A01 = r14;
        c3447LtD.A09 = niuA14;
        c3447LtD.A05 = string;
        c3447LtD.A02 = r5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(c3447LtD);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(C1796LFo c1796LFo, ThreadKey threadKey) throws 0S4 {
        c1796LFo.A09 = threadKey;
        gPv gpv = c1796LFo.A04;
        if (gpv != null) {
            gpv.FVH(c1796LFo.A0G);
        }
        19I.A0H(c1796LFo.A0B);
        FbUserSession fbUserSession = c1796LFo.A01;
        if (fbUserSession == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        gPv gpv2 = new gPv(fbUserSession, threadKey.A12());
        c1796LFo.A04 = gpv2;
        gpv2.A8v(c1796LFo.A0G);
        gpv2.FXr(3);
        9Qu r1 = c1796LFo.A05;
        if (r1 != null) {
            r1.FVH(c1796LFo.A0H);
        }
        c1796LFo.A05 = null;
        MailboxThreadSourceKey mailboxThreadSourceKey = c1796LFo.A06;
        if (mailboxThreadSourceKey != null) {
            FbUserSession fbUserSession2 = c1796LFo.A01;
            if (fbUserSession2 == null) {
                csz.A0x("museFbUserSession");
                throw 0S4.createAndThrow();
            }
            9Qu r2 = ((76X) 1DJ.A06(fbUserSession2, 98339)).Abb(mailboxThreadSourceKey);
            c1796LFo.A05 = r2;
            r2.A8v(c1796LFo.A0H);
        }
        FbUserSession fbUserSession3 = c1796LFo.A01;
        if (fbUserSession3 == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        A03(c1796LFo, ((24S) 1DJ.A06(fbUserSession3, 98949)).A07(threadKey));
        4uo r3 = (4uo) 19I.A0F(c1796LFo.A0D);
        Lifecycle lifecycleA0L = AbstractC1600L6t.A0L(c1796LFo);
        CallerContext callerContextA0A = CallerContext.A0A(C1796LFo.class.getName());
        FbUserSession fbUserSession4 = c1796LFo.A01;
        if (fbUserSession4 == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        1JE.A0G(new L8T(c1796LFo, 2), 4uo.A00(lifecycleA0L, fbUserSession4, callerContextA0A, r3, threadKey).A00(), (Executor) c1796LFo.A0F.get());
    }

    public static final void A03(C1796LFo c1796LFo, ThreadSummary threadSummary) {
        String str;
        String str2 = null;
        if (threadSummary != null && (str = threadSummary.A1n) != null && !QJX.A19(str)) {
            str2 = str;
        }
        c1796LFo.A0A = str2;
        if (c1796LFo.A02 == null) {
            c1796LFo.A00 = 5kw.A01.A00(threadSummary);
        }
        A01(c1796LFo);
    }

    public void A1e(Bundle bundle) {
        Parcelable parcelable;
        Parcelable.Creator creator;
        this.A01 = Fv8.A0E(this);
        MailboxThreadSourceKey mailboxThreadSourceKey = null;
        if (bundle != null && (parcelable = (Parcelable) 081.A01(bundle, Parcelable.class, "muse_tab_thread_source_key")) != null) {
            Object objA0z = AbstractC1601L6u.A0z(MailboxThreadSourceKey.class);
            if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                throw AbstractC1603L6w.A0i(MailboxThreadSourceKey.class);
            }
            mailboxThreadSourceKey = (MailboxThreadSourceKey) ((Parcelable) 0Da.A01(creator, parcelable, MailboxThreadSourceKey.class));
        }
        this.A06 = mailboxThreadSourceKey;
    }

    public void Foc(4en r6) {
        FrameLayout frameLayout = this.A07;
        if (frameLayout != null) {
            frameLayout.setPadding(frameLayout.getPaddingLeft(), 0, frameLayout.getPaddingRight(), r6.A00);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-518078113);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setId(2131430571);
        this.A07 = frameLayout;
        LithoView lithoViewA0G = Fv5.A0G(contextRequireContext);
        lithoViewA0G.setClipChildren(false);
        this.A08 = lithoViewA0G;
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setClipChildren(false);
        AbstractC1601L6u.A1K(frameLayout2, frameLayout, -1);
        frameLayout2.addView((View) lithoViewA0G, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -2, 48));
        05s.A08(2036339009, iA02);
        return frameLayout2;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(323034315);
        gPv gpv = this.A04;
        if (gpv != null) {
            gpv.FVH(this.A0G);
        }
        this.A04 = null;
        9Qu r1 = this.A05;
        if (r1 != null) {
            r1.FVH(this.A0H);
        }
        this.A05 = null;
        this.A08 = null;
        this.A07 = null;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        05s.A08(1487323328, iA02);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        LithoView lithoView = this.A08;
        if (lithoView != null) {
            lithoView.A17(!z);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        0Da.A02(bundle, this.A06, "muse_tab_thread_source_key");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Fragment fragmentA0X = getChildFragmentManager().A0X(2131430571);
        ThreadKey threadKey = this.A09;
        if (fragmentA0X != null && threadKey != null) {
            A02(this, threadKey);
            return;
        }
        P7h p7h = (P7h) 19I.A0F(this.A0E);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            csz.A0x("museFbUserSession");
            throw 0S4.createAndThrow();
        }
        p7h.A00(fbUserSession, new FzH(this, 39));
    }
}
