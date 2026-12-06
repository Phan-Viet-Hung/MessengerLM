package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT6 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K0f A02;
    public final /* synthetic */ 2jp A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ java.util.Map A06;
    public final /* synthetic */ Function1 A07;

    public KT6(FbUserSession fbUserSession, K0f k0f, 2jp r3, Long l, List list, java.util.Map map, Function1 function1, int i) {
        this.A00 = i;
        this.A02 = k0f;
        this.A05 = list;
        this.A01 = fbUserSession;
        this.A07 = function1;
        this.A03 = r3;
        this.A04 = l;
        this.A06 = map;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        QJZ qjzA13;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        int i = this.A00;
        K0f k0f = this.A02;
        if (i == k0f.A00) {
            6BW r4 = (6BW) mailboxNullable.value;
            if (r4 == null) {
                qjzA13 = QJZ.A00;
            } else {
                1L5 r0 = 1Zw.A0G(18k.A04(r4));
                qjzA13 = 001.A13();
                Iterator it = r0.iterator();
                while (it.hasNext()) {
                    18l.A1U(qjzA13, r4.resultSet.getLong(18k.A06(it), 5));
                }
            }
            List list = this.A05;
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : list) {
                Long l = ((WwW) obj2).A00;
                if (l == null || !qjzA13.contains(l)) {
                    arrayListA0z.add(obj2);
                }
            }
            ArrayList arrayListA02 = 39B.A02(arrayListA0z);
            Iterator it2 = arrayListA0z.iterator();
            while (it2.hasNext()) {
                arrayListA02.add(((WwW) it2.next()).A01);
            }
            List listA1K = QJb.A1K(arrayListA02);
            FbUserSession fbUserSession = this.A01;
            Function1 function1 = this.A07;
            K0f.A00(fbUserSession, k0f, listA1K, function1, i);
            if (qjzA13.isEmpty()) {
                return;
            }
            2jp r5 = this.A03;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(qjzA13);
            5He r3 = ((MailboxFeature) r5).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r3);
            18m.A15(mailboxFutureImplA03, r3, new 3Ed(3, r5, immutableListCopyOf, mailboxFutureImplA03), false);
            mailboxFutureImplA03.A9h(new DCG(qjzA13, this.A04, this.A06, k0f, function1, i, 0), (Executor) 18k.A0n(k0f.A03));
        }
    }
}
