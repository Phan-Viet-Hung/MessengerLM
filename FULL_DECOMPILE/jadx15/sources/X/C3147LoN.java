package X;

import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.arenafoa.models.ArenaFriendPosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3147LoN extends 1NX {
    public int A00;
    public int A01;
    public C4410MOl A02;
    public MDP A03;
    public Long A04;
    public List A05;
    public java.util.Map A06;
    public java.util.Map A07;
    public java.util.Map A08;
    public java.util.Map A09;
    public Function1 A0A;
    public boolean A0B;

    public 1Jx render(2Gk r34) {
        LinkedHashMap linkedHashMapA0N;
        Collection collectionValues;
        csz.A0q(r34, 0);
        r34.A09(-595962416, 0);
        try {
            int iA00 = AbstractC4939Me9.A00(r34, MGS.A0M);
            Uvi uviA03 = Uvi.A03();
            C4410MOl c4410MOl = this.A02;
            if (c4410MOl == null || ((collectionValues = c4410MOl.A03.values()) != null && collectionValues.isEmpty())) {
                linkedHashMapA0N = 4NS.A0N();
                break;
            }
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashMapA0N = 4NS.A0N();
                    break;
                }
                if (!((List) it.next()).isEmpty()) {
                    List<ArenaMarketOutcome> list = this.A05;
                    java.util.Map map = this.A06;
                    C6630NPb c6630NPb = new C6630NPb(uviA03, r34, 2);
                    csz.A0q(list, 0);
                    csz.A0o(map);
                    long j = c4410MOl.A02;
                    long j2 = c4410MOl.A01;
                    linkedHashMapA0N = Dhg.A0m(39C.A00(Dhq.A0O(list, 10)));
                    for (ArenaMarketOutcome arenaMarketOutcome : list) {
                        ArrayList arrayListA0z = 001.A0z();
                        LinkedHashSet linkedHashSetA18 = 4HW.A18();
                        String str = arenaMarketOutcome.A0F;
                        QJa qJa = (Iterable) map.get(str);
                        if (qJa == null) {
                            qJa = QJa.A00;
                        }
                        for (ArenaFriendPosition arenaFriendPosition : QJb.A1S(qJa, 10)) {
                            String str2 = arenaFriendPosition.A03;
                            Long l = arenaFriendPosition.A02;
                            String str3 = arenaFriendPosition.A04;
                            String str4 = arenaFriendPosition.A06;
                            if (str2 != null && str2.length() != 0 && l != null) {
                                long jLongValue = l.longValue();
                                if (j <= jLongValue && jLongValue <= j2 && linkedHashSetA18.add(str2)) {
                                    String str5 = (String) c6630NPb.invoke(str3, arenaMarketOutcome.A0G, l);
                                    csz.A0g(str5);
                                    MPI mpi = new MPI();
                                    mpi.A03 = str2;
                                    mpi.A01 = jLongValue;
                                    mpi.A04 = str4;
                                    mpi.A02 = str5;
                                    mpi.A00 = iA00;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(mpi);
                                }
                            }
                        }
                        linkedHashMapA0N.put(str, arrayListA0z);
                    }
                    break;
                }
            }
            String strA0I = 2ZT.A0I(r34, 2132019140);
            r34.A09(-595962415, 0);
            java.util.Map map2 = this.A08;
            java.util.Map map3 = this.A09;
            java.util.Map map4 = this.A07;
            Integer numValueOf = Integer.valueOf(this.A01);
            boolean z = this.A0B;
            List listA13 = Fv7.A13(r34, new C6553NMb(linkedHashMapA0N, this, strA0I, 13), new Object[]{c4410MOl, map2, map3, map4, numValueOf, strA0I, linkedHashMapA0N, Boolean.valueOf(z)});
            20X r23 = 1Rt.A02;
            ArrayList arrayListA0z2 = 001.A0z();
            MDP mdp = this.A03;
            Long l2 = this.A04;
            Function1 function1 = this.A0A;
            int i = this.A00;
            4HX.A0z(0, 1, listA13, mdp, function1);
            C3013LmD c3013LmD = new C3013LmD();
            c3013LmD.A03 = listA13;
            c3013LmD.A01 = mdp;
            c3013LmD.A02 = l2;
            c3013LmD.A04 = function1;
            c3013LmD.A00 = i;
            c3013LmD.A05 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3013LmD);
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
