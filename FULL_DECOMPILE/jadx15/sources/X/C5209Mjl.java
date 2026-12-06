package X;

import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mjl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5209Mjl {
    public final 0MK A00;

    public C5209Mjl(Integer num) {
        this.A00 = 18v.A00(98844);
    }

    public static final ImmutableList A00(5Sy r5) {
        Collection collectionAn5 = r5.An5();
        csz.A0a(collectionAn5);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = collectionAn5.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(it);
            csz.A0p(entryA1A);
            Reaction reaction = (Reaction) entryA1A.getKey();
            Reactor reactor = (Reactor) entryA1A.getValue();
            if (reactor.A03.length() > 0) {
                csz.A0p(reaction);
                C2393LbG c2393LbG = new C2393LbG();
                c2393LbG.A00 = reaction;
                c2393LbG.A01 = reactor;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2393LbG);
            }
        }
        return 0rW.A00(QJb.A1V(arrayListA0z, new ByQ(new Function1[]{L82.A01(63), L82.A01(64)}, 4)));
    }

    public C5209Mjl() {
        this(0Rv.A01);
    }
}
