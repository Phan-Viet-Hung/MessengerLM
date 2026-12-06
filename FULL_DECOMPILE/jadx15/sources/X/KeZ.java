package X;

import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel$observeSearchResults$1$1;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeZ extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeZ(Object obj, 5Bx r3, int i, long j, boolean z, boolean z2) {
        super(2, r3);
        this.$t = i;
        this.A04 = z;
        this.A03 = z2;
        this.A01 = j;
        this.A02 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        boolean z;
        long j;
        boolean z2;
        int i;
        if (this.$t != 0) {
            z2 = this.A04;
            z = this.A03;
            j = this.A01;
            obj2 = this.A02;
            i = 1;
        } else {
            obj2 = this.A02;
            z = this.A03;
            j = this.A01;
            z2 = this.A04;
            i = 0;
        }
        return new KeZ(obj2, r10, i, j, z2, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.$t != 0) {
            1HI r2 = 1HI.A02;
            if (this.A00 != 0) {
                04M.A01(obj);
            } else {
                04M.A01(obj);
                if (this.A04 && !this.A03) {
                    long j = this.A01;
                    this.A00 = 1;
                    if (1yl.A01(this, j) == r2) {
                        return r2;
                    }
                }
            }
            4HW.A1R(((Ftq) this.A02).getValue());
        } else {
            1HI r3 = 1HI.A02;
            if (this.A00 != 0) {
                04M.A01(obj);
            } else {
                04M.A01(obj);
                ShareMomentViewModel shareMomentViewModel = (ShareMomentViewModel) this.A02;
                Yoq yoq = shareMomentViewModel.A0B.A0Q;
                ShareMomentViewModel$observeSearchResults$1$1 shareMomentViewModel$observeSearchResults$1$1 = new ShareMomentViewModel$observeSearchResults$1$1(shareMomentViewModel, this.A01, this.A03, this.A04);
                this.A00 = 1;
                if (yoq.collect(shareMomentViewModel$observeSearchResults$1$1, this) == r3) {
                    return r3;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
