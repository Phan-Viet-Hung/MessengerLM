package X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.MvI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5772MvI implements 5fv {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ 7sV A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ 1xf A05;

    public C5772MvI(Handler handler, FbUserSession fbUserSession, 2Vu r3, 7sV r4, String str, 1xf r6) {
        this.A01 = fbUserSession;
        this.A03 = r4;
        this.A04 = str;
        this.A00 = handler;
        this.A05 = r6;
        this.A02 = r3;
    }

    public /* bridge */ /* synthetic */ void Elr(Object obj) {
        Object next;
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        csz.A0n(abstractCollection);
        Handler handler = this.A00;
        1xf r6 = this.A05;
        String str = this.A04;
        2Vu r4 = this.A02;
        FbUserSession fbUserSession = this.A01;
        7sV r3 = this.A03;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj2 : abstractCollection) {
            if (csz.areEqual(((MontageBucketPreview) obj2).A09.id, str)) {
                arrayListA0z.add(obj2);
            }
        }
        ArrayList arrayListA02 = 39B.A02(arrayListA0z);
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            arrayListA02.add(((MontageBucketPreview) it.next()).A07);
        }
        csz.A0n(fbUserSession);
        csz.A0o(r3);
        ImmutableList immutableListA0I = r3.A0I(fbUserSession, ImmutableList.copyOf(arrayListA02));
        Iterator it2 = immutableListA0I.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((MontageCard) next).A0V);
        MontageCard montageCard = (MontageCard) next;
        if (montageCard == null) {
            montageCard = (MontageCard) QJb.A0y(immutableListA0I);
        }
        handler.post(new RunnableC6333NBi(r4, montageCard, str, r6));
    }
}
