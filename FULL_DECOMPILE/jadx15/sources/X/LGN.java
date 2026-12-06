package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGN extends AbstractC5347Mmr {
    public MWJ A00;
    public Runnable A01;
    public final 1PS A02;
    public final ImmutableList.Builder A03 = 7Br.A0q();

    public LGN(1PS r2) {
        this.A02 = r2;
    }

    public LGN A00(ImmutableList immutableList) {
        if (immutableList == null) {
            super.A00 = true;
            return this;
        }
        this.A03.addAll(immutableList.iterator());
        return this;
    }
}
