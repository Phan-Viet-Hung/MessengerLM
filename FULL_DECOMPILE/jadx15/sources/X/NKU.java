package X;

import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKU extends ct3 implements fum {
    public static final NKU A00 = new NKU();

    public NKU() {
        super(2, AbstractC4262MIl.class, "logAdsReferenceClick", "logAdsReferenceClick(Lcom/meta/metaai/shared/coreux/model/RichTextEntity$AdsReferenceEntity;Lcom/meta/metaai/shared/analytics/logging/MetaAILoggingInfo;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C3981M7e c3981M7e = (C3981M7e) obj;
        csz.A0n(c3981M7e);
        AoM aoMA00 = AoL.A00(0Rv.A0O);
        aoMA00.A09("entity_type", c3981M7e.A00.serverValue);
        aoMA00.A09("ads_entity_ids", 39B.A01(",", c3981M7e.A05));
        aoMA00.A05((C4713MaP) obj2);
        String str = c3981M7e.A01;
        if (str != null) {
            aoMA00.A09("account_id", str);
        }
        aoMA00.A03();
        return Unit.INSTANCE;
    }
}
