package X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import java.util.List;

/* JADX INFO: renamed from: X.KTe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0154KTe implements MailboxCallback {
    public final /* synthetic */ 82X A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
    public final /* synthetic */ Number A0D;
    public final /* synthetic */ List A0E;
    public final /* synthetic */ List A0F;
    public final /* synthetic */ List A0G;
    public final /* synthetic */ List A0H;

    public C0154KTe(82X r2, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, Number number10, Number number11, Number number12, List list, List list2, List list3, List list4) {
        this.A01 = mailboxFutureImpl;
        this.A0H = list;
        this.A0E = list2;
        this.A0A = number;
        this.A08 = number2;
        this.A0G = list3;
        this.A0B = number3;
        this.A03 = number4;
        this.A0F = list4;
        this.A05 = number5;
        this.A06 = number6;
        this.A09 = number7;
        this.A02 = number8;
        this.A0C = number9;
        this.A0D = number10;
        this.A04 = number11;
        this.A07 = number12;
        this.A00 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA0v = 18k.A0v(82X.A00, 15);
        MailboxMessengerPSIJNI.dispatchVOOOOOOOOOOOOOOOOOO(10, accountSession, this.A0H, this.A0E, this.A0A, this.A08, this.A0G, this.A0B, this.A03, this.A0F, this.A05, this.A06, this.A09, this.A02, this.A0C, this.A0D, this.A04, this.A07, Hrn.A00(this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 12));
    }
}
