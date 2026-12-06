package X;

import com.facebook.contentreplyreminder.mca.MailboxContentReplyReminderJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KUe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0180KUe implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ KS9 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C0180KUe(KS9 ks9, String str, boolean z, boolean z2, boolean z3) {
        this.A01 = str;
        this.A04 = z;
        this.A03 = z2;
        this.A02 = z3;
        this.A00 = ks9;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object[] objArr = (Object[]) MailboxContentReplyReminderJNI.dispatchCqlOOOZZZ(6, this.A01, sqliteHolder, this.A04, this.A03, this.A02);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        Number number4 = (Number) objArr[3];
        Number number5 = (Number) objArr[4];
        Number number6 = (Number) objArr[5];
        Number number7 = (Number) objArr[6];
        JnY jnY = new JnY();
        jnY.A01 = number;
        jnY.A03 = number2;
        jnY.A02 = number3;
        jnY.A04 = number4;
        jnY.A05 = number5;
        jnY.A06 = number6;
        jnY.A00 = number7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jnY;
    }
}
