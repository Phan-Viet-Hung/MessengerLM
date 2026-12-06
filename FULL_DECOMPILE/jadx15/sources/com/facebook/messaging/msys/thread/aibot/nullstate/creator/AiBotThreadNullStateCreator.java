package com.facebook.messaging.msys.thread.aibot.nullstate.creator;

import X.001;
import X.02y;
import X.04M;
import X.04s;
import X.08P;
import X.08e;
import X.09k;
import X.0MK;
import X.0Rv;
import X.0SF;
import X.0Uz;
import X.0V3;
import X.18j;
import X.18k;
import X.18l;
import X.18m;
import X.195;
import X.1B2;
import X.1DJ;
import X.1EW;
import X.1EX;
import X.1G9;
import X.1HI;
import X.1PS;
import X.1Pk;
import X.1gz;
import X.1hl;
import X.1uG;
import X.1y8;
import X.20b;
import X.2LR;
import X.3NH;
import X.4HW;
import X.4al;
import X.4he;
import X.4li;
import X.4uo;
import X.51U;
import X.5Bx;
import X.5Jf;
import X.5MA;
import X.5Os;
import X.5db;
import X.5k2;
import X.5mG;
import X.62a;
import X.62i;
import X.633;
import X.6eJ;
import X.76X;
import X.7Bs;
import X.7HF;
import X.8f3;
import X.8fL;
import X.8fR;
import X.8fX;
import X.9Qu;
import X.AHY;
import X.ANQ;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1604L6x;
import X.AbstractC4531MTi;
import X.AbstractC4934Me4;
import X.AlP;
import X.BPQ;
import X.BPR;
import X.BPS;
import X.C1731LCa;
import X.C2482Lcq;
import X.C4038M9j;
import X.C4654MYc;
import X.C4707MaJ;
import X.C5112MhC;
import X.C5774MvK;
import X.C5992Myz;
import X.C6608NOf;
import X.C6614NOl;
import X.Dhh;
import X.Fv4;
import X.Fv5;
import X.Fv6;
import X.Fv9;
import X.HqD;
import X.InterfaceC6733NTb;
import X.LCA;
import X.LCY;
import X.LCZ;
import X.LEK;
import X.M1Z;
import X.MYU;
import X.N8W;
import X.N8X;
import X.NAL;
import X.NHY;
import X.NHn;
import X.NIC;
import X.QJK;
import X.QJX;
import X.QJa;
import X.Skh;
import X.ViZ;
import X.ViewOnClickListenerC5443Mpy;
import X.Vkt;
import X.XXG;
import X.Xfe;
import X.Xmd;
import X.cAX;
import X.csz;
import X.d8Z;
import X.fko;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryStart;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsRender;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.resources.ui.FbProgressBar;
import com.facebook.resources.ui.FbTextView;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotComposerExpandUpdateEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotThreadNullStateCreator extends AlP {
    public int A00;
    public Context A01;
    public ViewGroup A02;
    public FrameLayout A03;
    public FbUserSession A04;
    public 0MK A05;
    public 0MK A06;
    public 0MK A07;
    public 0MK A08;
    public 0MK A09;
    public 0MK A0A;
    public 0MK A0B;
    public 0MK A0C;
    public 0MK A0D;
    public 0MK A0E;
    public 0MK A0F;
    public 0MK A0G;
    public 0MK A0H;
    public 0MK A0I;
    public 0MK A0J;
    public 0MK A0K;
    public ThreadKey A0L;
    public 6eJ A0M;
    public LCZ A0N;
    public C1731LCa A0O;
    public LCY A0P;
    public ThreadViewAiBotParamsMetadata A0Q;
    public 62a A0R;
    public fko A0S;
    public 5mG A0T;
    public MailboxThreadSourceKey A0U;
    public 5Os A0V;
    public Integer A0W;
    public String A0X;
    public String A0Y;
    public List A0Z;
    public List A0a;
    public 0V3 A0b;
    public 5Jf A0c;
    public 5Jf A0d;
    public boolean A0e;
    public boolean A0f;
    public 9Qu A0g;

    public static FbUserSession A00(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        aiBotThreadNullStateCreator.A05.DRE();
        return aiBotThreadNullStateCreator.A04;
    }

    public static Xfe A01(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        return (Xfe) aiBotThreadNullStateCreator.A0J.DRE();
    }

    public static 5k2 A02(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        aiBotThreadNullStateCreator.A0C.DRE();
        return 1B2.A09();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final Object A03(AiBotThreadNullStateCreator aiBotThreadNullStateCreator, String str, 5Bx r14) {
        boolean z;
        cAX cax;
        boolean z2;
        String str2;
        String strA0x;
        if (r14 instanceof cAX) {
            z = ((cAX) r14).$t == 3;
        }
        if (z) {
            cax = (cAX) r14;
            int i = cax.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                cax.A00 = i - Integer.MIN_VALUE;
            } else {
                cax = new cAX(aiBotThreadNullStateCreator, r14, 3);
            }
        } else {
            cax = new cAX(aiBotThreadNullStateCreator, r14, 3);
        }
        Object objA00 = cax.A04;
        1HI r7 = 1HI.A02;
        int i2 = cax.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                Long lA1S = Skh.A1S(str);
                if (lA1S != null) {
                    long jLongValue = lA1S.longValue();
                    633 r1 = ((4uo) 18k.A0n(aiBotThreadNullStateCreator.A0H)).A02(aiBotThreadNullStateCreator.A04, CallerContext.A0A("AiBotThreadNullStateCreator"), ThreadKey.A0C(jLongValue));
                    r1.A02 = false;
                    cax.A02 = null;
                    cax.A03 = null;
                    cax.A01 = jLongValue;
                    cax.A00 = 1;
                    objA00 = 4li.A00(r1.A00(), cax);
                    if (objA00 == r7) {
                        return r7;
                    }
                }
                return aiBotThreadNullStateCreator.A04();
            }
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
            ThreadSummary threadSummary = (ThreadSummary) objA00;
            String str3 = threadSummary.A1v;
            if (str3 != null) {
                z2 = str3.length() == 0;
            }
            ParticipantInfo participantInfo = threadSummary.A0a;
            if (z2) {
                aiBotThreadNullStateCreator.A0C.DRE();
                String strA01 = MobileConfigUnsafeContext.A01(18l.A0N(aiBotThreadNullStateCreator.A04, 0), 1189805266408900079L);
                if (strA01 == null || strA01.length() == 0) {
                    strA01 = null;
                }
                if (strA01 == null) {
                    strA01 = aiBotThreadNullStateCreator.A01.getString(2132037932);
                }
                String strA02 = MobileConfigUnsafeContext.A01(A02(aiBotThreadNullStateCreator), 1189805266409883126L);
                if (strA02 == null || strA02.length() == 0) {
                    strA02 = null;
                }
                if (strA02 == null) {
                    strA02 = aiBotThreadNullStateCreator.A01.getString(2132037933);
                }
                return Collections.singletonList(new C2482Lcq(null, "static_empty_chat", "✍️", strA02, AbstractC1604L6x.A0i(strA02, strA01), strA01));
            }
            if (participantInfo != null) {
                String str4 = participantInfo.A0F.id;
                FbUserSession fbUserSession = aiBotThreadNullStateCreator.A04;
                if (!Fv5.A1b(fbUserSession, str4) && (str2 = participantInfo.A09.A00) != null && str2.length() != 0) {
                    aiBotThreadNullStateCreator.A0C.DRE();
                    String strA03 = MobileConfigUnsafeContext.A01(18l.A0N(fbUserSession, 0), 1189805266409096690L);
                    if (strA03 == null || strA03.length() == 0) {
                        strA03 = null;
                    }
                    if (strA03 == null) {
                        strA03 = aiBotThreadNullStateCreator.A01.getString(2132037943);
                    }
                    String strA04 = MobileConfigUnsafeContext.A01(A02(aiBotThreadNullStateCreator), 1189805266410014200L);
                    if (strA04 == null || strA04.length() == 0) {
                        strA04 = null;
                    }
                    if (strA04 == null) {
                        strA04 = aiBotThreadNullStateCreator.A01.getString(2132037944);
                    }
                    String strA05 = MobileConfigUnsafeContext.A01(A02(aiBotThreadNullStateCreator), 1189805266408965616L);
                    if (strA05 == null || strA05.length() == 0) {
                        strA05 = null;
                    }
                    if (strA05 == null || (strA0x = StringFormatUtil.formatStrLocaleSafe(strA05, str2)) == null) {
                        strA0x = 4HW.A0x(aiBotThreadNullStateCreator.A01, str2, 2132037940);
                    }
                    String strA06 = MobileConfigUnsafeContext.A01(A02(aiBotThreadNullStateCreator), 1189805266409948663L);
                    if (strA06 == null || strA06.length() == 0) {
                        strA06 = null;
                    }
                    if (strA06 == null) {
                        strA06 = aiBotThreadNullStateCreator.A01.getString(2132037942);
                    }
                    return Arrays.asList(new C2482Lcq(null, "static_summarize", "🕐", strA04, AbstractC1604L6x.A0i(strA04, strA03), strA03), new C2482Lcq(null, "static_reply", "✍️", strA06, AbstractC1604L6x.A0i(strA06, strA0x), strA0x));
                }
            }
            return aiBotThreadNullStateCreator.A04();
        } catch (Exception unused) {
            return aiBotThreadNullStateCreator.A04();
        }
    }

    private final List A04() {
        this.A0C.DRE();
        String strA01 = MobileConfigUnsafeContext.A01(18l.A0N(this.A04, 0), 1189805266409096690L);
        if (strA01 == null || strA01.length() == 0) {
            strA01 = this.A01.getString(2132037943);
        }
        String strA02 = MobileConfigUnsafeContext.A01(A02(this), 1189805266410014200L);
        if (strA02 == null || strA02.length() == 0) {
            strA02 = this.A01.getString(2132037944);
        }
        String strA03 = MobileConfigUnsafeContext.A01(A02(this), 1189805266409031153L);
        if (strA03 == null || strA03.length() == 0) {
            strA03 = this.A01.getString(2132037941);
        }
        String strA04 = MobileConfigUnsafeContext.A01(A02(this), 1189805266409948663L);
        if (strA04 == null || strA04.length() == 0) {
            strA04 = this.A01.getString(2132037942);
        }
        String strA0e = QJX.A0e(0SF.A0b(strA02, " "), strA01);
        String str = null;
        if (!strA01.equals(strA0e)) {
            str = strA0e;
        }
        return Arrays.asList(new C2482Lcq(null, "static_summarize", "🕐", strA02, str, strA01), new C2482Lcq(null, "static_reply", "✍️", strA04, AbstractC1604L6x.A0i(strA04, strA03), strA03));
    }

    private final void A05() {
        String str;
        5Jf r0 = this.A0c;
        if ((r0 == null || !r0.Dta()) && (str = this.A0Q.A0G) != null) {
            this.A0C.DRE();
            String strA01 = MobileConfigUnsafeContext.A01(18k.A0Z(this.A04), 1189805266409227764L);
            if (strA01 == null || strA01.length() == 0) {
                strA01 = null;
            }
            this.A0X = strA01;
            String strA02 = MobileConfigUnsafeContext.A01(A02(this), 1189805266409293301L);
            if (strA02 == null || strA02.length() == 0) {
                strA02 = null;
            }
            this.A0Y = strA02;
            this.A0C.DRE();
            int iA09 = 18k.A09(1B2.A09(), 36602286826199239L);
            this.A00 = iA09;
            LCY lcy = this.A0P;
            if (lcy != null) {
                lcy.A0P(true, iA09);
            }
            A07(this, false);
            this.A0c = 1G9.A04(1EX.A03(1EW.A05), new NHn(this, str, null, iA09), AbstractC1600L6t.A16(((AlP) this).A09));
        }
    }

    public static final void A06(AiBotThreadNullStateCreator aiBotThreadNullStateCreator, boolean z) {
        5db r2 = ((5MA) aiBotThreadNullStateCreator.A0G.DRE()).A00(aiBotThreadNullStateCreator.A0L).A01;
        3NH r1 = new 3NH();
        r1.A00 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A00(r1);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.LCY, android.view.View] */
    public static final void A07(AiBotThreadNullStateCreator aiBotThreadNullStateCreator, boolean z) {
        if (!A0A(aiBotThreadNullStateCreator)) {
            C1731LCa c1731LCa = aiBotThreadNullStateCreator.A0O;
            if (c1731LCa != null) {
                c1731LCa.A0Q(aiBotThreadNullStateCreator.A0a);
                ThreadKey threadKey = aiBotThreadNullStateCreator.A0L;
                int size = aiBotThreadNullStateCreator.A0a.size();
                csz.A0n(threadKey);
                AIBotSuggestedPromptsRender aIBotSuggestedPromptsRender = new AIBotSuggestedPromptsRender(18l.A03(threadKey));
                aIBotSuggestedPromptsRender.A01 = threadKey;
                aIBotSuggestedPromptsRender.A00 = size;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2LR.A02((51U) null, aIBotSuggestedPromptsRender);
                return;
            }
            return;
        }
        ?? r3 = aiBotThreadNullStateCreator.A0P;
        if (r3 != 0) {
            String str = aiBotThreadNullStateCreator.A0X;
            String str2 = aiBotThreadNullStateCreator.A0Y;
            List list = aiBotThreadNullStateCreator.A0Z;
            csz.A0f(list);
            r3.A06 = str;
            r3.A05 = str2;
            r3.A07 = list;
            LCY.A00(r3);
            if (r3.getVisibility() != 0) {
                r3.setVisibility(0);
                r3.animate().alpha(1.0f).setDuration(150L).start();
            }
            if (z) {
                A01(aiBotThreadNullStateCreator).A07();
                ((XXG) 195.A02(148536)).A01((Boolean) null, (String) null, false, true);
                ThreadKey threadKey2 = aiBotThreadNullStateCreator.A0L;
                int size2 = aiBotThreadNullStateCreator.A0Z.size();
                csz.A0n(threadKey2);
                AIBotSuggestedPromptsRender aIBotSuggestedPromptsRender2 = new AIBotSuggestedPromptsRender(18l.A03(threadKey2));
                aIBotSuggestedPromptsRender2.A01 = threadKey2;
                aIBotSuggestedPromptsRender2.A00 = size2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2LR.A02((51U) null, aIBotSuggestedPromptsRender2);
            }
        }
    }

    private final boolean A08() {
        if (this.A0Q.A09 != 0Rv.A0Y) {
            return false;
        }
        FbUserSession fbUserSessionA00 = A00(this);
        long jA12 = this.A0L.A12();
        csz.A0n(fbUserSessionA00);
        return 1y8.A08(jA12);
    }

    private final boolean A09() {
        if (this.A0Q.A00 == 7HF.A1B && this.A0L.A1k()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = A00(this);
        return 1y8.A0F(fbUserSessionA00) && !((1y8) this.A05.DRE()).A0h(fbUserSessionA00);
    }

    public static final boolean A0A(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        return ((1hl) aiBotThreadNullStateCreator.A0C.DRE()).A05(aiBotThreadNullStateCreator.A04) && aiBotThreadNullStateCreator.A0Q.A00 == 7HF.A1A;
    }

    public void A0U() {
        Integer numValueOf;
        super.A0U();
        if (A0A(this)) {
            A05();
            return;
        }
        if (A08() || !18k.A1Y(18k.A0Z(A00(this)), 36316856200015159L)) {
            5Jf r0 = this.A0c;
            if (r0 == null || !r0.Dta()) {
                ThreadKey threadKey = this.A0L;
                csz.A0n(threadKey);
                AIBotSuggestedPromptsQueryStart aIBotSuggestedPromptsQueryStart = new AIBotSuggestedPromptsQueryStart(18l.A03(threadKey));
                aIBotSuggestedPromptsQueryStart.A00 = threadKey;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2LR.A02((51U) null, aIBotSuggestedPromptsQueryStart);
                this.A0c = 1G9.A04(1EX.A03(1EW.A05), new NIC(this, null, 19), AbstractC1600L6t.A16(((AlP) this).A09));
                return;
            }
            return;
        }
        5Jf r1 = this.A0c;
        if (r1 == null || !r1.Dta()) {
            if (18k.A1Y(18l.A0M(A00(this)), 72342238700644816L)) {
                int iA09 = 18k.A09(AbstractC1600L6t.A0U(this.A05), 72623713679443703L);
                if (iA09 < 5) {
                    iA09 = 5;
                }
                numValueOf = Integer.valueOf(iA09);
            } else {
                numValueOf = null;
            }
            this.A0c = 1G9.A04(1EX.A03(1EW.A05), new NIC(numValueOf, this, (5Bx) null, 18), AbstractC1600L6t.A16(((AlP) this).A09));
        }
        if (1y8.A0F(A00(this))) {
            this.A0d = 1G9.A04(1EX.A03(1EW.A05), new NHY(this, Fv6.A16(this.A0d)), AbstractC1600L6t.A16(((AlP) this).A09));
        }
    }

    public void A0V() {
        if (A0A(this)) {
            1hl r1 = (1hl) this.A0C.DRE();
            csz.A0q(this.A04, 0);
            if (r1.A01() && 18k.A1Y(1B2.A09(), 36320811849302460L)) {
                5Jf r0 = this.A0c;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                this.A0c = null;
                this.A0Z = QJa.A00;
                this.A00 = 0;
                this.A0e = false;
                this.A0X = null;
                this.A0Y = null;
                LCA lca = ((AlP) this).A01;
                if (lca != null) {
                    LCA.A06(lca, true, false, false);
                }
                A05();
            }
        }
    }

    public void A0W() {
        C1731LCa c1731LCa;
        super.A0W();
        LCA lca = ((AlP) this).A01;
        if (lca == null || !lca.A0I || (c1731LCa = this.A0O) == null) {
            return;
        }
        c1731LCa.A09 = false;
        C1731LCa.A03(c1731LCa);
    }

    public void A0X() {
        if (this.A03 != null) {
            NestedScrollView nestedScrollView = this.A0N;
            if (nestedScrollView != null) {
                nestedScrollView.setVisibility(0);
            }
            ViewGroup viewGroup = this.A02;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else {
            super.A0X();
        }
        62a r3 = this.A0R;
        AiBotComposerExpandUpdateEvent aiBotComposerExpandUpdateEvent = new AiBotComposerExpandUpdateEvent();
        aiBotComposerExpandUpdateEvent.A00 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r3.AmZ(aiBotComposerExpandUpdateEvent);
        A06(this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.LCa, android.view.View] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.LCa, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.LCZ, android.view.View, android.view.ViewGroup, androidx.core.widget.NestedScrollView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.LCY, android.view.View, android.view.ViewGroup, androidx.core.widget.NestedScrollView] */
    public FrameLayout A0Y(ViewGroup viewGroup) {
        Integer num;
        4he r9;
        C4654MYc c4654MYc;
        boolean z;
        float fBXy;
        C5774MvK c5774MvK;
        boolean zA0z;
        C1731LCa c1731LCa;
        FrameLayout frameLayout;
        csz.A0q(viewGroup, 0);
        FrameLayout frameLayout2 = ((AlP) this).A01;
        if (frameLayout2 != null || (frameLayout2 = this.A03) != null) {
            return frameLayout2;
        }
        boolean z2 = true;
        if (A0A(this)) {
            Context context = this.A01;
            float f = NestedScrollView.A0T;
            csz.A0q(context, 0);
            ?? lcy = new LCY(context, null, 0);
            FrameLayout frameLayout3 = new FrameLayout(context);
            lcy.A01 = frameLayout3;
            lcy.A07 = QJa.A00;
            lcy.A08 = C6608NOf.A01(116);
            lcy.A0A = true;
            1PS r8 = new 1PS(context, (1uG) null, (1Pk) null);
            lcy.A02 = r8;
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            lcy.A04 = migColorSchemeA0H;
            Dhh.A14((View) lcy, migColorSchemeA0H.FZ9(1gz.A0H));
            lcy.setAlpha(0.0f);
            lcy.setVisibility(8);
            09k r4 = 04s.A00(r8.A03.A01);
            r4.A03(false);
            04s r5 = r4.A00;
            20b r6 = new 20b(r8);
            r6.A01(r5);
            ComponentTree componentTreeA00 = r6.A00();
            LithoView lithoView = new LithoView(r8, (AttributeSet) null);
            lithoView.A13(componentTreeA00);
            lcy.A03 = lithoView;
            if (true != ((NestedScrollView) lcy).A0C) {
                ((NestedScrollView) lcy).A0C = true;
                lcy.requestLayout();
            }
            frameLayout3.addView((View) lithoView, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -2, 16));
            AbstractC1601L6u.A1K(lcy, frameLayout3, -1);
            LCY.A00(lcy);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC1601L6u.A1H(lcy, -1);
            lcy.A08 = C6614NOl.A03(this, 159);
            LCY.A00(lcy);
            lcy.A09 = C6614NOl.A03(this, 160);
            LCY.A00(lcy);
            this.A0P = lcy;
            5Jf r7 = this.A0c;
            lcy.A0P(r7 != null ? r7.Dta() : true, this.A00);
        } else {
            if (A08()) {
                ?? c1731LCa2 = new C1731LCa(this.A04, this.A01);
                AbstractC1601L6u.A1H(c1731LCa2, -1);
                r9 = (4he) this.A0K.DRE();
                csz.A0a(r9);
                c4654MYc = (C4654MYc) this.A0A.DRE();
                csz.A0a(c4654MYc);
                z = this.A0f;
                0MK r10 = c1731LCa2.A0N.A00;
                r10.get();
                FbUserSession fbUserSession = c1731LCa2.A0M;
                r10.get();
                fBXy = (float) 18l.A0N(fbUserSession, 0).BXy(37161281117684179L);
                c5774MvK = new C5774MvK(this);
                zA0z = ((1y8) r10.get()).A0z(fbUserSession, this.A0L, true);
                num = this.A0W;
                c1731LCa = c1731LCa2;
            } else {
                FbUserSession fbUserSessionA00 = A00(this);
                if (18k.A1Y(18l.A0N(fbUserSessionA00, 0), 36316856200015159L)) {
                    Context context2 = this.A01;
                    float f2 = NestedScrollView.A0T;
                    csz.A0q(context2, 0);
                    ?? lcz = new LCZ(context2, null, 0);
                    FrameLayout frameLayout4 = new FrameLayout(context2);
                    lcz.A01 = frameLayout4;
                    lcz.A04 = Fv4.A0G();
                    lcz.A0E = new C5112MhC(C4038M9j.A00, QJa.A00);
                    lcz.A0J = true;
                    lcz.A0L = true;
                    lcz.A0A = new C5992Myz(lcz);
                    lcz.A09 = new C4707MaJ();
                    lcz.A06 = new 62i();
                    lcz.addView(frameLayout4, new FrameLayout.LayoutParams(-1, -2));
                    View viewInflate = LayoutInflater.from(context2).inflate(2132803880, (ViewGroup) lcz, false);
                    csz.A0a(viewInflate);
                    lcz.A00 = viewInflate;
                    lcz.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, 7Bs.A0D(context2).heightPixels));
                    frameLayout4.addView(viewInflate);
                    FbTextView fbTextViewFindViewById = viewInflate.findViewById(2131427526);
                    csz.A0a(fbTextViewFindViewById);
                    lcz.A0C = fbTextViewFindViewById;
                    lcz.A0B = viewInflate.findViewById(2131432058);
                    LithoView lithoViewFindViewById = viewInflate.findViewById(2131428599);
                    csz.A0a(lithoViewFindViewById);
                    LithoView lithoView2 = lithoViewFindViewById;
                    lcz.A05 = lithoView2;
                    Fv9.A1D(ComponentTree.A05(lithoView2.A0B), lithoView2);
                    ViewOnClickListenerC5443Mpy.A00(viewInflate, lcz, 14);
                    lcz.A02 = new LEK(lcz, 2);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC1601L6u.A1H(lcz, -1);
                    C5774MvK c5774MvK2 = new C5774MvK(this);
                    lcz.A03 = fbUserSessionA00;
                    lcz.A07 = c5774MvK2;
                    lcz.A0D = AbstractC4531MTi.A00(fbUserSessionA00, null);
                    boolean zA01 = lcz.A09.A01();
                    FbTextView fbTextView = lcz.A0C;
                    if (zA01) {
                        fbTextView.setVisibility(8);
                    } else {
                        AbstractC4934Me4.A01(fbTextView, fbUserSessionA00, 0Rv.A1G, 0Rv.A0f, false);
                    }
                    if (A09()) {
                        lcz.A0L = false;
                        lcz.A0C.setVisibility(8);
                        FbProgressBar fbProgressBar = lcz.A0B;
                        if (fbProgressBar != null) {
                            fbProgressBar.setVisibility(8);
                        }
                    }
                    this.A0N = lcz;
                } else {
                    num = null;
                    ?? c1731LCa3 = new C1731LCa(fbUserSessionA00, this.A01);
                    AbstractC1601L6u.A1H(c1731LCa3, -1);
                    r9 = (4he) this.A0K.DRE();
                    csz.A0a(r9);
                    c4654MYc = (C4654MYc) this.A0A.DRE();
                    csz.A0a(c4654MYc);
                    z = this.A0f;
                    0MK r11 = c1731LCa3.A0N.A00;
                    r11.get();
                    FbUserSession fbUserSession2 = c1731LCa3.A0M;
                    r11.get();
                    fBXy = (float) 18l.A0N(fbUserSession2, 0).BXy(37161281117684179L);
                    c5774MvK = new C5774MvK(this);
                    zA0z = ((1y8) r11.get()).A0z(fbUserSession2, this.A0L, true);
                    c1731LCa = c1731LCa3;
                }
            }
            C1731LCa.A00(r9, c4654MYc, c5774MvK, c1731LCa, num, fBXy, z, zA0z);
            this.A0O = c1731LCa;
        }
        A0a();
        A07(this, false);
        NestedScrollView nestedScrollView = this.A0P;
        if (nestedScrollView == null && (nestedScrollView = this.A0N) == null) {
            nestedScrollView = this.A0O;
        }
        csz.A0t(nestedScrollView, 18j.A00(2));
        if (this.A0N == null || !A09()) {
            FbUserSession fbUserSession3 = this.A04;
            Context context3 = this.A01;
            csz.A0q(fbUserSession3, 0);
            csz.A0q(context3, 1);
            LCA lca = new LCA(context3, null, 0);
            lca.A0A = fbUserSession3;
            lca.A07 = new 08P();
            lca.A06 = new 08e(lca);
            BPS bpsA00 = new BPR(new BPQ(Choreographer.getInstance())).A00();
            bpsA00.A06 = true;
            bpsA00.A0D.add(new M1Z(lca, 2));
            lca.A0C = bpsA00;
            lca.A01 = 4al.A02(18l.A0A(context3), 120.0f);
            lca.A0J = true;
            lca.A0K = true;
            Float fA0i = ANR.A0i();
            lca.A0E = new 02y(fA0i, fA0i);
            lca.A0D = 0Uz.A00(0Rv.A0C, new QJK(lca, 97));
            lca.getViewTreeObserver().addOnDrawListener((ViewTreeObserver.OnDrawListener) lca.A0D.getValue());
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean z3 = ((AlP) this).A0A;
            if (z3) {
                lca.addView(nestedScrollView);
                lca.addView(viewGroup);
            } else {
                lca.addView(viewGroup);
                lca.addView(nestedScrollView);
            }
            this.A05.DRE();
            lca.A0B = new MYU(this);
            lca.A01 = 4al.A02(18l.A0A(lca.getContext()), 120.0f);
            LCA.A06(lca, z3, false, true);
            A06(this, z3);
            C1731LCa c1731LCa4 = this.A0O;
            if (c1731LCa4 != null) {
                c1731LCa4.A0R(z3);
            }
            LCZ lcz2 = this.A0N;
            if (lcz2 != null) {
                lcz2.A0P(z3);
            }
            N8X n8x = new N8X(this);
            if (lca.isLaidOut()) {
                n8x.run();
            } else {
                lca.addOnLayoutChangeListener(new Xmd(lca, n8x, 5));
            }
            if (this.A0N == null && this.A0P == null) {
                z2 = false;
            }
            lca.A0F = z2;
            if (A0A(this)) {
                1hl r12 = (1hl) this.A0C.DRE();
                csz.A0q(this.A04, 0);
                lca.A0J = r12.A01() ? HqD.A1X(1B2.A09(), 36320811849367997L) : false;
                lca.A0K = ((1hl) this.A0C.DRE()).A01() ? HqD.A1X(1B2.A09(), 36320811849433534L) : false;
            } else if (A08()) {
                lca.A0K = false;
            }
            ((AlP) this).A01 = lca;
            frameLayout = lca;
            if (z3) {
                frameLayout = lca;
                if (A08()) {
                    9Qu r2 = ((76X) 1DJ.A04(this.A04, 98339)).Abb(this.A0U);
                    r2.A8v(this.A0S);
                    this.A0g = r2;
                    return lca;
                }
            }
        } else {
            this.A02 = viewGroup;
            FrameLayout frameLayout5 = new FrameLayout(this.A01);
            frameLayout5.addView(nestedScrollView);
            frameLayout5.addView(viewGroup);
            boolean z4 = ((AlP) this).A0A;
            if (z4) {
                viewGroup.setVisibility(8);
            } else {
                nestedScrollView.setVisibility(8);
            }
            this.A03 = frameLayout5;
            A06(this, z4);
            if (z4) {
                62a r13 = this.A0R;
                AiBotComposerExpandUpdateEvent aiBotComposerExpandUpdateEvent = new AiBotComposerExpandUpdateEvent();
                aiBotComposerExpandUpdateEvent.A00 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r13.AmZ(aiBotComposerExpandUpdateEvent);
            }
            frameLayout = frameLayout5;
            if (this.A0f) {
                N8W n8w = new N8W(this);
                if (frameLayout5.isLaidOut()) {
                    n8w.run();
                    return frameLayout5;
                }
                frameLayout5.addOnLayoutChangeListener(new Xmd(frameLayout5, n8w, 5));
                return frameLayout5;
            }
        }
        return frameLayout;
    }

    public void A0Z() {
        9Qu r1 = this.A0g;
        if (r1 != null) {
            r1.FVH(this.A0S);
        }
        this.A0g = null;
        super.A0Z();
        A06(this, false);
        5Jf r0 = this.A0c;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0c = null;
        5Jf r2 = this.A0d;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
        this.A0d = null;
        C1731LCa c1731LCa = this.A0O;
        if (c1731LCa != null) {
            FbUserSession fbUserSession = c1731LCa.A0M;
            if (18k.A1Y(1B2.A09(), 36318638593554052L)) {
                c1731LCa.A0P();
            }
            c1731LCa.A06 = null;
            C4654MYc c4654MYc = c1731LCa.A05;
            if (c4654MYc != null) {
                csz.A0q(fbUserSession, 0);
                c4654MYc.A00 = null;
                if (18k.A1Y(1B2.A09(), 36318638593619589L)) {
                    c4654MYc.A01 = null;
                }
            }
            c1731LCa.A05 = null;
        }
        LCZ lcz = this.A0N;
        if (lcz != null) {
            lcz.A07 = null;
        }
        this.A03 = null;
        this.A02 = null;
    }

    public void A0a() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        NestedScrollView nestedScrollView = this.A0O;
        if (nestedScrollView != null) {
            Uri uri = ((AlP) this).A00;
            Integer num = ((AlP) this).A02;
            if (num != null && (iIntValue3 = num.intValue()) != 0) {
                Dhh.A14(nestedScrollView, iIntValue3);
            }
            if (uri != null) {
                Drawable drawableAcV = 8fL.A01().AcV();
                8fX r2 = 8fL.A03();
                Resources resources = nestedScrollView.getResources();
                csz.A0a(resources);
                8fR r10 = r2.A05(resources, 8f3.A03(uri, (Map) null));
                Vkt vktA01 = 8fL.A01();
                csz.A0t(drawableAcV, ANQ.A00(1));
                vktA01.Aoh((Rect) null, (ContextChain) null, (ViZ) null, (AHY) drawableAcV, r10, (InterfaceC6733NTb) null, CallerContext.A0A("AiBotNullStateView"));
                nestedScrollView.setBackground(drawableAcV);
            }
        }
        NestedScrollView nestedScrollView2 = this.A0N;
        if (nestedScrollView2 != null) {
            Uri uri2 = ((AlP) this).A00;
            Integer num2 = ((AlP) this).A02;
            if (num2 != null && (iIntValue2 = num2.intValue()) != 0) {
                Dhh.A14(nestedScrollView2, iIntValue2);
            }
            if (uri2 != null) {
                Drawable drawableAcV2 = 8fL.A01().AcV();
                8fX r3 = 8fL.A03();
                Resources resources2 = nestedScrollView2.getResources();
                csz.A0a(resources2);
                8fR r11 = r3.A05(resources2, 8f3.A03(uri2, (Map) null));
                Vkt vktA02 = 8fL.A01();
                csz.A0t(drawableAcV2, ANQ.A00(1));
                vktA02.Aoh((Rect) null, (ContextChain) null, (ViZ) null, (AHY) drawableAcV2, r11, (InterfaceC6733NTb) null, CallerContext.A0A("AiBotConversationStarterView"));
                nestedScrollView2.setBackground(drawableAcV2);
            }
        }
        NestedScrollView nestedScrollView3 = this.A0P;
        if (nestedScrollView3 != null) {
            Uri uri3 = ((AlP) this).A00;
            Integer num3 = ((AlP) this).A02;
            if (num3 != null && (iIntValue = num3.intValue()) != 0) {
                Dhh.A14(nestedScrollView3, iIntValue);
            }
            if (uri3 != null) {
                Drawable drawableAcV3 = 8fL.A01().AcV();
                8fX r4 = 8fL.A03();
                Resources resources3 = nestedScrollView3.getResources();
                csz.A0a(resources3);
                8fR r12 = r4.A05(resources3, 8f3.A03(uri3, (Map) null));
                Vkt vktA03 = 8fL.A01();
                csz.A0t(drawableAcV3, ANQ.A00(1));
                vktA03.Aoh((Rect) null, (ContextChain) null, (ViZ) null, (AHY) drawableAcV3, r12, (InterfaceC6733NTb) null, CallerContext.A0A("SidechatNullStateView"));
                nestedScrollView3.setBackground(drawableAcV3);
            }
        }
    }

    public void A0b(boolean z) {
        NestedScrollView nestedScrollView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        if (A0A(this)) {
            A01(this).A06 = 0Rv.A0C;
        }
        FrameLayout frameLayout = this.A03;
        boolean zA0A = A0A(this);
        if (frameLayout != null) {
            if (zA0A) {
                this.A0e = true;
                A01(this).A06();
                A01(this).A08();
            }
            NestedScrollView nestedScrollView2 = this.A0N;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setVisibility(8);
            }
            ViewGroup viewGroup = this.A02;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            62a r2 = this.A0R;
            AiBotComposerExpandUpdateEvent aiBotComposerExpandUpdateEvent = new AiBotComposerExpandUpdateEvent();
            aiBotComposerExpandUpdateEvent.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r2.AmZ(aiBotComposerExpandUpdateEvent);
            A06(this, false);
            return;
        }
        if (zA0A && z) {
            1hl r1 = (1hl) this.A0C.DRE();
            csz.A0q(this.A04, 0);
            if (r1.A01() && 18k.A1Y(1B2.A09(), 36320811849564607L)) {
                LCA lca = ((AlP) this).A01;
                if (lca == null || !lca.A0I) {
                    return;
                }
                LCA.A05(lca, false, true);
                lca.A0I = false;
                LCA.A01(lca);
                lca.A0G = false;
                LCA.A04(lca, 02y.A00(Float.valueOf(100.0f), Float.valueOf(0.0f)));
                LCA.A03(lca, (int) LCA.A00(lca));
                lca.A02 = 1;
                if (!lca.A0H) {
                    lca.A0H = true;
                    LCA.A01(lca);
                }
                ViewGroup viewGroup2 = lca.A03;
                if (viewGroup2 == null || (nestedScrollView = lca.A08) == null) {
                    if (lca.A0H) {
                        lca.A0H = false;
                        LCA.A01(lca);
                        return;
                    }
                    return;
                }
                ViewPropertyAnimator viewPropertyAnimator = lca.A05;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator viewPropertyAnimator2 = lca.A04;
                if (viewPropertyAnimator2 != null) {
                    viewPropertyAnimator2.cancel();
                }
                nestedScrollView.setAlpha(1.0f);
                lca.A05 = viewGroup2.animate().setDuration(400L);
                lca.A04 = nestedScrollView.animate().setDuration(400L);
                viewGroup2.setTranslationY(0.0f);
                viewGroup2.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimator3 = lca.A05;
                if (viewPropertyAnimator3 != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimator3.alpha(1.0f)) != null) {
                    viewPropertyAnimatorAlpha2.start();
                }
                ViewPropertyAnimator viewPropertyAnimator4 = lca.A04;
                if (viewPropertyAnimator4 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimator4.alpha(0.0f)) != null) {
                    viewPropertyAnimatorAlpha.start();
                }
                nestedScrollView.postDelayed(new NAL(viewGroup2, lca), 400L);
                return;
            }
        }
        super.A0b(z);
    }

    public void A0c(boolean z) {
        C1731LCa c1731LCa = this.A0O;
        if (c1731LCa != null) {
            c1731LCa.A0D = z;
            if (c1731LCa.A0E) {
                C1731LCa.A02(c1731LCa);
            } else {
                d8Z d8z = c1731LCa.A07;
                if (d8z == null) {
                    throw 001.A0Q("Adapter is not yet initialized! Call initialize() first.");
                }
                boolean z2 = d8z.A04;
                d8z.A04 = z;
                if (z2 != z) {
                    d8z.A07();
                }
            }
        }
        LCZ lcz = this.A0N;
        if (lcz != null) {
            lcz.A0J = z;
            if (lcz.A0H) {
                LCZ.A00(lcz);
            }
        }
    }
}
