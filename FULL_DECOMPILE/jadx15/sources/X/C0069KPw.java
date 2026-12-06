package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.hosting.screens.MSGAppScreenConfig;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KPw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0069KPw implements InterfaceC0805Kpv {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BusinessInboxPlacedOrder A02;
    public final /* synthetic */ JpA A03;
    public final /* synthetic */ 5k2 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Function0 A07;

    public C0069KPw(Context context, FbUserSession fbUserSession, BusinessInboxPlacedOrder businessInboxPlacedOrder, JpA jpA, 5k2 r5, String str, String str2, Function0 function0) {
        this.A07 = function0;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = jpA;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = r5;
        this.A02 = businessInboxPlacedOrder;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        Function0 function0 = this.A07;
        if (function0 != null) {
            function0.invoke();
        }
        if ("ORDER_URL".equals(this.A05)) {
            String str = this.A06;
            if (str != null) {
                FbUserSession fbUserSession = this.A01;
                Context context = this.A00;
                MessengerBrowserLauncher messengerBrowserLauncherA0j = Fv7.A0j();
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    throw 001.A0P();
                }
                MessengerBrowserLauncher.A0B(context, uriA04, fbUserSession, messengerBrowserLauncherA0j, (Message) null, UsI.A02(AbstractC5185MiV.A00()), Hso.A00);
                return;
            }
            return;
        }
        if (!18k.A1Y(this.A04, 36315443136570857L)) {
            FbUserSession fbUserSession2 = this.A01;
            Context context2 = this.A00;
            BusinessInboxPlacedOrder businessInboxPlacedOrder = this.A02;
            MessengerBrowserLauncher.A0B(context2, Dhi.A0S().authority(4HV.A00(318)).path("/mcom_uot/").appendQueryParameter("target_id", businessInboxPlacedOrder.A03).build(), fbUserSession2, Fv7.A0j(), (Message) null, UsI.A02(AbstractC5185MiV.A00()), Hso.A00);
            return;
        }
        Context context3 = this.A00;
        BusinessInboxPlacedOrder businessInboxPlacedOrder2 = this.A02;
        QML.A00(context3);
        MSGAppScreenConfig mSGAppScreenConfig = new MSGAppScreenConfig(new QOK());
        HashMap mapA12 = 001.A12();
        HashMap mapA13 = 001.A12();
        HashMap mapA14 = 001.A12();
        BitSet bitSetA0y = Fv3.A0y(1);
        18k.A1Q("order_id", mapA12, HqB.A04(businessInboxPlacedOrder2.A03));
        bitSetA0y.set(0);
        if (bitSetA0y.nextClearBit(0) < 1) {
            throw 001.A0Q("Missing Required Props");
        }
        HashMap mapA01 = 3oF.A01(mapA12);
        String strA00 = QJC.A00(10);
        ArrayList arrayListA0z = 001.A0z();
        HashMap mapA15 = 001.A12();
        mapA15.putAll(mapA14);
        Skk.A02(context3, mSGAppScreenConfig, strA00, arrayListA0z, mapA15, mapA13, mapA01);
    }
}
