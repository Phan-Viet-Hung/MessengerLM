package com.facebook.rtc.activities.upgradepolicy.msgr;

import X.001;
import X.05s;
import X.19H;
import X.19I;
import X.C5225Mk4;
import X.EnumC4093MBn;
import X.Hsr;
import X.InterfaceC6729NSx;
import X.XZ3;
import X.csz;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrRUPBlockActivity extends FbFragmentActivity {
    public final 19I A00 = 19H.A00(131409);

    public void A2u() {
        super.A2u();
        C5225Mk4 c5225Mk4 = (C5225Mk4) 19I.A0F(this.A00);
        InterfaceC6729NSx interfaceC6729NSx = c5225Mk4.A00;
        if (interfaceC6729NSx != null) {
            interfaceC6729NSx.onDismiss();
        }
        c5225Mk4.A00 = null;
    }

    public void A36(Bundle bundle) {
        super.A36(bundle);
        Serializable serializableA00 = XZ3.A00(getIntent(), EnumC4093MBn.class, "BlockTypeExtraKey");
        if (serializableA00 != null) {
            boolean booleanExtra = getIntent().getBooleanExtra("IsMetaAiExtraKey", false);
            DCY().A1J(new Hsr(this, 14), false);
            Bundle bundleA06 = 001.A06();
            bundleA06.putBoolean("IsMetaAiExtraKey", booleanExtra);
            bundleA06.putSerializable("BlockTypeExtraKey", serializableA00);
            Fragment msgrRUPBlockFullscreen = serializableA00 != EnumC4093MBn.SOFT_NUDGE ? new MsgrRUPBlockFullscreen() : new MsgrRUPBlockBottomSheet();
            msgrRUPBlockFullscreen.setArguments(bundleA06);
            msgrRUPBlockFullscreen.A1L(DCY(), "rup_block_fragment");
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        csz.A0q(keyEvent, 1);
        return i == 82 || super.onKeyDown(i, keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        csz.A0q(keyEvent, 1);
        return i == 82 || super.onKeyUp(i, keyEvent);
    }

    public void onStop() {
        int iA00 = 05s.A00(571009695);
        super.onStop();
        C5225Mk4 c5225Mk4 = (C5225Mk4) 19I.A0F(this.A00);
        InterfaceC6729NSx interfaceC6729NSx = c5225Mk4.A00;
        if (interfaceC6729NSx != null) {
            interfaceC6729NSx.onDismiss();
        }
        c5225Mk4.A00 = null;
        finish();
        05s.A07(2083498446, iA00);
    }
}
