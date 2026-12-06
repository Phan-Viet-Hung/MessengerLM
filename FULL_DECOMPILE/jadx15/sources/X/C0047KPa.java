package X;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: renamed from: X.KPa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0047KPa implements InterfaceC0805Kpv {
    public FbUserSession A00;
    public 19I A01;
    public ThreadSummary A02;

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        Intent intentA05;
        csz.A0q(view, 0);
        JlV jlV = (JlV) 19I.A0F(this.A01);
        FbUserSession fbUserSession = this.A00;
        Context contextA08 = 18l.A08(view);
        ThreadSummary threadSummary = this.A02;
        csz.A0q(fbUserSession, 0);
        csz.A0f(threadSummary);
        NotificationChannel notificationChannelAqB = ((8Jg) 19I.A0F(jlV.A02)).A00().AqB(fbUserSession, threadSummary);
        String id = notificationChannelAqB != null ? notificationChannelAqB.getId() : null;
        String strA00 = 18j.A00(47);
        if (id != null) {
            intentA05 = 001.A05(4HV.A00(505));
            intentA05.putExtra(strA00, contextA08.getPackageName());
            csz.A0p(intentA05.putExtra(4HV.A00(504), id));
        } else {
            intentA05 = 001.A05(18j.A00(300));
            intentA05.putExtra(strA00, contextA08.getPackageName());
            0sS.A0M("ChannelSettingsNavigator", "not able to get the thread channel for %s", new Object[]{threadSummary.A0e.A16()});
        }
        19I.A0H(jlV.A00);
        3lE.A00(fbUserSession, threadSummary.A0e, 18j.A00(2000));
        ((08t) 19I.A0F(jlV.A01)).A01().A0A(contextA08, intentA05);
    }
}
