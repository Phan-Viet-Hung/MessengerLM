package com.facebook.messaginginblue.common.ui.activity;

import X.0S4;
import X.18k;
import X.1uA;
import X.C2768LiG;
import X.EnumC4068MAn;
import X.HqE;
import X.huW;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsysBootstrapFailureActivity extends FbFragmentActivity {
    public FbUserSession A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) throws 0S4 {
        EnumC4068MAn enumC4068MAnValueOf;
        String string;
        super.A36(bundle);
        this.A00 = HqE.A0C(this);
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("msys_boostrap_failure_mode")) == null) {
            enumC4068MAnValueOf = EnumC4068MAn.DEFAULT;
        } else {
            try {
                enumC4068MAnValueOf = EnumC4068MAn.valueOf(string);
                if (enumC4068MAnValueOf == null) {
                    enumC4068MAnValueOf = EnumC4068MAn.DEFAULT;
                }
            } catch (IllegalArgumentException unused) {
                enumC4068MAnValueOf = EnumC4068MAn.DEFAULT;
            }
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        huW huw = new huW(this, enumC4068MAnValueOf, 6);
        C2768LiG c2768LiG = new C2768LiG();
        c2768LiG.A00 = fbUserSession;
        c2768LiG.A01 = enumC4068MAnValueOf;
        c2768LiG.A02 = huw;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        setContentView(1uA.A00(this, c2768LiG));
    }
}
