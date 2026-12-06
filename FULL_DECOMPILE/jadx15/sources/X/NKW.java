package X;

import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKW extends ct3 implements fum {
    public static final NKW A00 = new NKW();

    public NKW() {
        super(2, MJC.class, "logAdsReferenceImpression", "logAdsReferenceImpression(Lcom/meta/metaai/shared/coreux/model/RichTextEntity$AdsReferenceEntity;Lcom/meta/metaai/shared/analytics/logging/MetaAILoggingInfo;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C3981M7e c3981M7e = (C3981M7e) obj;
        csz.A0q(c3981M7e, 0);
        AoM aoMA05 = AoL.A05(0Rv.A0O, false);
        aoMA05.A09("entity_type", c3981M7e.A00.serverValue);
        aoMA05.A09("ads_entity_ids", 39B.A01(",", c3981M7e.A05));
        aoMA05.A05((C4713MaP) obj2);
        String str = c3981M7e.A01;
        if (str != null) {
            aoMA05.A09("account_id", str);
        }
        aoMA05.A03();
        return Unit.INSTANCE;
    }
}
