package X;

import com.meta.metaai.shared.modelselection.data.CachedModesData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MM3 {
    public InterfaceC6707NSb A00;
    public 4OV A01;

    public final CachedModesData A00() {
        String strA01 = 1Xx.A01(this.A00, "mai_model_selection_modes", "");
        if (strA01.length() == 0) {
            return null;
        }
        try {
            4OV r1 = this.A01;
            0V3[] r0 = CachedModesData.A02;
            return (CachedModesData) r1.A00(strA01, FWa.A00);
        } catch (Exception e) {
            0sS.A0I("ModelSelectionLocalDS", "Failed to decode cached modes from preferences", e);
            return null;
        }
    }
}
