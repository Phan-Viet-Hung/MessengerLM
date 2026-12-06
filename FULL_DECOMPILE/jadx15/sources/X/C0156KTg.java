package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.search.mca.MailboxSearchJNI;
import java.util.List;

/* JADX INFO: renamed from: X.KTg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0156KTg implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ 9Iu A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ List A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;
    public final /* synthetic */ boolean A0K;
    public final /* synthetic */ boolean A0L;
    public final /* synthetic */ boolean A0M;
    public final /* synthetic */ boolean A0N;
    public final /* synthetic */ boolean A0O;

    public C0156KTg(37V r2, PrivacyContext privacyContext, 9Iu r4, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, List list, List list2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.A00 = i;
        this.A01 = r2;
        this.A08 = str;
        this.A0B = list;
        this.A0A = str2;
        this.A09 = str3;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = number3;
        this.A04 = number4;
        this.A0C = list2;
        this.A02 = privacyContext;
        this.A0I = z;
        this.A0N = z2;
        this.A0K = z3;
        this.A0O = z4;
        this.A0L = z5;
        this.A0G = z6;
        this.A0M = z7;
        this.A0H = z8;
        this.A0E = z9;
        this.A0J = z10;
        this.A0F = z11;
        this.A0D = z12;
        this.A03 = r4;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        4VB.A06(i);
        String strA0v = 18k.A0v(9Iu.A00, 0);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r2 = this.A01;
        MailboxSearchJNI.dispatchVOOOOOOOOOOOOOZZZZZZZZZZZZZZZZ(6, mailbox, this.A08, this.A0B, this.A0A, this.A09, this.A06, (Object) null, this.A05, this.A07, this.A04, this.A0C, this.A02, 1wx.A00(r2, Hrj.A00(r2, this, strA0v, i, 48), sessionedNotificationCenterCallbackManager, strA0v), this.A0I, this.A0N, this.A0K, this.A0O, this.A0L, false, false, this.A0G, this.A0M, this.A0H, this.A0E, false, false, this.A0J, this.A0F, this.A0D);
    }
}
