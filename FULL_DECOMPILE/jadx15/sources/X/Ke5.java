package X;

import android.content.Context;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.meta.hatch.ui.chat.view.HatchMediaRepository;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ke5 extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public final Object A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke5(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A0D = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A07 = obj;
        this.A02 |= Integer.MIN_VALUE;
        return i != 0 ? ((HatchMediaRepository) this.A0D).A00((Context) null, (List) null, this) : ((MsysUnreadReelsLoader) this.A0D).A00((J6q) null, this, 0);
    }
}
