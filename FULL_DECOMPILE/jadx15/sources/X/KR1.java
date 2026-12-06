package X;

import android.content.Context;
import android.text.Html;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR1 implements Q9h {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public KR1(String str, String str2, int i, Object obj) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
        this.A02 = str2;
    }

    public void onClick(View view) {
        boolean z;
        I1J i1j;
        UserKey userKeyA0U;
        ListenableFuture listenableFutureA00;
        I1U i1u;
        switch (this.$t) {
            case 0:
                JhQ jhQ = (JhQ) this.A00;
                String str = this.A01;
                String str2 = this.A02;
                csz.A0q(str, 0);
                z = true;
                i1j = jhQ.A00;
                if (i1j.A0D != null) {
                    I1J.A0A(i1j, str, false);
                    userKeyA0U = 4HW.A0U(str);
                    7hc r1 = i1j.A06;
                    if (r1 == null || !r1.A0A(i1j.A0D) || i1j.A0B == null) {
                        KCO kco = (KCO) 19I.A0F(i1j.A0X);
                        FbUserSession fbUserSession = i1j.A02;
                        if (fbUserSession == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ThreadKey threadKey = i1j.A0C;
                        if (threadKey == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        kco.A06(fbUserSession, new KLV(i1j, userKeyA0U, str2), threadKey, userKeyA0U, false);
                    } else {
                        FbUserSession fbUserSession2 = i1j.A02;
                        if (fbUserSession2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ThreadKey threadKey2 = i1j.A0C;
                        if (threadKey2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        listenableFutureA00 = Jx3.A00(fbUserSession2, 0Rv.A01, str, "THREAD_DETAILS", threadKey2.A04);
                        i1u = new I1U(i1j, userKeyA0U, str2, str, 1);
                        19I.A0I(i1j.A0e, i1u, listenableFutureA00);
                    }
                    i1j.A0j.add(userKeyA0U);
                    I1J.A0D(i1j, z);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                JhQ jhQ2 = (JhQ) this.A00;
                String str3 = this.A01;
                String str4 = this.A02;
                csz.A0n(str3);
                z = true;
                i1j = jhQ2.A00;
                if (i1j.A0D != null) {
                    I1J.A0A(i1j, str3, true);
                    userKeyA0U = 4HW.A0U(str3);
                    7hc r2 = i1j.A06;
                    if (r2 == null || !r2.A0A(i1j.A0D)) {
                        KCO kco2 = (KCO) 19I.A0F(i1j.A0X);
                        FbUserSession fbUserSession3 = i1j.A02;
                        if (fbUserSession3 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ThreadKey threadKey3 = i1j.A0C;
                        if (threadKey3 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        kco2.A06(fbUserSession3, new KLU(i1j, userKeyA0U, str4), threadKey3, userKeyA0U, true);
                    } else {
                        if (i1j.A0B == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        FbUserSession fbUserSession4 = i1j.A02;
                        if (fbUserSession4 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ThreadKey threadKey4 = i1j.A0C;
                        if (threadKey4 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        listenableFutureA00 = Jx3.A00(fbUserSession4, 0Rv.A00, str3, "THREAD_DETAILS", threadKey4.A04);
                        i1u = new I1U(i1j, userKeyA0U, str4, str3, 0);
                        19I.A0I(i1j.A0e, i1u, listenableFutureA00);
                    }
                    i1j.A0j.add(userKeyA0U);
                    I1J.A0D(i1j, z);
                    return;
                }
                return;
            default:
                LobbyRootView lobbyRootView = (LobbyRootView) this.A00;
                Uf7 uf7 = (Uf7) 19I.A0F(lobbyRootView.A0L);
                Context context = lobbyRootView.A03;
                FbUserSession fbUserSession5 = lobbyRootView.A06;
                String str5 = this.A02;
                String str6 = this.A01;
                int iA1U = 18m.A1U(context, fbUserSession5);
                Object objA00 = 02u.A00(context, FragmentActivity.class);
                MigColorScheme migColorScheme = (MigColorScheme) 190.A03(114708);
                ArrayList arrayListA0z = 001.A0z();
                001.A1M(arrayListA0z, iA1U);
                1EF r10 = HqA.A0M(fbUserSession5, 98872);
                if (arrayListA0z.isEmpty() || objA00 == null || ((1yM) r10.get()).A01 == null) {
                    4df.A05("ReportRoomDialogHelper", "Failed to display Rooms lobby report menu", new Object[iA1U]);
                    return;
                }
                String[] strArr = new String[arrayListA0z.size()];
                int size = arrayListA0z.size();
                for (int i = 0; i < size; i++) {
                    Number number = (Number) arrayListA0z.get(i);
                    if (number == null || number.intValue() != 0) {
                        throw 001.A0Q(000.A00(435));
                    }
                    strArr[i] = ((P8J) 19I.A0F(uf7.A03)).A00();
                }
                String str7 = str5;
                CharSequence charSequenceFromHtml = str5;
                if (((1yM) r10.get()).A0G()) {
                    if (str5 == null) {
                        str7 = "";
                    }
                    charSequenceFromHtml = Html.fromHtml(str7);
                }
                CharSequence charSequenceA0J = charSequenceFromHtml;
                if (str6 != null) {
                    charSequenceA0J = 002.A0J(charSequenceA0J, " ", 001.A0u(str6));
                }
                19I.A0H(uf7.A01);
                HvU hvUA03 = 7lj.A03(context, migColorScheme);
                hvUA03.A0O(charSequenceA0J);
                hvUA03.A0M(new UxE(3, context, uf7, arrayListA0z), strArr);
                uf7.A00 = hvUA03.A0E();
                return;
        }
    }
}
