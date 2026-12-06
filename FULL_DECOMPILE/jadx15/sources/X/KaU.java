package X;

import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.memberpreviewsocialdata.MemberPreviewSocialDataImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaU implements Runnable {
    public static final String __redex_internal_original_name = "MemberPreviewSocialDataImplementation$onStoriesMarkedRead$1";
    public final /* synthetic */ MemberPreviewSocialDataImplementation A00;
    public final /* synthetic */ AjW A01;

    public KaU(MemberPreviewSocialDataImplementation memberPreviewSocialDataImplementation, AjW ajW) {
        this.A00 = memberPreviewSocialDataImplementation;
        this.A01 = ajW;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MemberPreviewSocialDataImplementation memberPreviewSocialDataImplementation = this.A00;
        AjW ajW = this.A01;
        if (!memberPreviewSocialDataImplementation.A0K || memberPreviewSocialDataImplementation.A03.isEmpty()) {
            return;
        }
        ImmutableSet immutableSet = ajW.A02;
        if (immutableSet != null) {
            Set setKeySet = memberPreviewSocialDataImplementation.A03.keySet();
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                HqC.A1W(HqA.A0w((UserKey) it.next()), arrayListA0z);
            }
            if ((arrayListA0z instanceof Collection) && arrayListA0z.isEmpty()) {
                return;
            }
            Iterator it2 = arrayListA0z.iterator();
            while (it2.hasNext()) {
                if (immutableSet.contains(Long.valueOf(002.A09(it2)))) {
                }
            }
            return;
        }
        ImmutableMap immutableMap = ajW.A01;
        if (immutableMap != null) {
            memberPreviewSocialDataImplementation.A02 = 4NS.A0B(memberPreviewSocialDataImplementation.A02, immutableMap);
        }
        java.util.Map map = memberPreviewSocialDataImplementation.A03;
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Ske.A0Q(map.size()));
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            Object key = entryA1A.getKey();
            UserKey userKey = (UserKey) entryA1A.getKey();
            IoB ioB = (IoB) entryA1A.getValue();
            Long lA1S = Skh.A1S(HqA.A0w(userKey));
            JKp jKp = null;
            if (lA1S != null) {
                jKp = (JKp) memberPreviewSocialDataImplementation.A02.get(lA1S);
            }
            4kX r2 = MemberPreviewSocialDataImplementation.A00(memberPreviewSocialDataImplementation, ioB.A00, jKp);
            MontageBucketPreview montageBucketPreview = ioB.A00;
            csz.A0n(montageBucketPreview);
            IoB ioB2 = new IoB();
            ioB2.A00 = montageBucketPreview;
            ioB2.A01 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            linkedHashMapA0m.put(key, ioB2);
        }
        memberPreviewSocialDataImplementation.A03 = linkedHashMapA0m;
        MemberPreviewSocialDataImplementation.A01(memberPreviewSocialDataImplementation);
    }
}
