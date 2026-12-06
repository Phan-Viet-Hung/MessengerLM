package com.facebook.fds.patterns.multiselect;

import X.001;
import X.02u;
import X.081;
import X.0Hn;
import X.0S4;
import X.0jl;
import X.18k;
import X.3X9;
import X.4lx;
import X.7Br;
import X.AbstractC4586MVl;
import X.LHp;
import X.MQS;
import X.NTM;
import X.adu;
import X.csz;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fds.patterns.common.FDSPatternActivity;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSMultiSelectPatternActivity extends FDSPatternActivity implements NTM, 4lx {
    /* JADX WARN: Multi-variable type inference failed */
    public void A2u() {
        super.A2u();
        if (isChangingConfigurations()) {
            return;
        }
        AbstractC4586MVl.A01.remove(Integer.valueOf(this.A00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.fds.patterns.common.FDSPatternActivity
    public void A36(Bundle bundle) {
        Bundle bundle2;
        String string;
        super.A36(bundle);
        MQS mqs = (MQS) 001.A0W(AbstractC4586MVl.A01, this.A00);
        if (mqs != null) {
            mqs.A01 = this;
            if (!mqs.A08 && mqs.A00 != null) {
                mqs.A08 = true;
            }
            Window window = getWindow();
            if (window != null) {
                window.setSoftInputMode(48);
                return;
            }
            return;
        }
        if (bundle != null && (bundle2 = bundle.getBundle("implementation-key")) != null && (string = bundle2.getString("class")) != null) {
            try {
                Object objNewInstance = Class.forName(string).getConstructor(Bundle.class).newInstance(bundle2);
                csz.A0t(objNewInstance, "null cannot be cast to non-null type com.facebook.fds.patterns.multiselect.FDSMultiSelectPattern.Implementation<kotlin.Any, kotlin.Any, kotlin.Any>");
                MQS mqs2 = (MQS) objNewInstance;
                if (mqs2 instanceof LHp) {
                    LHp lHp = (LHp) mqs2;
                    lHp.A0F = bundle2.getBoolean("has-logged-impression", false);
                    FbUserSession fbUserSession = lHp.A05;
                    if (fbUserSession == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    int i = bundle2.getInt("request-code");
                    String string2 = bundle2.getString("session-id");
                    if (string2 == null) {
                        string2 = "";
                    }
                    LHp.A01(this, 081.A00(bundle2, 3X9.class, "origin"), 081.A00(bundle2, adu.class, "reason"), fbUserSession, (FbFragmentActivity) 02u.A00(this, FbFragmentActivity.class), lHp, string2, i, bundle2.getInt("first"), bundle2.getBoolean("is-attempting-to-select"), bundle2.getBoolean("has-user-modified-selection"), bundle2.getBoolean("show_save_toast", false), bundle2.getBoolean("show_stories_creation_toast", false), bundle2.getBoolean("is_bottom_sheet", false));
                    finish();
                    return;
                }
                return;
            } catch (Throwable unused) {
            }
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.NTM
    public Context AaF() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.NTM
    public void AqW() {
        setResult(-1);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.NTM
    public void AqX(Intent intent) {
        0jl.A03(this, intent, -1);
        finish();
    }

    public Map AzO() {
        001.A0W(AbstractC4586MVl.A01, this.A00);
        return null;
    }

    public String AzQ() {
        Bundle bundle = this.A01;
        return bundle == null ? "FDSMultiSelectPattern" : 7Br.A11(bundle, "analytics-tag", "FDSMultiSelectPattern");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
        MQS mqs = (MQS) 001.A0W(AbstractC4586MVl.A01, this.A00);
        if (mqs != null) {
            mqs.A08();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // com.facebook.fds.patterns.common.FDSPatternActivity
    public void onSaveInstanceState(Bundle bundle) throws 0S4 {
        csz.A0n(bundle);
        MQS mqs = (MQS) 001.A0W(AbstractC4586MVl.A01, this.A00);
        if (mqs != null && (mqs instanceof LHp)) {
            LHp lHp = (LHp) mqs;
            Bundle bundleA06 = 001.A06();
            bundleA06.putInt("request-code", lHp.A01);
            String str = lHp.A0C;
            if (str == null) {
                csz.A0x("sessionId");
                throw 0S4.createAndThrow();
            }
            bundleA06.putString("session-id", str);
            bundleA06.putBoolean("has-logged-impression", lHp.A0F);
            bundleA06.putInt("first", lHp.A00);
            bundleA06.putBoolean("is-attempting-to-select", lHp.A0I);
            bundleA06.putBoolean("has-user-modified-selection", lHp.A0H);
            3X9 r1 = lHp.A03;
            if (r1 != null) {
                bundleA06.putSerializable("origin", r1);
            }
            adu aduVar = lHp.A04;
            if (aduVar != null) {
                bundleA06.putSerializable("reason", aduVar);
            }
            bundleA06.putBoolean("show_save_toast", lHp.A0N);
            bundleA06.putBoolean("show_stories_creation_toast", lHp.A0O);
            bundleA06.putBoolean("is_bottom_sheet", lHp.A0J);
            bundleA06.putString("class", 001.A0e(mqs));
            bundle.putBundle("implementation-key", bundleA06);
        }
        super.onSaveInstanceState(bundle);
    }
}
