package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.callstab.favorites.CallsTabFavoritesRepository;
import com.facebook.presence.note.ui.nux.controller.NotesNuxController;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.util.List;

/* JADX INFO: renamed from: X.L9e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1663L9e extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public final Object A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663L9e(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A0B = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A04 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return MessengerBrowserLauncher.A07((Context) null, (Intent) null, (Uri) null, (FbUserSession) null, (MessengerBrowserLauncher) this.A0B, (MessengerInAppBrowserLaunchParam) null, (5mG) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return CallsTabFavoritesRepository.A04((CallsTabFavoritesRepository) this.A0B, (List) null, this);
            default:
                return ((NotesNuxController) this.A0B).A01(null, null, null, this, null);
        }
    }
}
