package X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYB implements 655 {
    public final /* synthetic */ 19I A00;
    public final /* synthetic */ KGT A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KYB(19I r1, KGT kgt, String str, String str2, boolean z) {
        this.A04 = z;
        this.A01 = kgt;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = r1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Edf(Throwable th) throws 0S4 {
        2Or r0;
        int i;
        csz.A0n(th);
        JjD jjD = this.A01.A00;
        if (jjD != null) {
            boolean z = this.A04;
            K6N k6n = jjD.A00;
            BlockUserPersistingState blockUserPersistingState = k6n.A0M;
            if (blockUserPersistingState == null) {
                csz.A0x("state");
                throw 0S4.createAndThrow();
            }
            String str = blockUserPersistingState.A07;
            csz.A0a(str);
            K6N.A0D(k6n, str, z);
        }
        boolean z2 = this.A04;
        K63 k63 = (K63) 19I.A0F(this.A00);
        String str2 = this.A02;
        String str3 = this.A03;
        String string = th.toString();
        JGJ jgj = JGJ.A0J;
        JGz jGz = JGz.A03;
        JG8 jg8 = JG8.A0A;
        csz.A0o(str2);
        0Iz r1 = K63.A00(k63);
        if (z2) {
            r0 = 7Br.A0J(r1.A5Z("messenger_integrity_block_messages_failed"), 177);
            i = 3;
        } else {
            r0 = 7Br.A0J(r1.A5Z("messenger_integrity_unblock_messages_failed"), 187);
            i = 4;
        }
        8kF.A00(r0, new fdj(jGz, (Object) null, k63, jgj, jg8, (Object) null, str2, str3, string, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        2Or r0;
        int i;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        if (graphQLResult == null) {
            graphQLResult = null;
        }
        try {
            boolean z = this.A04;
            Jc1.A00(graphQLResult, z);
            JjD jjD = this.A01.A00;
            if (jjD != null) {
                K6N.A0E(jjD.A00, z);
            }
            K63 k63 = (K63) 19I.A0F(this.A00);
            String str = this.A02;
            String str2 = this.A03;
            JGJ jgj = JGJ.A0J;
            JGz jGz = JGz.A03;
            JG8 jg8 = JG8.A0A;
            csz.A0o(str);
            0Iz r1 = K63.A00(k63);
            if (z) {
                r0 = 7Br.A0J(r1.A5Z(18j.A00(905)), 178);
                i = 1;
            } else {
                r0 = 7Br.A0J(r1.A5Z(18j.A00(907)), 188);
                i = 3;
            }
            8kF.A00(r0, new C0590Klh(jGz, null, k63, jgj, jg8, null, str, str2, i));
        } catch (JHT e) {
            Edf(e);
        }
    }
}
