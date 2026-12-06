package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photobucket.presentation.mediagallery.PhotoBucketMomentsPresenter;
import com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.viewmodel.SilverstoneSocialProofRepository;
import com.facebook.oxygen.preloads.integration.install.fb4a.vibes.viewmodel.VibesSocialProofRepository;

/* JADX INFO: renamed from: X.Kdz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0419Kdz extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0419Kdz(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A06 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A05 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return PhotoBucketMomentsPresenter.A03((PhotoBucketMomentsPresenter) this.A06, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((SilverstoneSocialProofRepository) this.A06).A00((FbUserSession) null, this, 0);
            default:
                return ((VibesSocialProofRepository) this.A06).A00((FbUserSession) null, this, 0);
        }
    }
}
