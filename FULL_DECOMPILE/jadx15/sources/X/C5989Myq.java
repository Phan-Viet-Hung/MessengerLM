package X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaInvisible;
import com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaVisible;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogShowing;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Myq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5989Myq implements 1L3 {
    public int A00;
    public boolean A01;
    public boolean A02;
    public final Handler A03;
    public final 19I A04;
    public final 19I A05;
    public final 29V A06;
    public final Runnable A07;
    public final java.util.Map A08 = 18k.A13();
    public final FbUserSession A09;
    public final ThreadKey A0A;

    public C5989Myq(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A09 = fbUserSession;
        this.A0A = threadKey;
        this.A05 = 1DJ.A01(fbUserSession, 99743);
        this.A04 = 1DJ.A01(fbUserSession, 131337);
        Handler handlerA07 = 001.A07();
        this.A03 = handlerA07;
        this.A06 = new 29V(handlerA07);
        this.A07 = new N8M(this);
    }

    public static final void A00(EnumC4226MHb enumC4226MHb, MsgrArenaLoggingContext msgrArenaLoggingContext, MYS mys, C5989Myq c5989Myq, Integer num, 1xf r13) {
        if (r13.element) {
            return;
        }
        r13.element = true;
        ((MMS) 19I.A0F(c5989Myq.A04)).A00(null, enumC4226MHb, EnumC4239MHo.XMA_REFRESH_FINISHED, null, MHW.MSGR_THREAD, null, msgrArenaLoggingContext, num, null, null, null, null, mys.A02);
    }

    public static final void A01(MYS mys, C5989Myq c5989Myq, String str) {
        C2553Lec c2553Lec = mys.A00;
        MsgrArenaLoggingContext msgrArenaLoggingContext = new MsgrArenaLoggingContext(null, c2553Lec != null ? c2553Lec.A01 : null);
        String str2 = null;
        ((MMS) 19I.A0F(c5989Myq.A04)).A00(null, null, EnumC4239MHo.XMA_REFRESH_STARTED, null, MHW.MSGR_THREAD, null, msgrArenaLoggingContext, null, null, null, null, null, mys.A02);
        1xf r6 = new 1xf();
        try {
            str2 = str;
            Giy giy = (Giy) 19I.A0F(c5989Myq.A05);
            long jA12 = c5989Myq.A0A.A12();
            5He r2 = ((MailboxFeature) giy).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r2);
            18m.A15(mailboxFutureImpl, r2, new HLq(giy, mailboxFutureImpl, str2, 0, jA12), false);
            mailboxFutureImpl.A9g(new C5800Mvk(msgrArenaLoggingContext, mys, c5989Myq, r6, 0));
            mailboxFutureImpl.A7Y(new C5800Mvk(msgrArenaLoggingContext, mys, c5989Myq, r6, 1), new fQz(c5989Myq, 3));
        } catch (Exception e) {
            A00(EnumC4226MHb.FAILED, msgrArenaLoggingContext, mys, c5989Myq, 0Rv.A15, r6);
            0sS.A0Q("ArenaMarketXmaRefresh", e, "Arena market XMA refresh failed for message %s", new Object[]{str2});
        }
    }

    public static final void A02(C5989Myq c5989Myq) {
        if (c5989Myq.A02 && c5989Myq.A00 == 0) {
            Iterator itA17 = 001.A17(c5989Myq.A08);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                A01((MYS) entryA1A.getValue(), c5989Myq, 001.A0p(entryA1A));
            }
            A03(c5989Myq);
        }
    }

    public static final void A03(C5989Myq c5989Myq) {
        if (c5989Myq.A01 || !c5989Myq.A02 || c5989Myq.A00 != 0 || c5989Myq.A08.isEmpty()) {
            return;
        }
        c5989Myq.A01 = true;
        c5989Myq.A03.postDelayed(c5989Myq.A07, 10000L);
    }

    public static final void A04(C5989Myq c5989Myq) {
        if (c5989Myq.A01) {
            c5989Myq.A01 = false;
            c5989Myq.A03.removeCallbacks(c5989Myq.A07);
        }
    }

    public String DKz() {
        return "ArenaMarketXmaRefreshEventHandler";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void DtC(5JK r5, String str) {
        29V r2;
        Runnable nbu;
        csz.A0n(r5);
        csz.A0o(str);
        switch (str.hashCode()) {
            case -2107100833:
                if (str.equals("com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaVisible")) {
                    OnArenaMarketXmaVisible onArenaMarketXmaVisible = (OnArenaMarketXmaVisible) r5;
                    AZ7 az7 = onArenaMarketXmaVisible.A00;
                    String str2 = ((4w8) az7).A08;
                    C2553Lec c2553Lec = (C2553Lec) az7.CHL(5Lv.A00);
                    r2 = this.A06;
                    nbu = new NBU(this, c2553Lec, onArenaMarketXmaVisible, str2);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case -1464960678:
                if (str.equals("com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaInvisible")) {
                    OnArenaMarketXmaInvisible onArenaMarketXmaInvisible = (OnArenaMarketXmaInvisible) r5;
                    String str3 = ((4w8) onArenaMarketXmaInvisible.A00).A08;
                    r2 = this.A06;
                    nbu = new NBA(this, onArenaMarketXmaInvisible, str3);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case -946455801:
                if (str.equals(4HV.A00(579))) {
                    r2 = this.A06;
                    nbu = new NA7(this, (OnDialogShowing) r5);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case 120335550:
                if (str.equals(4HV.A00(260))) {
                    r2 = this.A06;
                    nbu = new N8L(this);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case 875530260:
                if (str.equals(4HV.A00(46))) {
                    r2 = this.A06;
                    nbu = new N8K(this);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case 1778270301:
                if (str.equals(4HV.A00(578))) {
                    r2 = this.A06;
                    nbu = new NA6(this, (OnDialogNoLongerShowing) r5);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            case 1956440992:
                if (str.equals(18j.A00(54))) {
                    r2 = this.A06;
                    nbu = new N8J(this);
                    break;
                }
                throw 0SF.A06(18j.A00(85), str);
            default:
                throw 0SF.A06(18j.A00(85), str);
        }
        r2.execute(nbu);
    }
}
