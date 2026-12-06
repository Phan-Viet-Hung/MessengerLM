package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.presence.mca.MailboxPresenceJNI;
import com.facebook.replyreminderdigest.mca.MailboxReplyReminderDigestJNI;
import com.facebook.sticker.mca.MailboxStickerJNI;
import com.facebook.tammessagedebug.mca.MailboxTamMessageDebugJNI;
import com.facebook.userprefsbool.mca.MailboxUserPrefsBoolJNI;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUY implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final boolean A02;

    public KUY(Object obj, String str, int i, boolean z) {
        this.$t = i;
        this.A01 = str;
        this.A02 = z;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ad  */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object j8o;
        JoN jlt;
        int i = this.$t;
        String str = this.A01;
        boolean z = this.A02;
        switch (i) {
            case 0:
                j8o = MailboxMessengerPSIJNI.dispatchCqlOOOZ(7, str, sqliteHolder, z);
                return Fv3.A0l(j8o);
            case TonePalette.NEUTRAL /* 1 */:
                Object[] objArr = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOOOZ(23, str, sqliteHolder, z);
                Object obj = objArr[0];
                String str2 = (String) objArr[1];
                String str3 = (String) objArr[2];
                byte[] bArr = (byte[]) objArr[3];
                Number number = (Number) objArr[4];
                Number number2 = (Number) objArr[5];
                Number number3 = (Number) objArr[6];
                List list = (List) objArr[7];
                Object obj2 = objArr[8];
                jlt = new JoN();
                jlt.A04 = obj;
                jlt.A05 = str2;
                jlt.A06 = str3;
                jlt.A08 = bArr;
                jlt.A01 = number;
                jlt.A00 = number2;
                jlt.A02 = number3;
                jlt.A07 = list;
                jlt.A03 = obj2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jlt;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MailboxPresenceJNI.dispatchDasmOOOZ(1, str, sqliteHolder, z);
            case 3:
                Object[] objArr2 = (Object[]) MailboxReplyReminderDigestJNI.dispatchCqlOOOZ(6, str, sqliteHolder, z);
                Boolean bool = (Boolean) objArr2[0];
                Number number4 = (Number) objArr2[1];
                Number number5 = (Number) objArr2[2];
                jlt = new Jlt();
                ((Jlt) jlt).A00 = bool;
                ((Jlt) jlt).A01 = number4;
                ((Jlt) jlt).A02 = number5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jlt;
            case 4:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxStickerJNI.dispatchCqlOOOZ(7, str, sqliteHolder, z);
                if (cQLResultSet != null) {
                    j8o = new J8K(cQLResultSet);
                } else {
                    j8o = null;
                }
                return Fv3.A0l(j8o);
            case 5:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxTamMessageDebugJNI.dispatchCqlOOOZ(0, str, sqliteHolder, z);
                if (cQLResultSet2 != null) {
                    j8o = new J8o(cQLResultSet2);
                } else {
                    j8o = null;
                }
                return Fv3.A0l(j8o);
            case 6:
                return MailboxUserPrefsBoolJNI.dispatchCqlOOOZ(1, str, sqliteHolder, z);
            default:
                return MailboxUserPrefsBoolJNI.dispatchDasmOOOZ(0, str, sqliteHolder, z);
        }
    }
}
