package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.quicksnap.data.datasource.archive.MsgrQuicksnapArchiveSplitDataSource$fetchGridPage$$inlined$map$1$2;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeA extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeA(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A02 = obj;
    }

    public static Object A00(Object obj, KeA keA, Sen sen) {
        keA.A00 = 1;
        return sen.emit(obj, keA);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A01 = obj;
        this.A00 |= Integer.MIN_VALUE;
        Object obj2 = this.A02;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            case 9:
                return ((KdY) obj2).emit(null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                return ((KdV) obj2).emit(null, this);
            case 8:
                return ((MsgrQuicksnapArchiveSplitDataSource$fetchGridPage$$inlined$map$1$2) obj2).emit(null, this);
        }
    }
}
