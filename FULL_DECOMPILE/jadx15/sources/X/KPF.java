package X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPF implements InterfaceC0755Kp6 {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public 19I A03;
    public InterfaceC0689Ko2 A04;

    @Override // X.InterfaceC0755Kp6
    public void Fu6(ThreadKey threadKey, int i, boolean z) {
        csz.A0n(threadKey);
        Fu7(threadKey, null, i, z);
    }

    @Override // X.InterfaceC0755Kp6
    public void Fu7(ThreadKey threadKey, String str, int i, boolean z) {
        csz.A0q(threadKey, 0);
        if (!1WZ.A00(this.A00)) {
            19I.A0H(this.A03);
            Context context = this.A00;
            csz.A0q(context, 0);
            Intent intentA01 = 6R1.A01(context, threadKey, ParcelableSecondaryData.A01, (String) null, (String) null, str, i, false, z);
            intentA01.setExtrasClassLoader(KPF.class.getClassLoader());
            this.A04.Fvd(intentA01);
            return;
        }
        FbUserSession fbUserSession = this.A01;
        7dS r3 = (7dS) 19I.A0F(this.A02);
        Serializable serializable = 7HF.A0V;
        String strA00 = ANQ.A00(944);
        csz.A0q(fbUserSession, 0);
        Intent intentA00 = 7dS.A00(r3, "com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_THREAD_SETTINGS");
        intentA00.putExtra(7Bq.A00(217), (Parcelable) threadKey);
        intentA00.putExtra(000.A00(15), strA00);
        intentA00.putExtra("extra_thread_view_source", serializable);
        intentA00.putExtra("start_thread_settings_fragment", i);
        intentA00.putExtra(000.A00(30), (Parcelable) null);
        7dS.A01(intentA00, fbUserSession, r3);
    }
}
