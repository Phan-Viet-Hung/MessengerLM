package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.ui.FbTextView;
import com.facebook.xapp.messaging.aibot.logging.events.OnAINuxInlineDisclosureImpression;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mgh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5083Mgh {
    public int A00;
    public C1725LBs A01;
    public 5Jf A02;
    public final Context A04;
    public final LifecycleOwner A05;
    public final FbUserSession A06;
    public final 0MK A09;
    public final 5mG A0A;
    public final MailboxThreadSourceKey A0B;
    public final 0MK A08 = 18v.A00(98383);
    public final 0V3 A0C = C1629L7w.A02(0Rv.A0C, this, 148);
    public final 0MK A07 = 18w.A00(98828);
    public boolean A03 = true;

    public C5083Mgh(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, 5mG r7, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A04 = context;
        this.A05 = lifecycleOwner;
        this.A0B = mailboxThreadSourceKey;
        this.A06 = fbUserSession;
        this.A0A = r7;
        this.A09 = 1DJ.A01(fbUserSession, 100349);
    }

    public static final void A00(C5083Mgh c5083Mgh, long j) {
        C1725LBs c1725LBs = c5083Mgh.A01;
        if (c1725LBs == null || !c5083Mgh.A03 || c5083Mgh.A00 == 0) {
            return;
        }
        c1725LBs.clearAnimation();
        ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(c5083Mgh.A00, 0);
        valueAnimatorA08.setDuration(250L);
        valueAnimatorA08.setStartDelay(j);
        valueAnimatorA08.addUpdateListener(new C5352Mmw(valueAnimatorA08, c1725LBs, 4));
        valueAnimatorA08.addListener(new C5348Mms(c5083Mgh, c1725LBs, 1));
        0Hq.A00(valueAnimatorA08);
        c5083Mgh.A03 = false;
    }

    public final C1725LBs A01() {
        7HC r0 = (7HC) this.A08.DRE();
        FbUserSession fbUserSession = this.A06;
        if (r0.A0U(fbUserSession)) {
            return null;
        }
        Context context = this.A04;
        C1725LBs c1725LBs = new C1725LBs(context, null, 0);
        FbTextView fbTextView = new FbTextView(context);
        c1725LBs.A00 = fbTextView;
        c1725LBs.addView((View) fbTextView, (ViewGroup.LayoutParams) AbstractC1602L6v.A0Q());
        fbTextView.setGravity(17);
        fbTextView.setMovementMethod(LinkMovementMethod.getInstance());
        fbTextView.setHighlightColor(0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c1725LBs;
        0MK r6 = this.A07;
        GCx gCxA0N = ((5LF) r6.DRE()).A0N(context, fbUserSession, Gqt.A09);
        CharSequence charSequence = gCxA0N.A02;
        if (charSequence == null || charSequence.length() == 0) {
            this.A03 = false;
        } else {
            boolean z = gCxA0N.A04;
            C1725LBs c1725LBs2 = this.A01;
            if (c1725LBs2 != null && charSequence.length() != 0) {
                Resources resources = c1725LBs2.getResources();
                csz.A0a(resources);
                c1725LBs2.setPadding(4al.A02(resources, 16.0f), 4al.A02(resources, 12.0f), 4al.A02(resources, 16.0f), 0);
                c1725LBs2.A00.setText(charSequence);
            }
            C1725LBs c1725LBs3 = this.A01;
            if (c1725LBs3 != null) {
                AbstractC4934Me4.A01(c1725LBs3.A00, fbUserSession, 0Rv.A1G, 0Rv.A0f, false);
            }
            C1725LBs c1725LBs4 = this.A01;
            if (c1725LBs4 != null) {
                c1725LBs4.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC5460MqF(c1725LBs4, this, 0));
            }
            ((5LF) r6.DRE()).FQw(context, fbUserSession, 3RP.A00, CaQ.A0U, z);
            this.A0A.FOQ(OnAINuxInlineDisclosureImpression.A00);
        }
        this.A02 = 1G9.A05(L8I.A0R(this, null, 47), AbstractC1600L6t.A16(this.A0C));
        return this.A01;
    }
}
