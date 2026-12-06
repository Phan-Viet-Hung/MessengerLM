package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.friending.friendlist.repository.FriendListRepository;
import com.facebook.messaging.photobucket.presentation.mediagallery.PhotoBucketMomentsPresenter;
import com.facebook.xapp.messaging.feature.music.xma.datasource.MusicSongDetailsDataSourceImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ke2 extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke2(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A09 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A08 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((MetaAiFolderGraphQLRepository) this.A09).A7d((String) null, (String) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return FriendListRepository.A00((FbUserSession) null, (FriendListRepository) this.A09, (String) null, (String) null, (String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return PhotoBucketMomentsPresenter.A01((Ioc) null, (PhotoBucketMomentsPresenter) this.A09, (Long) null, this, (Function1) null);
            default:
                return ((MusicSongDetailsDataSourceImpl) this.A09).A00((Context) null, (FbUserSession) null, (String) null, (String) null, (String) null, this);
        }
    }
}
