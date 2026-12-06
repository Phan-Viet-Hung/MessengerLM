package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.help.plugins.helpcenter.mesetting.HelpSetting;
import com.facebook.messaging.storagemanagement.mediamanager.activity.MediaManagerActivity;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: renamed from: X.KPu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0067KPu implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0067KPu(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A00 = obj;
        this.A05 = obj6;
        this.A02 = obj5;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        if (this.$t == 0) {
            1dT r0 = (1dT) ANS.A0j(this.A03);
            HelpSetting helpSetting = (HelpSetting) this.A05;
            FbUserSession fbUserSession = helpSetting.A01;
            r0.A0C(fbUserSession, "help_setting");
            ((22C) ANS.A0j(this.A04)).A0A(18j.A00(317), "help_setting");
            if (18k.A1Y(1B2.A09(), 36320979349160470L)) {
                Uri uri = Uri.parse("fb-messenger://supporthome?source=MESSENGER_SETTINGS_HELP");
                9F4 r2 = (9F4) ANS.A0j(this.A01);
                Context context = helpSetting.A00;
                csz.A0p(uri);
                r2.A0I(context, uri, fbUserSession, "HelpSetting.createSettingsRowItem.asteria");
                return;
            }
            9F4 r5 = (9F4) ANS.A0j(this.A01);
            Context context2 = helpSetting.A00;
            3jt r3 = (3jt) ANS.A0j(this.A00);
            3Bm r4 = (3Bm) ANS.A0j(this.A02);
            csz.A0n(r3);
            csz.A0o(r4);
            r5.A0H(context2, 18l.A0B(HqE.A07(Dhi.A0S().authority(r3.A00()).appendEncodedPath("mobile/messenger/help")).appendQueryParameter("locale", r4.BgU())), fbUserSession, 4uX.A19);
            return;
        }
        JkW jkW = (JkW) ANS.A0j(this.A04);
        0MK r6 = ((19I) this.A03).A00;
        Jqz jqz = (Jqz) r6.get();
        String strDA3 = 19I.A0C(jqz.A00).DA3(7Bt.A0c(jqz.A01, 1FI.A7q));
        if (strDA3 == null) {
            strDA3 = "";
        }
        Long l = jkW.A00;
        if (l != null) {
            7Bs.A0W(jkW.A01).markPointWithEditor(l.longValue(), "THREAD_MANAGER_THREAD_CLICKED").addPointData("SORT_ORDER", strDA3).markerEditingCompleted();
        }
        Jqz jqz2 = (Jqz) r6.get();
        FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(jqz2.A00);
        1Dn r7 = 1FI.A7r;
        String strDA4 = fbSharedPreferencesA0C.DA3(7Bt.A0c(jqz2.A01, r7));
        if (strDA4 == null) {
            strDA4 = "";
        }
        Jqz jqz3 = (Jqz) r6.get();
        IpM ipM = ((Itn) this.A05).A01;
        String strA0j = 0SF.A0j(strDA4, ", ", ipM.A00);
        5jn r1 = 19I.A0B(jqz3.A00);
        r1.FOy(7Bt.A0c(jqz3.A01, r7), strA0j);
        r1.commitImmediately();
        Context contextA04 = Fv4.A04(this.A02);
        csz.A0n(contextA04);
        Intent intentA0K = 18k.A0K(contextA04, MediaManagerActivity.class);
        intentA0K.putExtra("thread_pk_key", ipM.A03);
        intentA0K.putExtra("thread_name_key", ipM.A07);
        HqE.A0t(contextA04, intentA0K, (19I) this.A01);
    }
}
