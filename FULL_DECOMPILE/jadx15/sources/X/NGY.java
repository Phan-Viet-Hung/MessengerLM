package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.hatch.ui.chat.client.HatchConversationRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGY extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NGY(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A08 = obj;
    }

    public static Object A00(Object obj, NGY ngy) {
        ngy.A07 = obj;
        ngy.A01 |= Integer.MIN_VALUE;
        return ngy.A08;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                return ((FLE) A00(obj, this)).emit((Object) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return HatchConversationRepository.A08((HatchConversationRepository) A00(obj, this), (Long) null, this);
            case 3:
            case 4:
            default:
                return ((fvH) A00(obj, this)).emit((Object) null, this);
            case 5:
                return ((ImagineNetworkService) A00(obj, this)).A0C(null, null, this);
            case 6:
                return ((ImagineNetworkService) A00(obj, this)).A0B(null, null, null, this, 0);
        }
    }
}
