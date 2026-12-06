package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPI implements InterfaceC0756Kp7 {
    public Context A00;
    public FbUserSession A01;
    public 38y A02;
    public ThreadKey A03;
    public InterfaceC6742NTk A04;
    public 6GE A05;
    public 4nJ A06;

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    @Override // X.InterfaceC0756Kp7
    public void FBM(int i, Bundle bundle) {
        boolean z;
        Intent intentA0D = 4HW.A0D();
        intentA0D.putExtra(7Bq.A00(1688), (Parcelable) this.A03);
        if (bundle != null) {
            intentA0D.putExtras(bundle);
        }
        6GE r2 = this.A05;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        5bo r1 = this.A02;
        5bo r7 = r1 instanceof 5bo ? r1 : null;
        4nJ r8 = this.A06;
        View view = ((Fragment) r1).mView;
        if (this.A04 == null) {
            z = 1WZ.A00(context);
        }
        r2.A02(context, intentA0D, view, fbUserSession, r7, r8, (5mG) null, 101, i, z);
        InterfaceC6742NTk interfaceC6742NTk = this.A04;
        if (interfaceC6742NTk != null) {
            interfaceC6742NTk.AiB();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    @Override // X.InterfaceC0756Kp7
    public void FEB() {
        boolean z;
        InterfaceC6742NTk interfaceC6742NTk = this.A04;
        if (interfaceC6742NTk == null || !interfaceC6742NTk.AiB()) {
            View view = ((Fragment) this.A02).mView;
            if (this.A04 == null) {
                z = 1WZ.A00(this.A00);
            }
            6GE.A01(view, z);
        }
    }
}
