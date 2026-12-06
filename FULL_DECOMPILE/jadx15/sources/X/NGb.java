package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGb extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGb(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A06 = obj;
    }

    public static Object A00(Object obj, NGb nGb, Sen sen) {
        nGb.A02 = null;
        nGb.A03 = null;
        nGb.A04 = null;
        nGb.A01 = 1;
        return sen.emit(obj, nGb);
    }

    public static void A01(Object obj, NGb nGb) {
        nGb.A05 = obj;
        nGb.A01 |= Integer.MIN_VALUE;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A01(obj, this);
        Object obj2 = this.A06;
        switch (i) {
            case 0:
            case 4:
                return ((C6367NCr) obj2).emit(null, this);
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 6:
            case 7:
            case 9:
            case 16:
            case 17:
            default:
                return ((C6358NCh) obj2).emit(null, this);
            case 3:
            case 12:
            case 13:
            case 14:
            case 18:
                return ((C6361NCk) obj2).emit(null, this);
            case 5:
                return ((EmuFlashRepository) obj2).A00(null, this);
            case 8:
                return ((ImagineCanvasNetworkService) obj2).A01(null, null, this);
            case 10:
            case 11:
            case 21:
            case 22:
                return ((C6357NCg) obj2).emit(null, this);
            case 15:
                return ((C6360NCj) obj2).emit(null, this);
            case 19:
            case 20:
                return ((C6362NCl) obj2).emit(null, this);
        }
    }
}
