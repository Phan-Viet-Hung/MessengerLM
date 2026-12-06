package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KTh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0157KTh implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 9Iu A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Boolean A05;
    public final /* synthetic */ Boolean A06;
    public final /* synthetic */ Boolean A07;
    public final /* synthetic */ Boolean A08;
    public final /* synthetic */ Boolean A09;
    public final /* synthetic */ Boolean A0A;
    public final /* synthetic */ Boolean A0B;
    public final /* synthetic */ Boolean A0C;
    public final /* synthetic */ Boolean A0D;
    public final /* synthetic */ Boolean A0E;
    public final /* synthetic */ Boolean A0F;
    public final /* synthetic */ Boolean A0G;
    public final /* synthetic */ Boolean A0H;
    public final /* synthetic */ Boolean A0I;
    public final /* synthetic */ Boolean A0J;
    public final /* synthetic */ Boolean A0K;
    public final /* synthetic */ Boolean A0L;
    public final /* synthetic */ Boolean A0M;
    public final /* synthetic */ Boolean A0N;
    public final /* synthetic */ Boolean A0O;
    public final /* synthetic */ Boolean A0P;
    public final /* synthetic */ Boolean A0Q;
    public final /* synthetic */ Boolean A0R;
    public final /* synthetic */ Boolean A0S;
    public final /* synthetic */ Number A0T;
    public final /* synthetic */ Number A0U;
    public final /* synthetic */ Object A0V;
    public final /* synthetic */ String A0W;

    public C0157KTh(37V r2, 9Iu r3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, Boolean bool15, Boolean bool16, Boolean bool17, Boolean bool18, Boolean bool19, Boolean bool20, Boolean bool21, Boolean bool22, Boolean bool23, Boolean bool24, Boolean bool25, Boolean bool26, Number number, Number number2, Object obj, String str, int i) {
        this.A00 = i;
        this.A01 = r2;
        this.A0W = str;
        this.A0V = obj;
        this.A0U = number;
        this.A0T = number2;
        this.A09 = bool;
        this.A0F = bool2;
        this.A0J = bool3;
        this.A0H = bool4;
        this.A03 = bool5;
        this.A0G = bool6;
        this.A06 = bool7;
        this.A0L = bool8;
        this.A0M = bool9;
        this.A0C = bool10;
        this.A04 = bool11;
        this.A0R = bool12;
        this.A0B = bool13;
        this.A0A = bool14;
        this.A0K = bool15;
        this.A0D = bool16;
        this.A0E = bool17;
        this.A0S = bool18;
        this.A0N = bool19;
        this.A0P = bool20;
        this.A07 = bool21;
        this.A08 = bool22;
        this.A0O = bool23;
        this.A0I = bool24;
        this.A0Q = bool25;
        this.A05 = bool26;
        this.A02 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        4VB.A06(i);
        String strA0v = 18k.A0v(9Iu.A00, 2);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r3 = this.A01;
        MailboxSearchJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(11, mailbox, this.A0W, this.A0V, this.A0U, "[]", this.A0T, this.A09, this.A0F, this.A0J, this.A0H, this.A03, this.A0G, this.A06, this.A0L, this.A0M, this.A0C, this.A04, this.A0R, this.A0B, this.A0A, this.A0K, this.A0D, this.A0E, this.A0S, this.A0N, this.A0P, this.A07, this.A08, this.A0O, this.A0I, this.A0Q, this.A05, 1wx.A00(r3, new HMy(i, 3, r3, this), sessionedNotificationCenterCallbackManager, strA0v));
    }
}
