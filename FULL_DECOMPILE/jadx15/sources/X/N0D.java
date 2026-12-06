package X;

import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0D implements Sce {
    public final /* synthetic */ M8L A00;

    public N0D(M8L m8l) {
        this.A00 = m8l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void F2L(java.util.Map map) throws 0Up {
        FragmentActivity activity;
        R5F r5f;
        int iOrdinal;
        M8L m8l = this.A00;
        if (!m8l.isAdded() || (activity = m8l.getActivity()) == null || (r5f = (R5F) map.get("android.permission.CAMERA")) == null || (iOrdinal = r5f.ordinal()) == -1) {
            return;
        }
        if (iOrdinal == 0) {
            M8L.A02(activity, m8l);
        } else if (iOrdinal == 2) {
            Set.A00(activity);
        } else if (iOrdinal != 1) {
            throw 18k.A1A();
        }
    }
}
