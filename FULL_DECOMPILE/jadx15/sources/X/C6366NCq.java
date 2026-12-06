package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6366NCq implements Sen {
    public final int $t;
    public final Object A00;
    public final String A01;

    public C6366NCq(C1744LCw c1744LCw, String str) {
        this.$t = 3;
        this.A00 = c1744LCw;
        this.A01 = str;
    }

    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r10) {
        C5289Mld c5289Mld;
        C5335Mmf c5335Mmf;
        String str;
        int i;
        Object value;
        C5289Mld c5289Mld2;
        MEK mek;
        i9f i9fVarA06;
        switch (this.$t) {
            case 0:
                C5289Mld c5289Mld3 = (C5289Mld) obj;
                Yoq yoq = ((C5335Mmf) this.A00).A03;
                String str2 = this.A01;
                do {
                    value = yoq.getValue();
                    c5289Mld2 = (C5289Mld) value;
                    if (c5289Mld2 == null) {
                        c5289Mld2 = new C5289Mld(MEK.Loading, "RECENTS_SECTION_ID");
                    }
                    mek = c5289Mld3.A01;
                    if (str2 != null) {
                        i9fVarA06 = C5335Mmf.A06(L82.A01(87), c5289Mld2.A06, c5289Mld3.A06);
                    } else {
                        i9fVarA06 = c5289Mld3.A06;
                    }
                } while (!yoq.AYl(value, C5289Mld.A00(mek, c5289Mld3, c5289Mld2, i9fVarA06)));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                c5289Mld = (C5289Mld) obj;
                c5335Mmf = (C5335Mmf) this.A00;
                str = this.A01;
                i = 12;
                C5335Mmf.A08(c5335Mmf, str, new NON(c5335Mmf, c5289Mld, i));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                c5289Mld = (C5289Mld) obj;
                c5335Mmf = (C5335Mmf) this.A00;
                str = this.A01;
                i = 13;
                C5335Mmf.A08(c5335Mmf, str, new NON(c5335Mmf, c5289Mld, i));
                break;
            default:
                ((C1744LCw) this.A00).A03.A08((NRX) obj, this.A01);
                break;
        }
        return Unit.INSTANCE;
    }

    public C6366NCq(C5335Mmf c5335Mmf, String str, int i) {
        this.$t = i;
        this.A00 = c5335Mmf;
        this.A01 = str;
    }
}
