package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel$observeSearchResults$1$1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeG extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeG(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A08 = obj;
    }

    public static Object A00(Object obj, KeG keG) {
        keG.A07 = obj;
        keG.A00 |= Integer.MIN_VALUE;
        return keG.A08;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        Object objA00 = A00(obj, this);
        switch (i) {
            case 0:
                return ((MetaAiFolderGraphQLRepository) objA00).FUW((String) null, (String) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((C0405Kda) objA00).A00(null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((ShareMomentViewModel$observeSearchResults$1$1) objA00).emit(null, this);
            case 3:
                return ShareMomentViewModel.A03((ShareMomentViewModel) objA00, (JVF) null, this);
            default:
                return ((KdV) objA00).emit(null, this);
        }
    }
}
