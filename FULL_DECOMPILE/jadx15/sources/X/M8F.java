package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8F extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "MetaAIPsiThreadMessagesFragment";

    public static final MetaAIPsiConversationModel A02(M8F m8f) {
        Parcelable.Creator creator;
        Bundle bundleRequireArguments = m8f.requireArguments();
        Object obj = MetaAIPsiConversationModel.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC1603L6w.A0i(MetaAIPsiConversationModel.class);
        }
        MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) Fv9.A0G(bundleRequireArguments, creator, MetaAIPsiConversationModel.class, "CONVERSATION_MODEL_KEY");
        if (metaAIPsiConversationModel != null) {
            return metaAIPsiConversationModel;
        }
        throw 001.A0P();
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        C5161Mi0 c5161Mi0;
        boolean z = requireArguments().getBoolean("IS_SINGLE_FRAGMENT", false);
        boolean z2 = !z;
        String str = A02(this).A00;
        if (z) {
            c5161Mi0 = null;
        } else {
            c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6612NOj.A03(this, 63), 2132035651);
        }
        MGV mgv = MGV.A0E;
        long jA06 = 2J6.A06();
        return new C5341Mml(null, null, null, null, MEJ.Default, null, c5161Mi0, M9I.A00, null, MGY.A2d, null, mgv, str, null, null, QJa.A00, null, null, null, jA06, false, false, false, z2, true, false, false, false, true, false);
    }
}
