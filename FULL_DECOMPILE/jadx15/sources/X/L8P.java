package X;

import java.util.BitSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8P extends 3DF {
    public 1PS A00;
    public L8O A01;
    public final BitSet A02;
    public final String[] A03;

    public L8P(1PS r9, L8O l8o) {
        super(l8o, r9, 0);
        this.A03 = new String[]{"fbUserSession", "highlightsStoriesViewModelItem", "innerTilePadding", "migColorScheme", "model", "tileHeight", "tilePadding", "tileWidth"};
        BitSet bitSetA0y = Fv3.A0y(8);
        this.A02 = bitSetA0y;
        this.A01 = l8o;
        this.A00 = r9;
        bitSetA0y.clear();
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        ANS.A1C(this, this.A02, this.A03, 8);
        return this.A01;
    }
}
