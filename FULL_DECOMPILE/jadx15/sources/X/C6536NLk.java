package X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.ui.music.uistate.MusicStickerPickerUiState;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6536NLk extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6536NLk(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A01 = obj7;
        this.A06 = obj6;
        this.A07 = z;
        this.A03 = obj2;
        this.A00 = obj3;
        this.A08 = z2;
        this.A04 = obj4;
        this.A05 = obj5;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2Vu r4;
        Function0 function0A03;
        if (this.$t != 0) {
            Object obj = this.A01;
            C3636LwI c3636LwI = (C3636LwI) this.A06;
            c3636LwI.A01.A00(obj == null ? Wb9.A00 : WbF.A00);
            if (this.A07) {
                2Vu r8 = (2Vu) this.A00;
                XWI xwi = (XWI) ANS.A0j(this.A02);
                Xc7 xc7 = c3636LwI.A02;
                boolean z = this.A08;
                190.A03(115726);
                Jy2.A00(c3636LwI.A00, new C5976Myd(r8, c3636LwI, xc7, xwi, z));
            }
            if (!this.A08) {
                return null;
            }
            Handler handlerA07 = 001.A07();
            2Vu r9 = (2Vu) this.A05;
            RunnableC6255N8i runnableC6255N8i = new RunnableC6255N8i(r9);
            handlerA07.postDelayed(runnableC6255N8i, 10000L);
            2Vu r6 = (2Vu) this.A04;
            XWI xwi2 = (XWI) ANS.A0j(this.A02);
            Xc7 xc8 = c3636LwI.A02;
            C1664L9f c1664L9f = new C1664L9f(handlerA07, (Runnable) runnableC6255N8i, 15);
            String str = 1Mb.A00((1Mb) 195.A02(164762)).A01;
            190.A03(115726);
            FbUserSession fbUserSession = c3636LwI.A00;
            C4660MYi c4660MYi = new C4660MYi(r6, r9, c3636LwI, xc8, xwi2, c1664L9f);
            csz.A0q(fbUserSession, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            graphQlQueryParamSetA0Q.A06("device_id", str);
            graphQlQueryParamSetA0Q.A06("os_platform", "android");
            1ck r5 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(C2204LVt.class, "ThreadsFbInstallScreenInfoQuery", (String) null, "fbandroid", NK0.A00, 1675788636, 0, 2037186868L, 2037186868L, false));
            1JE.A0G(new L8T(c4660MYi, 8), 7Bt.A0k(r5, fbUserSession), 4HX.A0t());
            function0A03 = new C1664L9f(handlerA07, (Runnable) runnableC6255N8i, 16);
        } else {
            MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) this.A03;
            if (musicStickerPickerUiState != null) {
                if (this.A07) {
                    if (AbstractC1602L6v.A1Z(this.A00) || AbstractC1602L6v.A1Z(this.A01) || AbstractC1602L6v.A1Z(this.A02)) {
                        ((TkN) this.A06).A02.invoke();
                    } else {
                        r4 = (2Vu) this.A04;
                        boolean zA1X = 4HX.A1X(r4);
                        TkN tkN = (TkN) this.A06;
                        if (zA1X) {
                            tkN.A02.invoke();
                            r4.A01();
                        } else {
                            tkN.A03.invoke();
                            2np r1 = (2np) this.A05;
                            ((Timer) Fv3.A0u(r1)).cancel();
                            r1.A03(new Timer());
                            ((Timer) Fv3.A0u(r1)).schedule(new C6428NFa(r4), musicStickerPickerUiState.A00);
                        }
                    }
                }
                function0A03 = C1629L7w.A03(this.A05, 146);
            } else {
                ((TkN) this.A06).A02.invoke();
            }
            ((Timer) Fv4.A0k(this.A05)).cancel();
            if (!this.A08) {
                Fv3.A1W(this.A04);
            }
            if (!this.A07) {
                r4 = (2Vu) this.A00;
                if (4HX.A1X(r4)) {
                    r4.A01();
                }
            }
            function0A03 = C1629L7w.A03(this.A05, 146);
        }
        return Fv3.A0K(function0A03);
    }
}
