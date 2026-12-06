package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR9 implements Q9h {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JmA A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ 1BH A05;
    public final /* synthetic */ 78N A06;
    public final /* synthetic */ String A07;

    public KR9(Context context, FbUserSession fbUserSession, JmA jmA, ThreadKey threadKey, MigColorScheme migColorScheme, 1BH r6, 78N r7, String str) {
        this.A05 = r6;
        this.A02 = jmA;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = migColorScheme;
        this.A07 = str;
        this.A06 = r7;
        this.A03 = threadKey;
    }

    public final void onClick(View view) {
        csz.A0q(view, 0);
        if (this.A05 == 1BH.A03) {
            JmA jmA = this.A02;
            if (18k.A1Y(19I.A09(jmA.A03), 72340529303722452L)) {
                Context context = this.A00;
                MigColorScheme migColorScheme = this.A04;
                String str = this.A07;
                if (str == null) {
                    str = "";
                }
                K89 k89 = new K89(6, this.A06, this.A03, view);
                190.A03(82008);
                HvU hvUA03 = 7lj.A03(context, migColorScheme);
                Context context2 = jmA.A00;
                hvUA03.A0O(4HW.A0y(context2.getResources(), str, 2132034499));
                hvUA03.A0C(4HW.A0y(context2.getResources(), str, 2132034496));
                hvUA03.A0J(k89, context2.getResources().getString(2132034498));
                hvUA03.A0H(K7c.A00, context2.getResources().getString(2132034497));
                hvUA03.A0E();
                return;
            }
        }
        this.A06.EQv(view, 4HW.A10(this.A03), 40);
    }
}
