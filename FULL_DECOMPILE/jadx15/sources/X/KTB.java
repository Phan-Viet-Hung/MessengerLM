package X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.plugins.participation.participationcomposer.ParticipationComposerImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTB implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public KTB(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.$t = i;
        this.A04 = obj;
        this.A02 = obj5;
        this.A06 = obj4;
        this.A05 = obj6;
        this.A03 = obj7;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int integer;
        Executor executorA0G;
        Runnable kc6;
        Object obj2;
        if (this.$t == 0) {
            HqA.A1M(this.A04);
            if (((990) obj).A00 == 0 && ((30t) ANS.A0j(this.A01)).A00(70, 001.A04(this.A02))) {
                ANS.A0j(this.A00);
                ParticipationComposerImplementation participationComposerImplementation = (ParticipationComposerImplementation) this.A06;
                Context context = participationComposerImplementation.A00;
                0YG r3 = participationComposerImplementation.A01;
                6gi r2 = new 6gi("com.bloks.www.bloks.messenger.groups.questionnaire");
                r2.A02("thread_id", 18l.A0p((Number) this.A05));
                r2.A02("group_id", String.valueOf(this.A03));
                QJk.A06(context, r3, r2.A00(), 50, 100);
                return;
            }
            return;
        }
        dQW dqw = (dQW) ((MailboxNullable) obj).value;
        if (dqw == null || 18k.A04(dqw) == 0 || (integer = ((6BW) dqw).resultSet.getInteger(0, 1)) == 0) {
            return;
        }
        cyx cyxVar = (cyx) this.A05;
        4qS r0 = (4qS) this.A04;
        if (integer != 2) {
            eiG.A02(r0, cyxVar);
            String strA15 = HqC.A15(dqw, 0);
            if (strA15 == null) {
                obj2 = this.A02;
            } else if (18r.A0S(strA15, new String[]{"1834126", "1834025", "1834115"})) {
                obj2 = this.A01;
            } else if (18r.A0S(strA15, new String[]{"1834105"})) {
                obj2 = this.A03;
            } else {
                obj2 = this.A02;
            }
            executorA0G = 19I.A0G(eiG.A00);
            kc6 = new Kc7(dqw, (St1) this.A00, (Kn2) obj2);
        } else {
            eiG.A02(r0, cyxVar);
            executorA0G = 19I.A0G(eiG.A00);
            kc6 = new Kc6(dqw, (St1) this.A00, (Kn2) this.A06);
        }
        executorA0G.execute(kc6);
    }
}
