package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYK implements 655 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ KGS A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public KYK(FbUserSession fbUserSession, 19I r2, KGS kgs, String str, String str2, long j, boolean z) {
        this.A06 = z;
        this.A04 = str;
        this.A03 = kgs;
        this.A05 = str2;
        this.A00 = j;
        this.A01 = fbUserSession;
        this.A02 = r2;
    }

    public void Edf(Throwable th) {
        2Or r0;
        int i;
        csz.A0n(th);
        boolean z = this.A06;
        K63 k63 = (K63) 19I.A0F(this.A02);
        long j = this.A00;
        JHM jhm = JHM.A0L;
        String str = this.A04;
        JGz jGz = JGz.A03;
        0Iz r1 = K63.A01(k63, str, jGz);
        if (z) {
            r0 = 7Br.A0J(r1.A5Z("ls_messenger_integrity_block_facebook_failed"), 154);
            i = 1;
        } else {
            r0 = 7Br.A0J(r1.A5Z("ls_messenger_integrity_unblock_facebook_failed"), 158);
            i = 5;
        }
        8kF.A00(r0, new C0607Kly(jhm, jGz, null, k63, null, str, i, j));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.JHU */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[Catch: JHU -> 0x00de, TryCatch #1 {JHU -> 0x00de, blocks: (B:5:0x0005, B:7:0x000b, B:9:0x0011, B:11:0x001f, B:13:0x0028, B:15:0x0033, B:17:0x003c, B:20:0x0048, B:22:0x004d, B:41:0x00d0, B:42:0x00d8, B:43:0x00dd, B:21:0x004b, B:39:0x00be, B:40:0x00c7), top: B:49:0x0005 }] */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int i;
        JHU jhu;
        3EZ r4;
        3EZ r5;
        2Or r0;
        int i2;
        5BA r14 = (5BA) obj;
        if (r14 == null) {
            r14 = null;
        }
        try {
            boolean z = this.A06;
            String str = this.A04;
            if (r14 == null || (r4 = (3EZ) r14.A03) == null || (r5 = 7Bu.A0M(r4, ITB.class, -1990903816, -1692694694)) == null || r5.getCachedNullableString(1210412029) == null) {
                i = -1;
                jhu = new JHU("The server returned a null response");
            } else {
                JFz jFz = JFz.A04;
                if (r5.getCachedNullableEnum(-601407516, jFz) == null || r5.getCachedNullableString(37109963) == null) {
                    i = -1;
                    jhu = new JHU("The server returned a null response");
                } else if (csz.areEqual(r5.getCachedNullableString(37109963), str)) {
                    if (r5.getCachedNullableEnum(-601407516, jFz) == (z ? JFz.A02 : JFz.A03)) {
                        String str2 = this.A05;
                        if (str2 != null) {
                            Set setA07 = 19h.A07(365);
                            FbUserSession fbUserSession = this.A01;
                            Iterator it = setA07.iterator();
                            while (it.hasNext()) {
                                try {
                                    ((InterfaceC0695Ko8) it.next()).FEn(fbUserSession, z, str2);
                                } catch (RuntimeException e) {
                                    0sS.A0H("OfflineFacebookBlockCallback", "A block state listener failed", e);
                                }
                            }
                        }
                        K63 k63 = (K63) 19I.A0F(this.A02);
                        long j = this.A00;
                        JHM jhm = JHM.A0L;
                        JGz jGz = JGz.A03;
                        0Iz r1 = K63.A01(k63, str, jGz);
                        if (z) {
                            r0 = 7Br.A0J(r1.A5Z(18j.A00(871)), 155);
                            i2 = 2;
                        } else {
                            r0 = 7Br.A0J(r1.A5Z(18j.A00(872)), 159);
                            i2 = 6;
                        }
                        8kF.A00(r0, new C0607Kly(jhm, jGz, null, k63, null, str, i2, j));
                        return;
                    }
                    i = -1;
                    jhu = new JHU("Unexpected block status");
                } else {
                    i = -1;
                    jhu = new JHU("Unexpected request ID");
                }
            }
            jhu.apiErrorCode = i;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw jhu;
        } catch (JHU e2) {
            Edf(e2);
        }
    }
}
