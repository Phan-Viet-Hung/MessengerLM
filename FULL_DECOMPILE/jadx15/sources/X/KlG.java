package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.xapp.messaging.feature.communitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlG extends Vuw implements Function1 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlG(int i) {
        super(1);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object obj2;
        String strA0n;
        CommunityCategory communityCategory;
        switch (this.$t) {
            case 0:
                6BW r5 = Fv3.A0m(obj);
                obj2 = null;
                if (r5 != null && 18k.A04(r5) >= 1 && (strA0n = ANS.A0n(r5, 0)) != null) {
                    long j = r5.resultSet.getLong(0, 1);
                    communityCategory = new CommunityCategory();
                    communityCategory.A00 = j;
                    communityCategory.A01 = strA0n;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return communityCategory;
                }
                return obj2;
            case TonePalette.NEUTRAL /* 1 */:
                6BW r4 = Fv3.A0m(obj);
                obj2 = null;
                if (r4 != null && 18k.A04(r4) >= 1) {
                    Long nullableLong = r4.resultSet.getNullableLong(0, 2);
                    String strA01 = 6BW.A01(r4, 0);
                    if (nullableLong != null && strA01 != null) {
                        long jLongValue = nullableLong.longValue();
                        communityCategory = new CommunityCategory();
                        communityCategory.A00 = jLongValue;
                        communityCategory.A01 = strA01;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return communityCategory;
                    }
                }
                return obj2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                6BW r6 = Fv3.A0m(obj);
                if (r6 == null) {
                    return ImmutableList.of();
                }
                1L5 r0 = 1Zw.A0G(18k.A04(r6));
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = r0.iterator();
                while (it.hasNext()) {
                    int iA06 = 18k.A06(it);
                    String strA0n2 = ANS.A0n(r6, iA06);
                    if (strA0n2 != null) {
                        long jA0C = ANS.A0C(r6, iA06);
                        CommunityCategory communityCategory2 = new CommunityCategory();
                        communityCategory2.A00 = jA0C;
                        communityCategory2.A01 = strA0n2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add(communityCategory2);
                    }
                }
                return 393.A00(builder);
            case 3:
                1xS r8 = (1xS) obj;
                csz.A0n(r8);
                return ((InterfaceC0764KpF) r8.A01).D6I();
            case 4:
                List list = (List) obj;
                csz.A0n(list);
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) QJb.A0y(list);
                return Integer.valueOf(abstractC4684MZl != null ? abstractC4684MZl.A00 : 0);
            case 5:
                List list2 = (List) obj;
                csz.A0n(list2);
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) QJb.A0y(list2);
                return Integer.valueOf(abstractC4684MZl2 != null ? abstractC4684MZl2.A00 : 0);
            case 6:
                1xS r9 = (1xS) obj;
                csz.A0n(r9);
                return 002.A0N("attachment:", r9.A01);
            case 7:
                return Unit.INSTANCE;
            default:
                return null;
        }
    }
}
