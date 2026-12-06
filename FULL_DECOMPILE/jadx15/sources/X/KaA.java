package X;

import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaA implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$loadGetCommunityMembersCallback$1";
    public final /* synthetic */ K1C A00;
    public final /* synthetic */ J7K A01;

    public KaA(K1C k1c, J7K j7k) {
        this.A01 = j7k;
        this.A00 = k1c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList.Builder builder = ImmutableList.builder();
        J7K j7k = this.A01;
        int iA04 = 18k.A04(j7k) - 1;
        if (iA04 >= 0) {
            int i = 0;
            while (true) {
                long jA0C = ANS.A0C(j7k, i);
                1BG r2 = HqA.A0b();
                r2.A03(String.valueOf(jA0C));
                String strA0n = ANS.A0n(j7k, i);
                if (strA0n == null) {
                    throw 001.A0P();
                }
                r2.A0S = new Name(strA0n);
                r2.A1U = 6BW.A01(j7k, i);
                r2.A1X = ((6BW) j7k).resultSet.getString(i, 23);
                builder.add(new User(r2));
                if (i != iA04) {
                    i++;
                }
            }
        }
        ImmutableList immutableListA00 = 393.A00(builder);
        K1C k1c = this.A00;
        19I.A0G(k1c.A05).execute(new Ka9(k1c, immutableListA00));
    }
}
