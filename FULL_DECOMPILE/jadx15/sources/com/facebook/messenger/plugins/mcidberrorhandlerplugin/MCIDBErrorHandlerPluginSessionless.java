package com.facebook.messenger.plugins.mcidberrorhandlerplugin;

import X.001;
import X.0SF;
import X.0sS;
import X.18k;
import X.18n;
import X.195;
import X.1B2;
import X.1EX;
import X.1Ef;
import X.1G9;
import X.2uO;
import X.4HX;
import X.5Bx;
import X.QJX;
import X.YPH;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MCIDBErrorHandlerPluginSessionless extends Sessionless {
    public static final String TAG = "MCIDBErrorHandlerPluginSessionless";
    public boolean noSuchTableDialogShowed;

    private final FbUserSession getFbUserSession() {
        return 4HX.A0F();
    }

    private final void showNoSuchTableDialog() {
        1G9.A07(new YPH(2, (5Bx) null), 1Ef.A01(1EX.A06(true)));
    }

    @Override // com.facebook.messenger.plugins.mcidberrorhandlerplugin.Sessionless
    public void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleDBOpenFailure(AccountSession accountSession, int i, MsysError msysError, MCIDBErrorHandlerPluginCallbacks.MCIDBErrorHandlerCompletionCallback mCIDBErrorHandlerCompletionCallback) {
        csz.A0q(msysError, 2);
        csz.A0g(mCIDBErrorHandlerCompletionCallback);
        try {
            2uO r4 = (2uO) 195.A02(131093);
            String domain = msysError.getDomain();
            int code = msysError.getCode();
            StringBuilder sbA0s = 001.A0s(i, "[db_error][open_failure]: dbType=");
            sbA0s.append(", domain=");
            sbA0s.append(domain);
            2uO.A00(r4, 18n.A0X(", code=", sbA0s, code));
        } catch (Exception e) {
            0sS.A0H(TAG, "Failed to record MCI DB open failure", e);
        }
        if (i == 2) {
            4HX.A0F();
            if (18k.A1Y(1B2.A09(), 36320996529226267L)) {
                throw 001.A0Y(msysError);
            }
        }
        if (i == 1) {
            4HX.A0F();
            if (18k.A1Y(1B2.A09(), 36320996529160730L)) {
                throw 001.A0Y(msysError);
            }
        }
        mCIDBErrorHandlerCompletionCallback.run(true);
    }

    @Override // com.facebook.messenger.plugins.mcidberrorhandlerplugin.Sessionless
    public void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleSQLiteErrorCode(int i, String str) {
        if (4HX.A0F().A03) {
            return;
        }
        4HX.A0F();
        if (!18k.A1Y(1B2.A09(), 36320996529029657L) || str == null || !QJX.A1F(str, "no such table") || QJX.A1F(str, "schema_facets")) {
            return;
        }
        try {
            2uO.A00((2uO) 195.A02(131093), 0SF.A0E(i, "[sqlite_error][no_such_table]: code=", ", message=", str));
        } catch (Exception e) {
            0sS.A0H(TAG, "Failed to log SQLite error to bug report", e);
        }
        if (this.noSuchTableDialogShowed) {
            return;
        }
        this.noSuchTableDialogShowed = true;
        try {
            showNoSuchTableDialog();
        } catch (Exception e2) {
            0sS.A0E(TAG, e2.getMessage());
        }
    }
}
