package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmE extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmE(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.$t = i;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A00 = obj2;
        this.A02 = obj;
    }

    public static 2JV A00(Object obj, Object obj2, KmE kmE) {
        8em r0 = (8em) obj;
        1xS r7 = (1xS) obj2;
        csz.A0n(r0);
        csz.A0o(r7);
        AUD aud = (AUD) kmE.A03;
        int i = r7.A00;
        List list = (List) kmE.A00;
        Object obj3 = r7.A01;
        csz.A0a(obj3);
        Function1 function1 = (Function1) kmE.A01;
        return AUD.A03(r0, aud, (WF7) kmE.A02, (AUE) obj3, list, function1, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return A00(obj, obj2, this);
            case TonePalette.NEUTRAL /* 1 */:
                return A00(obj, obj2, this);
            default:
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj;
                String str = (String) obj2;
                csz.A0q(noteWithUserInfo, 0);
                5KX r4 = (5KX) this.A01;
                if (r4.E4M()) {
                    Object obj3 = this.A03;
                    r4.FtW(LFV.A01(null, noteWithUserInfo, str, new Kl6(2, r4, noteWithUserInfo, this.A02, this.A00, obj3), false), 0Rv.A0j, AbstractC1599L6s.A00(171));
                }
                return Unit.INSTANCE;
        }
    }
}
