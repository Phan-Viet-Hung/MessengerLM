package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8Z extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "MetaAIPsiBaseLauncherFragment";
    public final 0V3 A00;

    public M8Z() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 76);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 73), 74);
        this.A00 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 75), c6563NMlA03, 18k.A1D(LDH.class), 13);
    }

    public static final void A01(M8Z m8z) {
        0V3 r1 = m8z.A00;
        QJa qJa = ((MetaAIPsiQueryModel) ((LDH) r1.getValue()).A04.getValue()).A02;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        if (qJa.size() != 1) {
            AbstractC5296Mlq.A04(m8z, M80.class);
            return;
        }
        MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) ((LDH) r1.getValue()).A04.getValue();
        String str = metaAIPsiQueryModel.A00;
        if (str == null) {
            str = "";
        }
        QJa qJa2 = metaAIPsiQueryModel.A02;
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) QJb.A0x(qJa2);
        csz.A0q(str, 0);
        csz.A0q(metaAIPsiConversationModel, 1);
        Bundle bundle = new Bundle(0);
        bundle.putString("USER_PROMPT_KEY", str);
        0Da.A02(bundle, metaAIPsiConversationModel, "CONVERSATION_MODEL_KEY");
        bundle.putBoolean("IS_SINGLE_FRAGMENT", true);
        AbstractC5296Mlq.A02(bundle, m8z, M8F.class, true);
    }

    public final void A0Q() {
        QJa qJa = ((MetaAIPsiQueryModel) ((LDH) this.A00.getValue()).A04.getValue()).A02;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        if (qJa.size() == 1) {
            A0O(null);
        } else {
            AbstractC5296Mlq.A03(this, M8F.class);
        }
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (18n.A1X(((LDH) this.A00.getValue()).A03)) {
            A01(this);
        } else {
            AbstractC5296Mlq.A04(this, C4002M7z.class);
            M9E m9e = ((N0J) A0D()).A00;
            1G9.A07(new NHo(m9e, this, null, 14), LifecycleOwnerKt.getLifecycleScope(this));
        }
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 47);
    }
}
