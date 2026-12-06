package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mfw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5045Mfw {
    public int A00;
    public Context A01;
    public 6WD A02;
    public FbUserSession A03;
    public 19I A04;
    public 19I A05;
    public List A06;
    public 0V3 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public 1X3 A0C;
    public boolean A0D;
    public boolean A0E;

    public static final void A00(C5045Mfw c5045Mfw) {
        Function0 function0;
        if (!c5045Mfw.A0D || c5045Mfw.A0E) {
            return;
        }
        int i = c5045Mfw.A00 + 1;
        if (i < c5045Mfw.A06.size()) {
            A01(c5045Mfw, i);
            return;
        }
        190.A03(98853);
        if (!18k.A1Y(18k.A0Z(c5045Mfw.A03), 36316310724684166L) || (function0 = c5045Mfw.A08) == null) {
            return;
        }
        function0.invoke();
    }

    public static final void A01(C5045Mfw c5045Mfw, int i) {
        if (i < 0 || i >= c5045Mfw.A06.size() || c5045Mfw.A0E) {
            return;
        }
        c5045Mfw.A0E = true;
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) c5045Mfw.A06.get(i);
        User user = noteWithUserInfo.A01;
        SettableFuture settableFuture = new SettableFuture();
        SettableFuture settableFutureA04 = ((Hsi) 18k.A0q(c5045Mfw.A07)).A04(c5045Mfw.A03, user, false);
        19I.A0I(c5045Mfw.A04, new NlZ(24, settableFuture, user, c5045Mfw), settableFutureA04);
        19I.A0I(c5045Mfw.A04, new KY7(i, 4, noteWithUserInfo, c5045Mfw), settableFuture);
    }
}
